package com.Gims.Maitre.SoksitaLtd.Activities;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import androidx.fragment.app.RunnableC0146g;
import com.Gims.Maitre.SoksitaLtd.MyApplication.MyApplication;
import com.Gims.Maitre.SoksitaLtd.R;
import p006a5.RunnableC0025e;
import p049d5.ViewOnClickListenerC3991a;
import p096h3.C4422a;
import p105i.AbstractActivityC4478i;
import p205r2.C5546l;
import p260w2.C5958k;

/* JADX INFO: loaded from: classes.dex */
public class ActivitySplash extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: u */
    public static final /* synthetic */ int f2187u = 0;

    /* JADX INFO: renamed from: s */
    public LinearLayout f2188s;

    /* JADX INFO: renamed from: t */
    public LinearLayout f2189t;

    /* JADX INFO: renamed from: f */
    public static void m1333f(ActivitySplash activitySplash, boolean z6) {
        new Thread(new RunnableC0146g(3, activitySplash, (MyApplication) activitySplash.getApplication(), z6)).start();
    }

    /* JADX INFO: renamed from: g */
    public final void m1334g() {
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0025e(this, 25), 1000L);
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_splash);
        this.f2188s = (LinearLayout) findViewById(R.id.loading);
        this.f2189t = (LinearLayout) findViewById(R.id.failed);
        this.f2188s.setVisibility(0);
        this.f2189t.setVisibility(8);
        C4422a c4422a = new C4422a(this);
        c4422a.f4730d = new C5546l(this, c4422a);
        findViewById(R.id.reconnect).setOnClickListener(new ViewOnClickListenerC3991a(this, 8));
        getOnBackPressedDispatcher().m306a(this, new C5958k(true));
    }
}
