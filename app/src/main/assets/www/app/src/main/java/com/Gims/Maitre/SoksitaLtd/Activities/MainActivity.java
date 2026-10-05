package com.Gims.Maitre.SoksitaLtd.Activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.fragment.app.C0192v0;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivityDownloads;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivityFavorites;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivityPlaylist;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivityPromote;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivitySettings;
import com.Gims.Maitre.SoksitaLtd.Activities.MainActivity;
import com.Gims.Maitre.SoksitaLtd.R;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import p000a.AbstractC0000a;
import p019b3.C0398b;
import p019b3.C0399c;
import p047d3.C3981a;
import p072f3.AbstractC4243a;
import p076f7.C4256e;
import p098h5.C4426a;
import p098h5.C4430e;
import p098h5.C4432g;
import p105i.AbstractActivityC4478i;
import p105i.C4470e;
import p105i.DialogInterfaceC4472f;
import p109i3.C4528b;
import p111i5.C4545h;
import p111i5.C4548k;
import p123j5.AbstractC4598a;
import p142l3.C4775d;
import p142l3.C4776e;
import p152m3.C4877d;
import p205r2.C5546l;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: u */
    public static final /* synthetic */ int f2191u = 0;

    /* JADX INFO: renamed from: s */
    public DialogInterfaceC4472f f2192s;

    /* JADX INFO: renamed from: t */
    public C3981a f2193t;

    /* JADX INFO: renamed from: f */
    public final void m1335f() {
        Context applicationContext = getApplicationContext();
        AbstractC4243a.f4219b = AbstractC4243a.m2893a(applicationContext).f3389a.getInt("AdInterval", 1);
        if (TextUtils.isEmpty(AbstractC4243a.m2893a(this).f3389a.getString("InterstitialNetwork", ""))) {
            return;
        }
        if (!AbstractC4243a.m2894b(this, "admob")) {
            if (AbstractC4243a.m2894b(this, "facebook")) {
                if (C4877d.f6074d == null) {
                    C4877d.f6074d = new C4877d();
                }
                C4877d.f6074d.m3852a(applicationContext);
                return;
            }
            return;
        }
        String string = AbstractC4243a.m2893a(applicationContext).f3389a.getString("AdMobInterstitial", "");
        C4776e c4776eM3692a = C4776e.m3692a();
        c4776eM3692a.getClass();
        if (TextUtils.isEmpty(string) || c4776eM3692a.f5667a != null) {
            return;
        }
        InterstitialAd.load(applicationContext, string, new AdRequest.Builder().build(), new C4775d(c4776eM3692a, applicationContext, string));
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Task task;
        String str;
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            applicationContext = this;
        }
        C5546l c5546l = new C5546l(new C4432g(applicationContext));
        C4432g c4432g = (C4432g) c5546l.f7715n;
        Object[] objArr = {c4432g.f4753b};
        C4256e c4256e = C4432g.f4751c;
        c4256e.m2908b("requestInAppReview (%s)", objArr);
        C4548k c4548k = c4432g.f4752a;
        if (c4548k == null) {
            Object[] objArr2 = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                C4256e.m2906d(c4256e.f4240b, "Play Store app is either not installed or not the official version", objArr2);
            }
            Locale locale = Locale.getDefault();
            HashMap map = AbstractC4598a.f5323a;
            if (map.containsKey(-1)) {
                str = ((String) map.get(-1)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) AbstractC4598a.f5324b.get(-1)) + ")";
            } else {
                str = "";
            }
            task = Tasks.forException(new C4426a(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, str))));
        } else {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            c4548k.m3330a().post(new C4545h(c4548k, taskCompletionSource, taskCompletionSource, new C4430e(c4432g, taskCompletionSource, taskCompletionSource)));
            task = taskCompletionSource.getTask();
        }
        task.addOnCompleteListener(new C0398b(0, c5546l, this)).addOnFailureListener(new C0399c(0));
        C3981a c3981a = new C3981a(getApplicationContext(), 2);
        this.f2193t = c3981a;
        if (c3981a.f3389a.getBoolean("AppPrivacy", false)) {
            m1335f();
        } else {
            C4470e c4470e = new C4470e(this);
            View viewInflate = getLayoutInflater().inflate(R.layout.dialog_terms, (ViewGroup) null);
            c4470e.setView(viewInflate);
            c4470e.f4873a.getClass();
            final DialogInterfaceC4472f dialogInterfaceC4472fCreate = c4470e.create();
            final int i10 = 9;
            viewInflate.findViewById(R.id.privacy).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ MainActivity f8950n;

                {
                    this.f8950n = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity mainActivity = this.f8950n;
                    switch (i10) {
                        case 0:
                            int i11 = MainActivity.f2191u;
                            mainActivity.getClass();
                            AbstractC0000a.m16Q(view);
                            mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                            break;
                        case 1:
                            int i12 = MainActivity.f2191u;
                            if (!mainActivity.isFinishing()) {
                                mainActivity.f2192s.dismiss();
                                mainActivity.finishAndRemoveTask();
                            }
                            break;
                        case 2:
                            int i13 = MainActivity.f2191u;
                            if (!mainActivity.isFinishing()) {
                                mainActivity.f2192s.dismiss();
                            }
                            break;
                        case 3:
                            int i14 = MainActivity.f2191u;
                            mainActivity.getClass();
                            AbstractC0000a.m16Q(view);
                            mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                            break;
                        case 4:
                            int i15 = MainActivity.f2191u;
                            mainActivity.getClass();
                            AbstractC0000a.m16Q(view);
                            mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                            break;
                        case 5:
                            int i16 = MainActivity.f2191u;
                            mainActivity.getClass();
                            AbstractC0000a.m16Q(view);
                            mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                            break;
                        case 6:
                            int i17 = MainActivity.f2191u;
                            mainActivity.getClass();
                            AbstractC0000a.m16Q(view);
                            AbstractC0000a.m18S(mainActivity.getApplicationContext());
                            break;
                        case 7:
                            int i18 = MainActivity.f2191u;
                            mainActivity.getClass();
                            AbstractC0000a.m16Q(view);
                            AbstractC0000a.m17R(mainActivity.getApplicationContext());
                            break;
                        case 8:
                            int i19 = MainActivity.f2191u;
                            mainActivity.getClass();
                            AbstractC0000a.m16Q(view);
                            mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                            break;
                        default:
                            int i20 = MainActivity.f2191u;
                            AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                            break;
                    }
                }
            });
            final int i11 = 0;
            viewInflate.findViewById(R.id.action_accept).setOnClickListener(new View.OnClickListener(this) { // from class: w2.m

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ MainActivity f8952n;

                {
                    this.f8952n = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DialogInterfaceC4472f dialogInterfaceC4472f = dialogInterfaceC4472fCreate;
                    MainActivity mainActivity = this.f8952n;
                    switch (i11) {
                        case 0:
                            int i12 = MainActivity.f2191u;
                            if (!mainActivity.isFinishing()) {
                                dialogInterfaceC4472f.dismiss();
                                SharedPreferences.Editor editor = mainActivity.f2193t.f3390b;
                                editor.putBoolean("AppPrivacy", true);
                                editor.apply();
                                mainActivity.m1335f();
                            }
                            break;
                        default:
                            int i13 = MainActivity.f2191u;
                            if (!mainActivity.isFinishing()) {
                                dialogInterfaceC4472f.dismiss();
                                mainActivity.finishAndRemoveTask();
                            }
                            break;
                    }
                }
            });
            final int i12 = 1;
            viewInflate.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener(this) { // from class: w2.m

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ MainActivity f8952n;

                {
                    this.f8952n = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DialogInterfaceC4472f dialogInterfaceC4472f = dialogInterfaceC4472fCreate;
                    MainActivity mainActivity = this.f8952n;
                    switch (i12) {
                        case 0:
                            int i13 = MainActivity.f2191u;
                            if (!mainActivity.isFinishing()) {
                                dialogInterfaceC4472f.dismiss();
                                SharedPreferences.Editor editor = mainActivity.f2193t.f3390b;
                                editor.putBoolean("AppPrivacy", true);
                                editor.apply();
                                mainActivity.m1335f();
                            }
                            break;
                        default:
                            int i14 = MainActivity.f2191u;
                            if (!mainActivity.isFinishing()) {
                                dialogInterfaceC4472f.dismiss();
                                mainActivity.finishAndRemoveTask();
                            }
                            break;
                    }
                }
            });
            if (!isFinishing()) {
                Window window = dialogInterfaceC4472fCreate.getWindow();
                Objects.requireNonNull(window);
                window.setBackgroundDrawable(new ColorDrawable(0));
                dialogInterfaceC4472fCreate.show();
            }
        }
        final int i13 = 0;
        findViewById(R.id.btn_card_play).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ MainActivity f8950n;

            {
                this.f8950n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = this.f8950n;
                switch (i13) {
                    case 0:
                        int i14 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                        break;
                    case 1:
                        int i15 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                            mainActivity.finishAndRemoveTask();
                        }
                        break;
                    case 2:
                        int i16 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                        }
                        break;
                    case 3:
                        int i17 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                        break;
                    case 4:
                        int i18 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                        break;
                    case 5:
                        int i19 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                        break;
                    case 6:
                        int i110 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m18S(mainActivity.getApplicationContext());
                        break;
                    case 7:
                        int i111 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m17R(mainActivity.getApplicationContext());
                        break;
                    case 8:
                        int i112 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                        break;
                    default:
                        int i20 = MainActivity.f2191u;
                        AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                }
            }
        });
        final int i14 = 3;
        findViewById(R.id.btn_card_favourite).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ MainActivity f8950n;

            {
                this.f8950n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = this.f8950n;
                switch (i14) {
                    case 0:
                        int i15 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                        break;
                    case 1:
                        int i16 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                            mainActivity.finishAndRemoveTask();
                        }
                        break;
                    case 2:
                        int i17 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                        }
                        break;
                    case 3:
                        int i18 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                        break;
                    case 4:
                        int i19 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                        break;
                    case 5:
                        int i110 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                        break;
                    case 6:
                        int i111 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m18S(mainActivity.getApplicationContext());
                        break;
                    case 7:
                        int i112 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m17R(mainActivity.getApplicationContext());
                        break;
                    case 8:
                        int i113 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                        break;
                    default:
                        int i20 = MainActivity.f2191u;
                        AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                }
            }
        });
        final int i15 = 4;
        findViewById(R.id.btn_card_downloads).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ MainActivity f8950n;

            {
                this.f8950n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = this.f8950n;
                switch (i15) {
                    case 0:
                        int i16 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                        break;
                    case 1:
                        int i17 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                            mainActivity.finishAndRemoveTask();
                        }
                        break;
                    case 2:
                        int i18 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                        }
                        break;
                    case 3:
                        int i19 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                        break;
                    case 4:
                        int i110 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                        break;
                    case 5:
                        int i111 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                        break;
                    case 6:
                        int i112 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m18S(mainActivity.getApplicationContext());
                        break;
                    case 7:
                        int i113 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m17R(mainActivity.getApplicationContext());
                        break;
                    case 8:
                        int i114 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                        break;
                    default:
                        int i20 = MainActivity.f2191u;
                        AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                }
            }
        });
        final int i16 = 5;
        findViewById(R.id.btn_more_apps).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ MainActivity f8950n;

            {
                this.f8950n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = this.f8950n;
                switch (i16) {
                    case 0:
                        int i17 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                        break;
                    case 1:
                        int i18 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                            mainActivity.finishAndRemoveTask();
                        }
                        break;
                    case 2:
                        int i19 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                        }
                        break;
                    case 3:
                        int i110 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                        break;
                    case 4:
                        int i111 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                        break;
                    case 5:
                        int i112 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                        break;
                    case 6:
                        int i113 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m18S(mainActivity.getApplicationContext());
                        break;
                    case 7:
                        int i114 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m17R(mainActivity.getApplicationContext());
                        break;
                    case 8:
                        int i115 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                        break;
                    default:
                        int i20 = MainActivity.f2191u;
                        AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                }
            }
        });
        final int i17 = 6;
        findViewById(R.id.btn_share).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ MainActivity f8950n;

            {
                this.f8950n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = this.f8950n;
                switch (i17) {
                    case 0:
                        int i18 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                        break;
                    case 1:
                        int i19 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                            mainActivity.finishAndRemoveTask();
                        }
                        break;
                    case 2:
                        int i110 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                        }
                        break;
                    case 3:
                        int i111 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                        break;
                    case 4:
                        int i112 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                        break;
                    case 5:
                        int i113 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                        break;
                    case 6:
                        int i114 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m18S(mainActivity.getApplicationContext());
                        break;
                    case 7:
                        int i115 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m17R(mainActivity.getApplicationContext());
                        break;
                    case 8:
                        int i116 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                        break;
                    default:
                        int i20 = MainActivity.f2191u;
                        AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                }
            }
        });
        final int i18 = 7;
        findViewById(R.id.btn_rate_us).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ MainActivity f8950n;

            {
                this.f8950n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = this.f8950n;
                switch (i18) {
                    case 0:
                        int i19 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                        break;
                    case 1:
                        int i110 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                            mainActivity.finishAndRemoveTask();
                        }
                        break;
                    case 2:
                        int i111 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                        }
                        break;
                    case 3:
                        int i112 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                        break;
                    case 4:
                        int i113 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                        break;
                    case 5:
                        int i114 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                        break;
                    case 6:
                        int i115 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m18S(mainActivity.getApplicationContext());
                        break;
                    case 7:
                        int i116 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m17R(mainActivity.getApplicationContext());
                        break;
                    case 8:
                        int i117 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                        break;
                    default:
                        int i20 = MainActivity.f2191u;
                        AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                }
            }
        });
        final int i19 = 8;
        findViewById(R.id.btn_settings).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ MainActivity f8950n;

            {
                this.f8950n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = this.f8950n;
                switch (i19) {
                    case 0:
                        int i110 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                        break;
                    case 1:
                        int i111 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                            mainActivity.finishAndRemoveTask();
                        }
                        break;
                    case 2:
                        int i112 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                        }
                        break;
                    case 3:
                        int i113 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                        break;
                    case 4:
                        int i114 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                        break;
                    case 5:
                        int i115 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                        break;
                    case 6:
                        int i116 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m18S(mainActivity.getApplicationContext());
                        break;
                    case 7:
                        int i117 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m17R(mainActivity.getApplicationContext());
                        break;
                    case 8:
                        int i118 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                        break;
                    default:
                        int i20 = MainActivity.f2191u;
                        AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                }
            }
        });
        C4470e c4470e2 = new C4470e(this);
        View viewInflate2 = getLayoutInflater().inflate(R.layout.dialog_exit, (ViewGroup) null);
        c4470e2.setView(viewInflate2);
        c4470e2.f4873a.getClass();
        this.f2192s = c4470e2.create();
        C4528b c4528b = new C4528b();
        c4528b.f5089a = 3;
        c4528b.f5090b = R.color.color_main_app;
        c4528b.f5091c = 50.0f;
        c4528b.f5092d = R.color.dark_medium;
        c4528b.f5094f = 15.0f;
        c4528b.f5093e = R.color.dark_medium;
        c4528b.f5096h = R.color.dark_light;
        c4528b.f5095g = 1;
        c4528b.f5097i = R.color.color_main_app;
        c4528b.f5098j = R.color.white;
        c4528b.f5099k = 20;
        c4528b.f5100l = 10;
        c4528b.f5101m = 20;
        c4528b.f5102n = 10;
        AbstractC4243a.m2896d(this, c4528b, (RelativeLayout) viewInflate2.findViewById(R.id.nativeLayout), null);
        final int i20 = 1;
        viewInflate2.findViewById(R.id.action_exit).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ MainActivity f8950n;

            {
                this.f8950n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = this.f8950n;
                switch (i20) {
                    case 0:
                        int i110 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                        break;
                    case 1:
                        int i111 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                            mainActivity.finishAndRemoveTask();
                        }
                        break;
                    case 2:
                        int i112 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                        }
                        break;
                    case 3:
                        int i113 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                        break;
                    case 4:
                        int i114 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                        break;
                    case 5:
                        int i115 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                        break;
                    case 6:
                        int i116 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m18S(mainActivity.getApplicationContext());
                        break;
                    case 7:
                        int i117 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m17R(mainActivity.getApplicationContext());
                        break;
                    case 8:
                        int i118 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                        break;
                    default:
                        int i21 = MainActivity.f2191u;
                        AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                }
            }
        });
        final int i21 = 2;
        viewInflate2.findViewById(R.id.action_cancel).setOnClickListener(new View.OnClickListener(this) { // from class: w2.l

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ MainActivity f8950n;

            {
                this.f8950n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = this.f8950n;
                switch (i21) {
                    case 0:
                        int i110 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPlaylist.class));
                        break;
                    case 1:
                        int i111 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                            mainActivity.finishAndRemoveTask();
                        }
                        break;
                    case 2:
                        int i112 = MainActivity.f2191u;
                        if (!mainActivity.isFinishing()) {
                            mainActivity.f2192s.dismiss();
                        }
                        break;
                    case 3:
                        int i113 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityFavorites.class));
                        break;
                    case 4:
                        int i114 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityDownloads.class));
                        break;
                    case 5:
                        int i115 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivityPromote.class));
                        break;
                    case 6:
                        int i116 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m18S(mainActivity.getApplicationContext());
                        break;
                    case 7:
                        int i117 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        AbstractC0000a.m17R(mainActivity.getApplicationContext());
                        break;
                    case 8:
                        int i118 = MainActivity.f2191u;
                        mainActivity.getClass();
                        AbstractC0000a.m16Q(view);
                        mainActivity.startActivity(new Intent(mainActivity.getApplicationContext(), (Class<?>) ActivitySettings.class));
                        break;
                    default:
                        int i22 = MainActivity.f2191u;
                        AbstractC0000a.m19V(mainActivity.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                }
            }
        });
        getOnBackPressedDispatcher().m306a(this, new C0192v0(this, 2));
    }
}
