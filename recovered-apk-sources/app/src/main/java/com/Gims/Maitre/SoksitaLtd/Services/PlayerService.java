package com.Gims.Maitre.SoksitaLtd.Services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.media.AudioManager;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.C0058b;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.C0072m;
import android.support.v4.media.session.C0078s;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.collection.C0115f;
import androidx.fragment.app.RunnableC0146g;
import androidx.lifecycle.RunnableC0210b0;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivityPlayer;
import com.Gims.Maitre.SoksitaLtd.R;
import com.Gims.Maitre.SoksitaLtd.Services.PlayerService;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.audio.RunnableC3126b;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.onesignal.core.AbstractC3545a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p029c3.C0445a;
import p047d3.AbstractC3982b;
import p047d3.BinderC3986f;
import p047d3.C3984d;
import p047d3.C3985e;
import p069f0.C4213p;
import p140l1.C4762a;
import p260w2.C5955h;

/* JADX INFO: loaded from: classes.dex */
public class PlayerService extends Service {

    /* JADX INFO: renamed from: A */
    public static List f2228A = new ArrayList();

    /* JADX INFO: renamed from: n */
    public ExoPlayer f2230n;

    /* JADX INFO: renamed from: o */
    public C0078s f2231o;

    /* JADX INFO: renamed from: p */
    public AudioManager f2232p;

    /* JADX INFO: renamed from: q */
    public C5955h f2233q;

    /* JADX INFO: renamed from: r */
    public C0445a f2234r;

    /* JADX INFO: renamed from: m */
    public final BinderC3986f f2229m = new BinderC3986f(this);

    /* JADX INFO: renamed from: s */
    public int f2235s = 0;

    /* JADX INFO: renamed from: t */
    public final Handler f2236t = new Handler();

    /* JADX INFO: renamed from: u */
    public boolean f2237u = false;

    /* JADX INFO: renamed from: v */
    public boolean f2238v = false;

    /* JADX INFO: renamed from: w */
    public final ArrayList f2239w = new ArrayList();

    /* JADX INFO: renamed from: x */
    public String f2240x = "";

    /* JADX INFO: renamed from: y */
    public String f2241y = "";

    /* JADX INFO: renamed from: z */
    public final RunnableC0210b0 f2242z = new RunnableC0210b0(this, 2);

    /* JADX INFO: renamed from: a */
    public final Notification m1337a() {
        ExoPlayer exoPlayer = this.f2230n;
        long currentPosition = exoPlayer != null ? exoPlayer.getCurrentPosition() : 0L;
        ExoPlayer exoPlayer2 = this.f2230n;
        long duration = exoPlayer2 != null ? exoPlayer2.getDuration() : 0L;
        String str = this.f2230n.isPlaying() ? "Pause" : "Play";
        int i10 = this.f2230n.isPlaying() ? 2131231015 : 2131231016;
        Intent intent = new Intent(getApplicationContext(), (Class<?>) ActivityPlayer.class);
        intent.putExtra("serializableExtra", this.f2234r);
        intent.putExtra("stringExtraType", 1);
        intent.addFlags(268468224);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
        C4213p c4213p = new C4213p(this, "PlayerAudioServiceChannel");
        c4213p.f4088j = 2;
        c4213p.f4101w = "transport";
        c4213p.f4104z = 1;
        c4213p.m2868f(2, this.f2230n.isPlaying());
        c4213p.f4089k = false;
        c4213p.m2868f(8, true);
        c4213p.f4083e = C4213p.m2863c(getString(R.string.singer_name));
        c4213p.f4084f = C4213p.m2863c(this.f2240x.isEmpty() ? "Unknown" : this.f2240x);
        c4213p.f4076F.icon = 2131231018;
        c4213p.m2869g(BitmapFactory.decodeResource(getResources(), R.drawable.cover));
        c4213p.m2870h(null);
        c4213p.f4077G = true;
        c4213p.f4085g = activity;
        c4213p.m2864a(2131231017, "Previous", m1342f("ACTION_PREVIOUS"));
        c4213p.m2864a(i10, str, m1342f("ACTION_PLAY_PAUSE"));
        c4213p.m2864a(2131231014, "Next", m1342f("ACTION_NEXT"));
        c4213p.m2864a(2131231013, "Close", m1342f("ACTION_STOP"));
        C4762a c4762a = new C4762a();
        c4762a.f5618f = ((C0072m) this.f2231o.f204n).f195c;
        c4762a.f5617e = new int[]{0, 1, 2, 3};
        c4213p.m2871i(c4762a);
        int i11 = (int) duration;
        int i12 = (int) currentPosition;
        boolean z6 = duration == 0;
        c4213p.f4093o = i11;
        c4213p.f4094p = i12;
        c4213p.f4095q = z6;
        return c4213p.m2865b();
    }

