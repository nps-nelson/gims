package com.nps.gims;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;

import androidx.core.app.NotificationCompat;

public class MusicNotificationService extends Service {
    public static final String CHANNEL_ID = "gims_music_playback";
    public static final int NOTIFICATION_ID = 1001;

    public static final String ACTION_UPDATE = "com.nps.gims.ACTION_UPDATE";
    public static final String ACTION_PREV = "com.nps.gims.ACTION_PREV";
    public static final String ACTION_PLAY_PAUSE = "com.nps.gims.ACTION_PLAY_PAUSE";
    public static final String ACTION_NEXT = "com.nps.gims.ACTION_NEXT";
    public static final String ACTION_STOP = "com.nps.gims.ACTION_STOP";

    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_ARTIST = "extra_artist";
    public static final String EXTRA_IS_PLAYING = "extra_is_playing";

    public interface ActionListener {
        void onMediaAction(String action);
    }

    private static ActionListener actionListener;
    private MediaSessionCompat mediaSession;
    private Bitmap largeIcon;
    private String currentTitle = "MAITRE GIMS";
    private String currentArtist = "MAITRE GIMS";
    private boolean isPlaying = false;

    public static void setActionListener(ActionListener listener) {
        actionListener = listener;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        try {
            largeIcon = BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher);
        } catch (Exception ignored) {
            largeIcon = null;
        }

