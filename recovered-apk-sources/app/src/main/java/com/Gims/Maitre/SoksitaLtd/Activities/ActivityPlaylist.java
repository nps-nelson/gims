package com.Gims.Maitre.SoksitaLtd.Activities;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.Gims.Maitre.SoksitaLtd.R;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p049d5.ViewOnClickListenerC3991a;
import p072f3.AbstractC4243a;
import p105i.AbstractActivityC4478i;
import p205r2.C5539e;
import p205r2.C5543i;
import p272x2.C6048h;
import p293z2.RunnableC6193a;

/* JADX INFO: loaded from: classes.dex */
public class ActivityPlaylist extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ int f2179x = 0;

    /* JADX INFO: renamed from: s */
    public RecyclerView f2180s;

    /* JADX INFO: renamed from: t */
    public LottieAnimationView f2181t;

    /* JADX INFO: renamed from: u */
    public LinearLayout f2182u;

    /* JADX INFO: renamed from: v */
    public LinearLayout f2183v;

    /* JADX INFO: renamed from: w */
    public C6048h f2184w;

    /* JADX INFO: renamed from: f */
    public final void m1332f(int i10) {
        if (i10 == 0) {
            this.f2182u.setVisibility(0);
            this.f2181t.playAnimation();
            this.f2180s.setVisibility(8);
            this.f2183v.setVisibility(8);
            return;
        }
        if (i10 == 1) {
            this.f2181t.cancelAnimation();
            this.f2182u.setVisibility(8);
            this.f2180s.setVisibility(0);
            this.f2183v.setVisibility(8);
            return;
        }
        if (i10 != 2) {
            return;
        }
        this.f2181t.cancelAnimation();
        this.f2182u.setVisibility(8);
        this.f2180s.setVisibility(8);
        this.f2183v.setVisibility(0);
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_playlist);
        if (AbstractC4243a.m2893a(getApplicationContext()).f3389a.getInt("NativeRow", 0) == 0) {
            try {
                AbstractC4243a.m2895c(this, (RelativeLayout) findViewById(R.id.bannerLayout));
            } catch (Exception unused) {
            }
        }
        this.f2182u = (LinearLayout) findViewById(R.id.layout_loading);
        this.f2181t = (LottieAnimationView) findViewById(R.id.lottie_loading);
        this.f2183v = (LinearLayout) findViewById(R.id.empty);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        this.f2180s = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        m1332f(0);
        C5543i c5543i = new C5543i();
        c5543i.f7706a = new ArrayList();
        c5543i.f7707b = this;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        c5543i.f7708c = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.submit(new RunnableC6193a(c5543i, 0));
        C5539e c5539e = new C5539e();
        c5539e.f7695b = this;
        c5539e.f7694a = c5543i;
        c5543i.f7709d = c5539e;
        findViewById(R.id.back).setOnClickListener(new ViewOnClickListenerC3991a(this, 6));
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, android.app.Activity
    public final void onResume() {
        super.onResume();
        C6048h c6048h = this.f2184w;
        if (c6048h != null) {
            c6048h.notifyDataSetChanged();
        }
    }
}
