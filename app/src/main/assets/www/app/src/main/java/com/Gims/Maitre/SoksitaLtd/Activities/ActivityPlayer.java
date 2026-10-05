package com.Gims.Maitre.SoksitaLtd.Activities;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.content.FileProvider;
import androidx.fragment.app.C0192v0;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivityLyrics;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivityPlayer;
import com.Gims.Maitre.SoksitaLtd.Activities.MainActivity;
import com.Gims.Maitre.SoksitaLtd.R;
import com.Gims.Maitre.SoksitaLtd.Services.PlayerService;
import com.Gims.Maitre.SoksitaLtd.Services.PlayerSleepReceiver;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.exoplayer2.C3075C;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.extractor.flac.C3175a;
import com.google.android.exoplayer2.video.RunnableC3429b;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.slider.Slider;
import com.onesignal.core.AbstractC3545a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import p000a.AbstractC0000a;
import p004a3.C0018d;
import p029c3.C0445a;
import p047d3.C3981a;
import p049d5.ViewOnClickListenerC3991a;
import p069f0.AbstractC4196b;
import p072f3.AbstractC4243a;
import p082g0.AbstractC4309b;
import p082g0.C4310c;
import p088g6.C4328g;
import p096h3.C4422a;
import p105i.AbstractActivityC4478i;
import p111i5.ServiceConnectionC4547j;
import p131k3.C4688b;
import p136k9.C4707a;
import p154m6.C4987v;
import p162n3.ViewOnClickListenerC5138a;
import p171o1.AbstractC5201a;
import p176o6.C5216c;
import p205r2.C5537c;
import p283y2.C6120a;