    /* JADX INFO: renamed from: b */
    public final void m1338b() {
        ArrayList arrayList = this.f2239w;
        arrayList.clear();
        for (int i10 = 0; i10 < f2228A.size(); i10++) {
            arrayList.add(Integer.valueOf(i10));
        }
        Collections.shuffle(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public final PlaybackStateCompat m1339c() {
        int i10 = this.f2230n.isPlaying() ? 3 : 2;
        ArrayList arrayList = new ArrayList();
        ExoPlayer exoPlayer = this.f2230n;
        return new PlaybackStateCompat(i10, exoPlayer != null ? exoPlayer.getCurrentPosition() : 0L, 0L, 1.0f, 311L, 0, null, SystemClock.elapsedRealtime(), arrayList, -1L, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m1340d() {
        Handler handler = this.f2236t;
        RunnableC0210b0 runnableC0210b0 = this.f2242z;
        handler.removeCallbacks(runnableC0210b0);
        List list = f2228A;
        if (list == null || list.isEmpty()) {
            return;
        }
        int i10 = this.f2235s + 1;
        this.f2235s = i10;
        if (i10 >= f2228A.size()) {
            this.f2235s = this.f2237u ? 0 : f2228A.size() - 1;
        }
        m1344h(this.f2235s);
        C0078s c0078s = this.f2231o;
        if (c0078s != null) {
            c0078s.m300j(m1339c());
        }
        handler.postDelayed(runnableC0210b0, 1000L);
    }

    /* JADX INFO: renamed from: e */
    public final void m1341e() {
        ExoPlayer exoPlayer = this.f2230n;
        if (exoPlayer != null) {
            boolean z6 = false;
            exoPlayer.setPlayWhenReady(false);
            this.f2236t.removeCallbacks(this.f2242z);
            m1346j();
            C0078s c0078s = this.f2231o;
            if (c0078s != null) {
                c0078s.m300j(m1339c());
            }
            C5955h c5955h = this.f2233q;
            if (c5955h != null) {
                ((ActivityPlayer) c5955h.f8944m).runOnUiThread(new RunnableC0146g(2, c5955h, this.f2234r, z6));
            }
            AudioManager audioManager = this.f2232p;
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final PendingIntent m1342f(String str) {
        Intent intent = new Intent(this, (Class<?>) PlayerService.class);
        intent.setAction(str);
        return PendingIntent.getService(this, str.hashCode(), intent, 67108864);
    }

    /* JADX INFO: renamed from: g */
    public final void m1343g() {
        ExoPlayer exoPlayer = this.f2230n;
        if (exoPlayer == null || exoPlayer.isPlaying()) {
            return;
        }
        boolean z6 = true;
        this.f2230n.setPlayWhenReady(true);
        this.f2236t.postDelayed(this.f2242z, 1000L);
        m1346j();
        C5955h c5955h = this.f2233q;
        if (c5955h != null) {
            ((ActivityPlayer) c5955h.f8944m).runOnUiThread(new RunnableC0146g(2, c5955h, this.f2234r, z6));
        }
        C0078s c0078s = this.f2231o;
        if (c0078s != null) {
            c0078s.m300j(m1339c());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1344h(int i10) {
        List list = f2228A;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f2238v) {
            ArrayList arrayList = this.f2239w;
            if (arrayList.isEmpty() || arrayList.size() != f2228A.size()) {
                m1338b();
            }
            i10 = ((Integer) arrayList.get(i10)).intValue();
        }
        if (i10 < 0 || i10 >= f2228A.size()) {
            return;
        }
        AudioManager audioManager = this.f2232p;
        if ((audioManager != null ? audioManager.requestAudioFocus(new AudioManager.OnAudioFocusChangeListener() { // from class: d3.c
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i11) {
                PlayerService playerService = this.f3391a;
                if (i11 == -3) {
                    ExoPlayer exoPlayer = playerService.f2230n;
                    if (exoPlayer == null || !exoPlayer.isPlaying()) {
                        return;
                    }
                    playerService.f2230n.setVolume(0.1f);
                    return;
                }
                if (i11 == 1) {
                    ExoPlayer exoPlayer2 = playerService.f2230n;
                    if (exoPlayer2 == null || !exoPlayer2.isPlaying()) {
                        return;
                    }
                    playerService.f2230n.setVolume(1.0f);
                    return;
                }
                if (i11 != -1) {
                    List list2 = PlayerService.f2228A;
                    playerService.getClass();
                    return;
                }
                ExoPlayer exoPlayer3 = playerService.f2230n;
                if (exoPlayer3 == null || !exoPlayer3.isPlaying()) {
                    return;
                }
                playerService.m1341e();
            }
        }, 3, 1) : 0) == 1) {
            this.f2235s = i10;
            C0445a c0445a = (C0445a) f2228A.get(i10);
            this.f2234r = c0445a;
            String str = c0445a.f2005n;
            this.f2241y = str;
            this.f2240x = c0445a.f2004m;
            if (str == null || str.isEmpty()) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new RunnableC3126b(8, this, new MediaItem.Builder().setUri(this.f2241y).build()));
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1345i() {
        int i10 = this.f2235s;
        if (i10 > 0) {
            int i11 = i10 - 1;
            this.f2235s = i11;
            m1344h(i11);
            C0078s c0078s = this.f2231o;
            if (c0078s != null) {
                c0078s.m300j(m1339c());
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1346j() {
        startForeground(22, m1337a());
        try {
            C0058b c0058b = new C0058b();
            Bundle bundle = c0058b.f146a;
            c0058b.m215h("android.media.metadata.TITLE", getString(R.string.singer_name));
            c0058b.m215h("android.media.metadata.ARTIST", this.f2240x.isEmpty() ? "Unknown" : this.f2240x);
            ExoPlayer exoPlayer = this.f2230n;
            long duration = exoPlayer != null ? exoPlayer.getDuration() : 0L;
            C0115f c0115f = MediaMetadataCompat.f140o;
            if (c0115f.containsKey("android.media.metadata.DURATION") && ((Integer) c0115f.get("android.media.metadata.DURATION")).intValue() != 0) {
                throw new IllegalArgumentException("The android.media.metadata.DURATION key cannot be used to put a long");
            }
            bundle.putLong("android.media.metadata.DURATION", duration);
            this.f2231o.m299i(new MediaMetadataCompat(bundle));
            this.f2231o.m300j(m1339c());
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f2229m;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        C0078s c0078s = new C0078s(getApplicationContext(), getString(R.string.app_name));
        this.f2231o = c0078s;
        ((C0072m) c0078s.f204n).f193a.setFlags(3);
        C0078s c0078s2 = this.f2231o;
        ((C0072m) c0078s2.f204n).f193a.setActive(true);
        Iterator it = ((ArrayList) c0078s2.f205o).iterator();
        if (it.hasNext()) {
            throw AbstractC3545a.m2384f(it);
        }
        ((C0072m) this.f2231o.f204n).m229c(new C3985e(this), new Handler());
        this.f2232p = (AudioManager) getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 26) {
            AbstractC3982b.m2439o();
            NotificationChannel notificationChannelM2428d = AbstractC3982b.m2428d(getString(R.string.app_name));
            notificationChannelM2428d.setDescription(getString(R.string.app_name) + " Notification music control.");
            notificationChannelM2428d.enableLights(false);
            notificationChannelM2428d.enableVibration(false);
            notificationChannelM2428d.setShowBadge(false);
            notificationChannelM2428d.setSound(null, null);
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannelM2428d);
            }
        }
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(getApplicationContext());
        defaultTrackSelector.setParameters(defaultTrackSelector.buildUponParameters().setForceHighestSupportedBitrate(true).setMaxAudioBitrate(Integer.MAX_VALUE));
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this).setTrackSelector(defaultTrackSelector).setMediaSourceFactory(new DefaultMediaSourceFactory(this, new DefaultExtractorsFactory().setConstantBitrateSeekingEnabled(true))).build();
        this.f2230n = exoPlayerBuild;
        exoPlayerBuild.addListener(new C3984d(this));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ExoPlayer exoPlayer = this.f2230n;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.f2230n = null;
        }
        C0078s c0078s = this.f2231o;
        if (c0078s != null) {
            C0072m c0072m = (C0072m) c0078s.f204n;
            c0072m.f197e.kill();
            int i10 = Build.VERSION.SDK_INT;
            MediaSession mediaSession = c0072m.f193a;
            if (i10 == 27) {
                try {
                    Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                    declaredField.setAccessible(true);
                    Handler handler = (Handler) declaredField.get(mediaSession);
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                } catch (Exception unused) {
                }
            }
            mediaSession.setCallback(null);
            c0072m.f194b.f192m.set(null);
            mediaSession.release();
        }
        AudioManager audioManager = this.f2232p;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
        }
        stopForeground(true);
        super.onDestroy();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        int i12 = 2;
        boolean z6 = false;
        startForeground(22, m1337a());
        if (intent != null && intent.getAction() != null) {
            String action = intent.getAction();
            action.getClass();
            switch (action) {
                case "ACTION_PREVIOUS":
                    m1345i();
                    break;
                case "ACTION_NEXT":
                    m1340d();
                    break;
                case "ACTION_STOP":
                    this.f2236t.removeCallbacks(this.f2242z);
                    AudioManager audioManager = this.f2232p;
                    if (audioManager != null) {
                        audioManager.abandonAudioFocus(null);
                    }
                    ExoPlayer exoPlayer = this.f2230n;
                    if (exoPlayer != null) {
                        exoPlayer.setPlayWhenReady(false);
                    }
                    C5955h c5955h = this.f2233q;
                    if (c5955h != null) {
                        ((ActivityPlayer) c5955h.f8944m).runOnUiThread(new RunnableC0146g(i12, c5955h, this.f2234r, z6));
                    }
                    stopForeground(false);
                    stopSelf();
                    break;
                case "ACTION_PLAY_PAUSE":
                    if (!this.f2230n.isPlaying()) {
                        m1343g();
                        break;
                    } else {
                        m1341e();
                        break;
                    }
                    break;
            }
        }
        return 1;
    }
}