        mediaSession = new MediaSessionCompat(this, "GimsMusicSession");
        mediaSession.setFlags(
            MediaSessionCompat.FLAG_HANDLES_MEDIA_BUTTONS |
            MediaSessionCompat.FLAG_HANDLES_TRANSPORT_CONTROLS
        );
        mediaSession.setCallback(new MediaSessionCompat.Callback() {
            @Override
            public void onPlay() {
                dispatchAction("play");
            }

            @Override
            public void onPause() {
                dispatchAction("pause");
            }

            @Override
            public void onSkipToNext() {
                dispatchAction("next");
            }

            @Override
            public void onSkipToPrevious() {
                dispatchAction("prev");
            }

            @Override
            public void onStop() {
                dispatchAction("pause");
                stopForeground(true);
                stopSelf();
            }
        });
        mediaSession.setActive(true);
    }

    private void dispatchAction(String action) {
        if (actionListener != null) {
            actionListener.onMediaAction(action);
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && intent.getAction() != null) {
            String action = intent.getAction();
            switch (action) {
                case ACTION_UPDATE:
                    String t = intent.getStringExtra(EXTRA_TITLE);
                    String a = intent.getStringExtra(EXTRA_ARTIST);
                    if (t != null && !t.isEmpty()) currentTitle = t;
                    if (a != null && !a.isEmpty()) currentArtist = a;
                    isPlaying = intent.getBooleanExtra(EXTRA_IS_PLAYING, false);
                    updateMediaSession();
                    Notification n = buildNotification();
                    if (isPlaying) {
                        startForeground(NOTIFICATION_ID, n);
                    } else {
                        stopForeground(false);
                        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
                        if (nm != null) {
                            nm.notify(NOTIFICATION_ID, n);
                        }
                    }
                    break;
                case ACTION_PREV:
                    dispatchAction("prev");
                    break;
                case ACTION_PLAY_PAUSE:
                    dispatchAction("toggle");
                    break;
                case ACTION_NEXT:
                    dispatchAction("next");
                    break;
                case ACTION_STOP:
                    dispatchAction("pause");
                    stopForeground(true);
                    stopSelf();
                    break;
            }
        }
        return START_NOT_STICKY;
    }

    private void updateMediaSession() {
        if (mediaSession == null) return;
        MediaMetadataCompat.Builder meta = new MediaMetadataCompat.Builder()
            .putString(MediaMetadataCompat.METADATA_KEY_TITLE, currentTitle)
            .putString(MediaMetadataCompat.METADATA_KEY_ARTIST, currentArtist)
            .putString(MediaMetadataCompat.METADATA_KEY_ALBUM, "Gims Music Player");
        if (largeIcon != null) {
            meta.putBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, largeIcon);
        }
        mediaSession.setMetadata(meta.build());

        int state = isPlaying ? PlaybackStateCompat.STATE_PLAYING : PlaybackStateCompat.STATE_PAUSED;
        long actions = PlaybackStateCompat.ACTION_PLAY
            | PlaybackStateCompat.ACTION_PAUSE
            | PlaybackStateCompat.ACTION_PLAY_PAUSE
            | PlaybackStateCompat.ACTION_SKIP_TO_NEXT
            | PlaybackStateCompat.ACTION_SKIP_TO_PREVIOUS
            | PlaybackStateCompat.ACTION_STOP;
        mediaSession.setPlaybackState(
            new PlaybackStateCompat.Builder()
                .setActions(actions)
                .setState(state, PlaybackStateCompat.PLAYBACK_POSITION_UNKNOWN, 1.0f)
                .build()
        );
    }

    private Notification buildNotification() {
        int piFlags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            piFlags |= PendingIntent.FLAG_IMMUTABLE;
        }

        // Cliquer sur la bannière rouvre directement l'application
        Intent openIntent = new Intent(this, MainActivity.class);
        openIntent.setAction(Intent.ACTION_MAIN);
        openIntent.addCategory(Intent.CATEGORY_LAUNCHER);
        openIntent.addFlags(
            Intent.FLAG_ACTIVITY_NEW_TASK
            | Intent.FLAG_ACTIVITY_SINGLE_TOP
            | Intent.FLAG_ACTIVITY_CLEAR_TOP
        );
        PendingIntent contentIntent = PendingIntent.getActivity(this, 0, openIntent, piFlags);

        PendingIntent prevIntent = servicePendingIntent(ACTION_PREV, 1, piFlags);
        PendingIntent playPauseIntent = servicePendingIntent(ACTION_PLAY_PAUSE, 2, piFlags);
        PendingIntent nextIntent = servicePendingIntent(ACTION_NEXT, 3, piFlags);
        PendingIntent stopIntent = servicePendingIntent(ACTION_STOP, 4, piFlags);

        int playPauseIcon = isPlaying ? android.R.drawable.ic_media_pause : android.R.drawable.ic_media_play;
        String playPauseLabel = isPlaying ? "Pause" : "Lecture";

        androidx.media.app.NotificationCompat.MediaStyle style =
            new androidx.media.app.NotificationCompat.MediaStyle()
                .setMediaSession(mediaSession.getSessionToken())
                .setShowActionsInCompactView(0, 1, 2);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_music_note)
            .setContentTitle(currentArtist)
            .setContentText(currentTitle)
            .setSubText("Gims Music")
            .setContentIntent(contentIntent)
            .setDeleteIntent(stopIntent)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(isPlaying)
            .setShowWhen(false)
            .setOnlyAlertOnce(true)
            .addAction(android.R.drawable.ic_media_previous, "Précédent", prevIntent)
            .addAction(playPauseIcon, playPauseLabel, playPauseIntent)
            .addAction(android.R.drawable.ic_media_next, "Suivant", nextIntent)
            .setStyle(style);

        if (largeIcon != null) {
            builder.setLargeIcon(largeIcon);
        }

        return builder.build();
    }

    private PendingIntent servicePendingIntent(String action, int requestCode, int flags) {
        Intent i = new Intent(this, MusicNotificationService.class);
        i.setAction(action);
        return PendingIntent.getService(this, requestCode, i, flags);
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Lecture musicale",
                NotificationManager.IMPORTANCE_LOW
            );
            channel.setDescription("Contrôles de lecture MAITRE GIMS");
            channel.setShowBadge(false);
            channel.enableLights(false);
            channel.enableVibration(false);
            channel.setSound(null, null);
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    @Override
    public void onDestroy() {
        if (mediaSession != null) {
            mediaSession.setActive(false);
            mediaSession.release();
            mediaSession = null;
        }
        stopForeground(true);
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