/* JADX INFO: loaded from: classes.dex */
public class ActivityPlayer extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: T */
    public static final /* synthetic */ int f2151T = 0;

    /* JADX INFO: renamed from: A */
    public RelativeLayout f2152A;

    /* JADX INFO: renamed from: B */
    public TextView f2153B;

    /* JADX INFO: renamed from: C */
    public ImageView f2154C;

    /* JADX INFO: renamed from: D */
    public ImageView f2155D;

    /* JADX INFO: renamed from: E */
    public AppCompatSeekBar f2156E;

    /* JADX INFO: renamed from: F */
    public TextView f2157F;

    /* JADX INFO: renamed from: G */
    public TextView f2158G;

    /* JADX INFO: renamed from: H */
    public ImageView f2159H;

    /* JADX INFO: renamed from: I */
    public CircularProgressIndicator f2160I;

    /* JADX INFO: renamed from: K */
    public PlayerService f2162K;

    /* JADX INFO: renamed from: N */
    public C3981a f2165N;

    /* JADX INFO: renamed from: O */
    public C6120a f2166O;

    /* JADX INFO: renamed from: P */
    public String f2167P;

    /* JADX INFO: renamed from: Q */
    public String f2168Q;

    /* JADX INFO: renamed from: R */
    public C4987v f2169R;

    /* JADX INFO: renamed from: s */
    public C0445a f2171s;

    /* JADX INFO: renamed from: t */
    public int f2172t;

    /* JADX INFO: renamed from: u */
    public int f2173u;

    /* JADX INFO: renamed from: v */
    public TextView f2174v;

    /* JADX INFO: renamed from: w */
    public ImageView f2175w;

    /* JADX INFO: renamed from: x */
    public ImageView f2176x;

    /* JADX INFO: renamed from: y */
    public ImageView f2177y;

    /* JADX INFO: renamed from: z */
    public ImageView f2178z;

    /* JADX INFO: renamed from: J */
    public long f2161J = 1;

    /* JADX INFO: renamed from: L */
    public boolean f2163L = false;

    /* JADX INFO: renamed from: M */
    public final Handler f2164M = new Handler();

    /* JADX INFO: renamed from: S */
    public final ServiceConnectionC4547j f2170S = new ServiceConnectionC4547j(this, 1);

    /* JADX INFO: renamed from: i */
    public static String m1320i(long j) {
        int i10 = ((int) (j / 1000)) % 60;
        int i11 = ((int) (j / 60000)) % 60;
        int i12 = ((int) (j / 3600000)) % 24;
        return i12 > 0 ? String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(i12), Integer.valueOf(i11), Integer.valueOf(i10)) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(i11), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: f */
    public final void m1321f(TextView textView, long j) {
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            Locale locale = Locale.US;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            textView.setText(String.format(locale, "%02d:%02d:%02d", Long.valueOf(timeUnit.toHours(jCurrentTimeMillis)), Long.valueOf(timeUnit.toMinutes(jCurrentTimeMillis) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(timeUnit.toSeconds(jCurrentTimeMillis) % TimeUnit.MINUTES.toSeconds(1L))));
            new Handler().postDelayed(new RunnableC3429b(this, textView, j, 1), 1000L);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1322g() {
        if (m1324j().exists()) {
            this.f2153B.setCompoundDrawablesWithIntrinsicBounds(getDrawable(R.drawable.ic_download_done), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f2153B.setCompoundDrawablesWithIntrinsicBounds(getDrawable(R.drawable.ic_download), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1323h() {
        C0445a c0445a;
        C6120a c6120a = this.f2166O;
        if (c6120a == null || (c0445a = this.f2171s) == null) {
            this.f2178z.setVisibility(8);
        } else if (c6120a.m5554f(c0445a)) {
            this.f2178z.setImageResource(R.drawable.ic_favorite);
        } else {
            this.f2178z.setImageResource(R.drawable.ic_favorite_border);
        }
    }

    /* JADX INFO: renamed from: j */
    public final File m1324j() {
        return new File(AbstractC0000a.m4E(getApplicationContext()), AbstractC3545a.m2386h(this.f2167P, ".mp3"));
    }

    /* JADX INFO: renamed from: k */
    public final void m1325k(File file) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("audio/*");
            intent.putExtra("android.intent.extra.STREAM", m1331q(file.getAbsolutePath()));
            intent.addFlags(1);
            startActivity(Intent.createChooser(intent, "Choose..."));
        } catch (Exception unused) {
            Toast.makeText(getApplicationContext(), "Failed to share Audio track.", 0).show();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1326l() {
        C4987v c4987v = this.f2169R;
        if (c4987v != null) {
            ArrayList arrayList = C4422a.f4726f;
            if (arrayList.isEmpty()) {
                c4987v.m4041a(3);
            } else {
                AlertDialog alertDialog = (AlertDialog) c4987v.f6334o;
                if (alertDialog == null || !alertDialog.isShowing()) {
                    ActivityPlayer activityPlayer = (ActivityPlayer) c4987v.f6333n;
                    AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                    View viewInflate = LayoutInflater.from(activityPlayer).inflate(R.layout.ad_pop, (ViewGroup) null);
                    builder.setView(viewInflate).setCancelable(false);
                    c4987v.f6334o = builder.create();
                    TextView textView = (TextView) viewInflate.findViewById(R.id.popup_title);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.popupCtaText);
                    ImageView imageView = (ImageView) viewInflate.findViewById(R.id.popup_preview);
                    RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.ctaClose);
                    C4688b c4688b = (C4688b) arrayList.get(((Random) c4987v.f6336q).nextInt(arrayList.size()));
                    if (c4688b != null) {
                        String str = c4688b.f5463b;
                        if (!TextUtils.isEmpty(str)) {
                            textView.setText(str);
                        }
                        String str2 = c4688b.f5464c;
                        if (!TextUtils.isEmpty(str2)) {
                            textView2.setText(str2);
                        }
                        viewInflate.findViewById(R.id.popupCta).setOnClickListener(new ViewOnClickListenerC5138a(0, c4987v, c4688b.f5465d));
                        Glide.with(activityPlayer.getApplicationContext()).load(c4688b.f5462a).placeholder(R.drawable.ad_pop_holder).diskCacheStrategy(DiskCacheStrategy.AUTOMATIC).into(imageView);
                        if (c4688b.f5466e) {
                            relativeLayout.setVisibility(0);
                            relativeLayout.setOnClickListener(new ViewOnClickListenerC3991a(c4987v, 3));
                        } else {
                            relativeLayout.setVisibility(8);
                        }
                    }
                    if (!activityPlayer.isFinishing()) {
                        ((AlertDialog) c4987v.f6334o).show();
                        Window window = ((AlertDialog) c4987v.f6334o).getWindow();
                        Objects.requireNonNull(window);
                        window.setBackgroundDrawable(new ColorDrawable(0));
                    }
                }
            }
            this.f2169R.f6335p = new C4328g(4);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1327m() {
        File fileM1324j = m1324j();
        if (fileM1324j.exists()) {
            Toast.makeText(getApplicationContext(), getString(R.string.download_existed), 0).show();
        } else {
            m1322g();
            new C0018d(getApplicationContext(), this.f2168Q, fileM1324j, new C5216c(this, 27));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m1328n() {
        C0445a c0445a = this.f2171s;
        if (c0445a != null) {
            String str = c0445a.f2004m;
            this.f2167P = str;
            this.f2168Q = c0445a.f2005n;
            this.f2174v.setText(str);
            m1323h();
            m1322g();
            if (this.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                this.f2177y.setImageResource(R.drawable.ic_alarm_on);
            } else {
                this.f2177y.setImageResource(R.drawable.ic_alarm_off);
            }
            if (this.f2172t == 2) {
                this.f2178z.setVisibility(8);
                findViewById(R.id.layout_player_action).setVisibility(8);
            }
            String str2 = this.f2171s.f2006o;
            if (str2 == null || TextUtils.isEmpty(str2)) {
                this.f2152A.setVisibility(8);
            } else {
                this.f2152A.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1329o(boolean z6) {
        this.f2154C.setImageResource(z6 ? R.drawable.ic_shuffle_on : R.drawable.ic_shuffle_off);
        SharedPreferences.Editor editor = this.f2165N.f3390b;
        editor.putBoolean("playerRandom", z6);
        editor.apply();
        PlayerService playerService = this.f2162K;
        if (playerService != null) {
            playerService.f2238v = z6;
            if (z6) {
                playerService.m1338b();
            } else {
                playerService.f2239w.clear();
            }
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_player);
        try {
            AbstractC4243a.m2895c(this, (RelativeLayout) findViewById(R.id.bannerLayout));
        } catch (Exception unused) {
        }
        this.f2169R = new C4987v(this);
        this.f2171s = (C0445a) getIntent().getSerializableExtra("serializableExtra");
        this.f2173u = getIntent().getIntExtra("stringExtraPosition", 0);
        this.f2172t = getIntent().getIntExtra("stringExtraType", 0);
        C3981a c3981a = new C3981a(getApplicationContext(), 0);
        this.f2165N = c3981a;
        if (c3981a.f3389a.getLong("sleepTime", 0L) <= System.currentTimeMillis()) {
            c3981a.m2420a(Boolean.FALSE, 0L);
        }
        this.f2175w = (ImageView) findViewById(R.id.preview);
        this.f2176x = (ImageView) findViewById(R.id.cover_blur);
        this.f2174v = (TextView) findViewById(R.id.item_title);
        this.f2160I = (CircularProgressIndicator) findViewById(R.id.loadingProgress);
        this.f2159H = (ImageView) findViewById(R.id.play);
        this.f2154C = (ImageView) findViewById(R.id.random);
        this.f2155D = (ImageView) findViewById(R.id.repeat_btn);
        this.f2156E = (AppCompatSeekBar) findViewById(R.id.seekbar);
        this.f2157F = (TextView) findViewById(R.id.timeTotal);
        this.f2158G = (TextView) findViewById(R.id.timeCounter);
        this.f2177y = (ImageView) findViewById(R.id.sleep);
        this.f2178z = (ImageView) findViewById(R.id.favorite);
        this.f2152A = (RelativeLayout) findViewById(R.id.btn_show_lyrics);
        this.f2153B = (TextView) findViewById(R.id.btn_download_text);
        this.f2166O = new C6120a(getApplicationContext());
        Intent intent = new Intent(this, (Class<?>) PlayerService.class);
        Context applicationContext = getApplicationContext();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) applicationContext.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            Toast.makeText(getApplicationContext(), "Please bring the app to the foreground to continue playback.", 0).show();
            break;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (true) {
            if (it.hasNext()) {
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.processName.equals(applicationContext.getPackageName())) {
                    if (next.importance == 100) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            startForegroundService(intent);
                        } else {
                            startService(intent);
                        }
                        bindService(intent, this.f2170S, 1);
                        break;
                    }
                }
            }
            Toast.makeText(getApplicationContext(), "Please bring the app to the foreground to continue playback.", 0).show();
            break;
        }
        m1328n();
        RequestManager requestManagerWith = Glide.with(getApplicationContext());
        Integer numValueOf = Integer.valueOf(R.drawable.cover);
        RequestBuilder<Drawable> requestBuilderLoad = requestManagerWith.load(numValueOf);
        DiskCacheStrategy diskCacheStrategy = DiskCacheStrategy.ALL;
        requestBuilderLoad.diskCacheStrategy(diskCacheStrategy).centerCrop().into(this.f2175w);
        Glide.with(getApplicationContext()).load(numValueOf).diskCacheStrategy(diskCacheStrategy).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new C4707a())).into(this.f2176x);
        final int i10 = 2;
        this.f2159H.setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i11 = 0;
                final int i12 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i10) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i13 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i14 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i13) {
                                        case 0:
                                            int i15 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i14 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i14);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i16 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i17 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i14 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i14);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i18 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i14 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i15 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i14) {
                                        case 0:
                                            int i16 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i15 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i15);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i17 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i18 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i15 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i15);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i19 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i15 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i11) {
                                        case 0:
                                            int i16 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i15 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i15);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i17 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i18 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i15 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i15);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i19 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i15 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i12) {
                                        case 0:
                                            int i16 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i15 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i15);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i17 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i18 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i15 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i15);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i19 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i15 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i16 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i17 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i18 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i19 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i20 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 < 33) {
                            if (i22 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i23 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        final int i11 = 3;
        findViewById(R.id.next).setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i12 = 0;
                final int i13 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i11) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i14 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i15 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i14) {
                                        case 0:
                                            int i16 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i15 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i15);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i17 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i18 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i15 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i15);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i19 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i15 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i16 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i15) {
                                        case 0:
                                            int i17 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i16 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i16);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i18 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i19 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i16 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i16);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i110 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i16 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i12) {
                                        case 0:
                                            int i17 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i16 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i16);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i18 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i19 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i16 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i16);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i110 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i16 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i13) {
                                        case 0:
                                            int i17 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i16 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i16);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i18 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i19 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i16 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i16);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i110 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i16 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i17 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i18 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i19 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i110 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i20 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 < 33) {
                            if (i22 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i23 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        final int i12 = 4;
        findViewById(R.id.previous).setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i13 = 0;
                final int i14 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i12) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i15 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i16 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i15) {
                                        case 0:
                                            int i17 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i16 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i16);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i18 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i19 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i16 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i16);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i110 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i16 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i17 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i16) {
                                        case 0:
                                            int i18 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i17 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i17);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i19 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i110 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i17 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i17);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i111 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i17 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i13) {
                                        case 0:
                                            int i18 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i17 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i17);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i19 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i110 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i17 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i17);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i111 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i17 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i14) {
                                        case 0:
                                            int i18 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i17 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i17);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i19 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i110 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i17 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i17);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i111 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i17 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i18 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i19 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i110 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i111 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i20 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 < 33) {
                            if (i22 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i23 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        m1329o(this.f2165N.f3389a.getBoolean("playerRandom", false));
        final int i13 = 5;
        this.f2154C.setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i14 = 0;
                final int i15 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i13) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i16 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i17 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i16) {
                                        case 0:
                                            int i18 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i17 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i17);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i19 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i110 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i17 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i17);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i111 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i17 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i18 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i17) {
                                        case 0:
                                            int i19 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i18 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i18);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i110 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i111 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i18 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i18);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i112 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i18 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i14) {
                                        case 0:
                                            int i19 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i18 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i18);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i110 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i111 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i18 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i18);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i112 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i18 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i15) {
                                        case 0:
                                            int i19 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i18 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i18);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i110 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i111 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i18 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i18);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i112 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i18 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i19 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i110 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i111 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i112 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i20 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 < 33) {
                            if (i22 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i23 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        m1330p(this.f2165N.f3389a.getBoolean("playerRepeat", false));
        final int i14 = 6;
        this.f2155D.setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i15 = 0;
                final int i16 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i14) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i17 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i18 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i17) {
                                        case 0:
                                            int i19 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i18 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i18);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i110 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i111 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i18 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i18);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i112 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i18 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i19 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i18) {
                                        case 0:
                                            int i110 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i19 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i19);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i111 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i112 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i19 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i19);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i113 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i19 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i15) {
                                        case 0:
                                            int i110 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i19 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i19);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i111 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i112 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i19 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i19);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i113 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i19 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i16) {
                                        case 0:
                                            int i110 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i19 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i19);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i111 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i112 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i19 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i19);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i113 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i19 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i110 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i111 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i112 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i113 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i20 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 < 33) {
                            if (i22 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i23 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        final int i15 = 1;
        this.f2177y.setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i16 = 0;
                final int i17 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i15) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i18 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i19 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i18) {
                                        case 0:
                                            int i110 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i19 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i19);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i111 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i112 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i19 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i19);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i113 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i19 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i110 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i19) {
                                        case 0:
                                            int i111 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i110 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i110);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i112 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i113 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i110 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i110);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i114 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i110 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i16) {
                                        case 0:
                                            int i111 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i110 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i110);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i112 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i113 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i110 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i110);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i114 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i110 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i17) {
                                        case 0:
                                            int i111 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i110 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i110);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i112 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i113 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i110 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i110);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i114 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i110 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i111 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i112 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i113 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i114 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i20 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 < 33) {
                            if (i22 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i23 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        if (this.f2165N.f3389a.getBoolean("isTimerOn", false)) {
            this.f2177y.setImageResource(R.drawable.ic_alarm_on);
        } else {
            this.f2177y.setImageResource(R.drawable.ic_alarm_off);
        }
        m1323h();
        final int i16 = 0;
        this.f2178z.setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i17 = 0;
                final int i18 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i16) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i19 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i110 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i19) {
                                        case 0:
                                            int i111 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i110 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i110);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i112 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i113 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i110 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i110);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i114 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i110 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i111 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i110) {
                                        case 0:
                                            int i112 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i111 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i111);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i113 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i114 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i111 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i111);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i115 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i111 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i17) {
                                        case 0:
                                            int i112 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i111 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i111);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i113 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i114 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i111 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i111);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i115 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i111 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i18) {
                                        case 0:
                                            int i112 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i111 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i111);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i113 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i114 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i111 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i111);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i115 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i111 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i112 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i113 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i114 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i115 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i20 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 < 33) {
                            if (i22 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i23 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        String str = this.f2171s.f2006o;
        if (str == null || TextUtils.isEmpty(str)) {
            this.f2152A.setVisibility(8);
        } else {
            this.f2152A.setVisibility(0);
            final int i17 = 7;
            this.f2152A.setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ ActivityPlayer f8938n;

                {
                    this.f8938n = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    final int i18 = 0;
                    final int i19 = 1;
                    final ActivityPlayer activityPlayer = this.f8938n;
                    switch (i17) {
                        case 0:
                            AbstractC0000a.m16Q(activityPlayer.f2178z);
                            if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                                activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                                activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                            } else {
                                activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                                activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                            }
                            break;
                        case 1:
                            AbstractC0000a.m16Q(activityPlayer.f2177y);
                            if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                                View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                                builder.setView(viewInflate);
                                builder.setCancelable(true);
                                final AlertDialog alertDialogCreate = builder.create();
                                Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                                slider.setValueFrom(1.0f);
                                slider.setValueTo(120.0f);
                                slider.setValue(activityPlayer.f2161J);
                                slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                                final int i110 = 2;
                                viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i111 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                        AlertDialog alertDialog = alertDialogCreate;
                                        ActivityPlayer activityPlayer2 = activityPlayer;
                                        switch (i110) {
                                            case 0:
                                                int i112 = ActivityPlayer.f2151T;
                                                activityPlayer2.getClass();
                                                if (Build.VERSION.SDK_INT >= 31) {
                                                    i111 = 201326592;
                                                }
                                                PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i111);
                                                AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                                if (alarmManager != null) {
                                                    alarmManager.cancel(broadcast);
                                                }
                                                activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                                activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            case 1:
                                                int i113 = ActivityPlayer.f2151T;
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            case 2:
                                                int i114 = ActivityPlayer.f2151T;
                                                activityPlayer2.getClass();
                                                long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                                if (Build.VERSION.SDK_INT >= 31) {
                                                    i111 = 201326592;
                                                }
                                                PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i111);
                                                AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                                if (alarmManager2 != null) {
                                                    alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                                }
                                                activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                                activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            default:
                                                int i115 = ActivityPlayer.f2151T;
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                        }
                                    }
                                });
                                View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                                final int i111 = 3;
                                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i112 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                        AlertDialog alertDialog = alertDialogCreate;
                                        ActivityPlayer activityPlayer2 = activityPlayer;
                                        switch (i111) {
                                            case 0:
                                                int i113 = ActivityPlayer.f2151T;
                                                activityPlayer2.getClass();
                                                if (Build.VERSION.SDK_INT >= 31) {
                                                    i112 = 201326592;
                                                }
                                                PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i112);
                                                AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                                if (alarmManager != null) {
                                                    alarmManager.cancel(broadcast);
                                                }
                                                activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                                activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            case 1:
                                                int i114 = ActivityPlayer.f2151T;
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            case 2:
                                                int i115 = ActivityPlayer.f2151T;
                                                activityPlayer2.getClass();
                                                long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                                if (Build.VERSION.SDK_INT >= 31) {
                                                    i112 = 201326592;
                                                }
                                                PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i112);
                                                AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                                if (alarmManager2 != null) {
                                                    alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                                }
                                                activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                                activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            default:
                                                int i116 = ActivityPlayer.f2151T;
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                        }
                                    }
                                });
                                if (!activityPlayer.isFinishing()) {
                                    Window window = alertDialogCreate.getWindow();
                                    Objects.requireNonNull(window);
                                    window.setBackgroundDrawable(new ColorDrawable(0));
                                    alertDialogCreate.show();
                                }
                            } else {
                                AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                                View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                                builder2.setView(viewInflate2);
                                builder2.setCancelable(true);
                                final AlertDialog alertDialogCreate2 = builder2.create();
                                activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                                viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i112 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                        AlertDialog alertDialog = alertDialogCreate2;
                                        ActivityPlayer activityPlayer2 = activityPlayer;
                                        switch (i18) {
                                            case 0:
                                                int i113 = ActivityPlayer.f2151T;
                                                activityPlayer2.getClass();
                                                if (Build.VERSION.SDK_INT >= 31) {
                                                    i112 = 201326592;
                                                }
                                                PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i112);
                                                AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                                if (alarmManager != null) {
                                                    alarmManager.cancel(broadcast);
                                                }
                                                activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                                activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            case 1:
                                                int i114 = ActivityPlayer.f2151T;
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            case 2:
                                                int i115 = ActivityPlayer.f2151T;
                                                activityPlayer2.getClass();
                                                long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                                if (Build.VERSION.SDK_INT >= 31) {
                                                    i112 = 201326592;
                                                }
                                                PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i112);
                                                AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                                if (alarmManager2 != null) {
                                                    alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                                }
                                                activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                                activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            default:
                                                int i116 = ActivityPlayer.f2151T;
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                        }
                                    }
                                });
                                viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i112 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                        AlertDialog alertDialog = alertDialogCreate2;
                                        ActivityPlayer activityPlayer2 = activityPlayer;
                                        switch (i19) {
                                            case 0:
                                                int i113 = ActivityPlayer.f2151T;
                                                activityPlayer2.getClass();
                                                if (Build.VERSION.SDK_INT >= 31) {
                                                    i112 = 201326592;
                                                }
                                                PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i112);
                                                AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                                if (alarmManager != null) {
                                                    alarmManager.cancel(broadcast);
                                                }
                                                activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                                activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            case 1:
                                                int i114 = ActivityPlayer.f2151T;
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            case 2:
                                                int i115 = ActivityPlayer.f2151T;
                                                activityPlayer2.getClass();
                                                long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                                if (Build.VERSION.SDK_INT >= 31) {
                                                    i112 = 201326592;
                                                }
                                                PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i112);
                                                AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                                if (alarmManager2 != null) {
                                                    alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                                }
                                                activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                                activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                            default:
                                                int i116 = ActivityPlayer.f2151T;
                                                if (!activityPlayer2.isFinishing()) {
                                                    alertDialog.dismiss();
                                                }
                                                break;
                                        }
                                    }
                                });
                                if (!activityPlayer.isFinishing()) {
                                    Window window2 = alertDialogCreate2.getWindow();
                                    Objects.requireNonNull(window2);
                                    window2.setBackgroundDrawable(new ColorDrawable(0));
                                    alertDialogCreate2.show();
                                }
                            }
                            break;
                        case 2:
                            int i112 = ActivityPlayer.f2151T;
                            activityPlayer.getClass();
                            AbstractC0000a.m16Q(view);
                            PlayerService playerService = activityPlayer.f2162K;
                            if (playerService != null) {
                                ExoPlayer exoPlayer = playerService.f2230n;
                                if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                    activityPlayer.f2162K.m1341e();
                                } else {
                                    activityPlayer.f2162K.m1343g();
                                }
                            }
                            break;
                        case 3:
                            int i113 = ActivityPlayer.f2151T;
                            activityPlayer.getClass();
                            AbstractC0000a.m16Q(view);
                            PlayerService playerService2 = activityPlayer.f2162K;
                            if (playerService2 != null) {
                                playerService2.m1340d();
                            }
                            activityPlayer.m1326l();
                            break;
                        case 4:
                            int i114 = ActivityPlayer.f2151T;
                            activityPlayer.getClass();
                            AbstractC0000a.m16Q(view);
                            PlayerService playerService3 = activityPlayer.f2162K;
                            if (playerService3 != null) {
                                playerService3.m1345i();
                            }
                            activityPlayer.m1326l();
                            break;
                        case 5:
                            int i115 = ActivityPlayer.f2151T;
                            activityPlayer.getClass();
                            AbstractC0000a.m16Q(view);
                            boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                            activityPlayer.m1329o(true ^ z6);
                            if (!z6) {
                                activityPlayer.m1330p(false);
                            }
                            break;
                        case 6:
                            int i116 = ActivityPlayer.f2151T;
                            activityPlayer.getClass();
                            AbstractC0000a.m16Q(view);
                            boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                            activityPlayer.m1330p(true ^ z10);
                            if (!z10) {
                                activityPlayer.m1329o(false);
                            }
                            break;
                        case 7:
                            int i20 = ActivityPlayer.f2151T;
                            activityPlayer.getClass();
                            AbstractC0000a.m16Q(view);
                            Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                            intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                            activityPlayer.startActivity(intent2);
                            activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                            break;
                        case 8:
                            int i21 = ActivityPlayer.f2151T;
                            activityPlayer.getClass();
                            AbstractC0000a.m16Q(view);
                            int i22 = Build.VERSION.SDK_INT;
                            if (i22 < 33) {
                                if (i22 < 29) {
                                    if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                        AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                    }
                                } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                            }
                            if (!activityPlayer.m1324j().exists()) {
                                AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                            } else {
                                Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                            }
                            break;
                        case 9:
                            int i23 = ActivityPlayer.f2151T;
                            activityPlayer.getClass();
                            AbstractC0000a.m16Q(view);
                            File fileM1324j = activityPlayer.m1324j();
                            if (!fileM1324j.exists()) {
                                File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                                Context applicationContext2 = activityPlayer.getApplicationContext();
                                String str2 = activityPlayer.f2168Q;
                                C5537c c5537c = new C5537c();
                                c5537c.f7691n = activityPlayer;
                                c5537c.f7690m = file;
                                new C0018d(applicationContext2, str2, file, c5537c);
                            } else {
                                activityPlayer.m1325k(fileM1324j);
                            }
                            break;
                        default:
                            int i24 = ActivityPlayer.f2151T;
                            activityPlayer.getClass();
                            AbstractC0000a.m16Q(view);
                            if (activityPlayer.f2172t == 1) {
                                activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                            }
                            activityPlayer.finish();
                            break;
                    }
                }
            });
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.btn_download);
        relativeLayout.setVisibility(0);
        final int i18 = 8;
        relativeLayout.setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i19 = 0;
                final int i110 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i18) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i111 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i112 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i111) {
                                        case 0:
                                            int i113 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i112 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i112);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i114 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i115 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i112 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i112);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i116 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i112 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i113 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i112) {
                                        case 0:
                                            int i114 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i113 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i113);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i115 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i116 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i113 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i113);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i117 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i113 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i19) {
                                        case 0:
                                            int i114 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i113 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i113);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i115 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i116 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i113 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i113);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i117 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i113 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i110) {
                                        case 0:
                                            int i114 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i113 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i113);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i115 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i116 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i113 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i113);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i117 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i113 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i114 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i115 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i116 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i117 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i20 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 < 33) {
                            if (i22 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i23 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str2 = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str2, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        final int i19 = 9;
        findViewById(R.id.share_button).setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i110 = 0;
                final int i111 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i19) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i112 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i113 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i112) {
                                        case 0:
                                            int i114 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i113 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i113);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i115 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i116 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i113 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i113);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i117 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i113 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i114 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i113) {
                                        case 0:
                                            int i115 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i116 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i117 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i118 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i114 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i110) {
                                        case 0:
                                            int i115 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i116 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i117 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i118 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i114 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i111) {
                                        case 0:
                                            int i115 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i116 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i117 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i118 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i114 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i115 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i116 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i117 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i118 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i20 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 < 33) {
                            if (i22 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i23 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str2 = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str2, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        final int i20 = 10;
        findViewById(R.id.back).setOnClickListener(new View.OnClickListener(this) { // from class: w2.e

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityPlayer f8938n;

            {
                this.f8938n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i110 = 0;
                final int i111 = 1;
                final ActivityPlayer activityPlayer = this.f8938n;
                switch (i20) {
                    case 0:
                        AbstractC0000a.m16Q(activityPlayer.f2178z);
                        if (!activityPlayer.f2166O.m5554f(activityPlayer.f2171s)) {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite);
                            activityPlayer.f2166O.m5552c(activityPlayer.f2171s);
                        } else {
                            activityPlayer.f2178z.setImageResource(R.drawable.ic_favorite_border);
                            activityPlayer.f2166O.m5553d(activityPlayer.f2171s);
                        }
                        break;
                    case 1:
                        AbstractC0000a.m16Q(activityPlayer.f2177y);
                        if (!activityPlayer.f2165N.f3389a.getBoolean("isTimerOn", false)) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityPlayer);
                            View viewInflate = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep, (ViewGroup) null);
                            builder.setView(viewInflate);
                            builder.setCancelable(true);
                            final AlertDialog alertDialogCreate = builder.create();
                            Slider slider = (Slider) viewInflate.findViewById(R.id.seek_bar_timer);
                            slider.setValueFrom(1.0f);
                            slider.setValueTo(120.0f);
                            slider.setValue(activityPlayer.f2161J);
                            slider.f1896y.add(new C5954g(activityPlayer, (TextView) viewInflate.findViewById(R.id.txt_minutes)));
                            final int i112 = 2;
                            viewInflate.findViewById(R.id.action_active).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i114 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i112) {
                                        case 0:
                                            int i115 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i116 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i117 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i118 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            View viewFindViewById = viewInflate.findViewById(R.id.action_cancel);
                            final int i113 = 3;
                            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i114 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i113) {
                                        case 0:
                                            int i115 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i116 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i117 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i118 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window = alertDialogCreate.getWindow();
                                Objects.requireNonNull(window);
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate.show();
                            }
                        } else {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(activityPlayer);
                            View viewInflate2 = activityPlayer.getLayoutInflater().inflate(R.layout.dialog_player_sleep_rest, (ViewGroup) null);
                            builder2.setView(viewInflate2);
                            builder2.setCancelable(true);
                            final AlertDialog alertDialogCreate2 = builder2.create();
                            activityPlayer.m1321f((TextView) viewInflate2.findViewById(R.id.countdown), activityPlayer.f2165N.f3389a.getLong("sleepTime", 0L));
                            viewInflate2.findViewById(R.id.action_stop).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i114 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i110) {
                                        case 0:
                                            int i115 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i116 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i117 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i118 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener() { // from class: w2.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i114 = C3075C.BUFFER_FLAG_FIRST_SAMPLE;
                                    AlertDialog alertDialog = alertDialogCreate2;
                                    ActivityPlayer activityPlayer2 = activityPlayer;
                                    switch (i111) {
                                        case 0:
                                            int i115 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), activityPlayer2.f2165N.f3389a.getInt("sleepIndex", 0), new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager != null) {
                                                alarmManager.cancel(broadcast);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.FALSE, 0L);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_off);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 1:
                                            int i116 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        case 2:
                                            int i117 = ActivityPlayer.f2151T;
                                            activityPlayer2.getClass();
                                            long jCurrentTimeMillis = (activityPlayer2.f2161J * 60000) + System.currentTimeMillis();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                i114 = 201326592;
                                            }
                                            PendingIntent broadcast2 = PendingIntent.getBroadcast(activityPlayer2.getApplicationContext(), 0, new Intent(activityPlayer2.getApplicationContext(), (Class<?>) PlayerSleepReceiver.class), i114);
                                            AlarmManager alarmManager2 = (AlarmManager) activityPlayer2.getSystemService("alarm");
                                            if (alarmManager2 != null) {
                                                alarmManager2.setAndAllowWhileIdle(0, jCurrentTimeMillis, broadcast2);
                                            }
                                            activityPlayer2.f2165N.m2420a(Boolean.TRUE, jCurrentTimeMillis);
                                            activityPlayer2.f2177y.setImageResource(R.drawable.ic_alarm_on);
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                        default:
                                            int i118 = ActivityPlayer.f2151T;
                                            if (!activityPlayer2.isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                            break;
                                    }
                                }
                            });
                            if (!activityPlayer.isFinishing()) {
                                Window window2 = alertDialogCreate2.getWindow();
                                Objects.requireNonNull(window2);
                                window2.setBackgroundDrawable(new ColorDrawable(0));
                                alertDialogCreate2.show();
                            }
                        }
                        break;
                    case 2:
                        int i114 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService = activityPlayer.f2162K;
                        if (playerService != null) {
                            ExoPlayer exoPlayer = playerService.f2230n;
                            if (exoPlayer != null && exoPlayer.getPlayWhenReady()) {
                                activityPlayer.f2162K.m1341e();
                            } else {
                                activityPlayer.f2162K.m1343g();
                            }
                        }
                        break;
                    case 3:
                        int i115 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService2 = activityPlayer.f2162K;
                        if (playerService2 != null) {
                            playerService2.m1340d();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 4:
                        int i116 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        PlayerService playerService3 = activityPlayer.f2162K;
                        if (playerService3 != null) {
                            playerService3.m1345i();
                        }
                        activityPlayer.m1326l();
                        break;
                    case 5:
                        int i117 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z6 = activityPlayer.f2165N.f3389a.getBoolean("playerRandom", false);
                        activityPlayer.m1329o(true ^ z6);
                        if (!z6) {
                            activityPlayer.m1330p(false);
                        }
                        break;
                    case 6:
                        int i118 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        boolean z10 = activityPlayer.f2165N.f3389a.getBoolean("playerRepeat", false);
                        activityPlayer.m1330p(true ^ z10);
                        if (!z10) {
                            activityPlayer.m1329o(false);
                        }
                        break;
                    case 7:
                        int i21 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        Intent intent2 = new Intent(activityPlayer.getApplicationContext(), (Class<?>) ActivityLyrics.class);
                        intent2.putExtra("StringExtraLyrics", activityPlayer.f2171s.f2006o);
                        activityPlayer.startActivity(intent2);
                        activityPlayer.overridePendingTransition(R.anim.pending_bottom, R.anim.pending_top);
                        break;
                    case 8:
                        int i22 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        int i23 = Build.VERSION.SDK_INT;
                        if (i23 < 33) {
                            if (i23 < 29) {
                                if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0 || AbstractC4309b.m2924a(activityPlayer, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                    AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 114);
                                }
                            } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                            }
                        } else if (AbstractC4309b.m2924a(activityPlayer, "android.permission.READ_MEDIA_AUDIO") != 0) {
                            AbstractC4196b.m2842d(activityPlayer, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 114);
                        }
                        if (!activityPlayer.m1324j().exists()) {
                            AbstractC4243a.m2897e(activityPlayer, view, new C3175a(activityPlayer, 18));
                        } else {
                            Toast.makeText(activityPlayer.getApplicationContext(), activityPlayer.getString(R.string.download_existed), 0).show();
                        }
                        break;
                    case 9:
                        int i24 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        File fileM1324j = activityPlayer.m1324j();
                        if (!fileM1324j.exists()) {
                            File file = new File(activityPlayer.getApplicationContext().getExternalFilesDir("media"), AbstractC3545a.m2386h(activityPlayer.f2167P, ".mp3"));
                            Context applicationContext2 = activityPlayer.getApplicationContext();
                            String str2 = activityPlayer.f2168Q;
                            C5537c c5537c = new C5537c();
                            c5537c.f7691n = activityPlayer;
                            c5537c.f7690m = file;
                            new C0018d(applicationContext2, str2, file, c5537c);
                        } else {
                            activityPlayer.m1325k(fileM1324j);
                        }
                        break;
                    default:
                        int i25 = ActivityPlayer.f2151T;
                        activityPlayer.getClass();
                        AbstractC0000a.m16Q(view);
                        if (activityPlayer.f2172t == 1) {
                            activityPlayer.startActivity(new Intent(activityPlayer.getApplicationContext(), (Class<?>) MainActivity.class));
                        }
                        activityPlayer.finish();
                        break;
                }
            }
        });
        getOnBackPressedDispatcher().m306a(this, new C0192v0(this, 1));
    }

    @Override // p105i.AbstractActivityC4478i, androidx.fragment.app.AbstractActivityC0162l0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.f2163L) {
            unbindService(this.f2170S);
            this.f2163L = false;
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (iArr.length <= 0 || iArr[0] != 0) {
            Toast.makeText(this, "Ops..Permission Denied", 0).show();
        } else if (i10 == 114) {
            m1327m();
        } else {
            Toast.makeText(this, "Unknown request code!", 0).show();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m1330p(boolean z6) {
        this.f2155D.setImageResource(z6 ? R.drawable.ic_repeat_on : R.drawable.ic_repeat_off);
        SharedPreferences.Editor editor = this.f2165N.f3390b;
        editor.putBoolean("playerRepeat", z6);
        editor.apply();
        PlayerService playerService = this.f2162K;
        if (playerService != null) {
            playerService.f2237u = z6;
            ExoPlayer exoPlayer = playerService.f2230n;
            if (exoPlayer != null) {
                if (z6) {
                    exoPlayer.setRepeatMode(1);
                } else {
                    exoPlayer.setRepeatMode(0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final Uri m1331q(String str) {
        File file = new File(str);
        C4310c c4310cM439c = FileProvider.m439c(getApplicationContext(), getPackageName() + ".FileProvider");
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : c4310cM439c.f4338b.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                if (FileProvider.m438a(canonicalPath).startsWith(FileProvider.m438a(path) + '/') && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry == null) {
                throw new IllegalArgumentException(AbstractC5201a.m4272j("Failed to find configured root that contains ", canonicalPath));
            }
            String path2 = ((File) entry.getValue()).getPath();
            return new Uri.Builder().scheme("content").authority(c4310cM439c.f4337a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
        }
    }
}
