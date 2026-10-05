package com.Gims.Maitre.SoksitaLtd.Activities;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.C0290j;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.Gims.Maitre.SoksitaLtd.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p049d5.ViewOnClickListenerC3991a;
import p072f3.AbstractC4243a;
import p105i.AbstractActivityC4478i;
import p272x2.C6046f;

/* JADX INFO: loaded from: classes.dex */
public class ActivityLyrics extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ int f2146v = 0;

    /* JADX INFO: renamed from: s */
    public RecyclerView f2147s;

    /* JADX INFO: renamed from: t */
    public C6046f f2148t;

    /* JADX INFO: renamed from: u */
    public List f2149u = new ArrayList();

    public ActivityLyrics() {
        new Handler();
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_lyrics);
        try {
            AbstractC4243a.m2895c(this, (RelativeLayout) findViewById(R.id.bannerLayout));
        } catch (Exception unused) {
        }
        String stringExtra = getIntent().getStringExtra("StringExtraLyrics");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            findViewById(R.id.empty_lyrics).setVisibility(8);
        } else {
            this.f2149u = Arrays.asList(stringExtra.split("\n"));
            this.f2147s = (RecyclerView) findViewById(R.id.recyclerView);
            this.f2148t = new C6046f(this.f2149u);
            this.f2147s.setLayoutManager(new LinearLayoutManager(1));
            this.f2147s.setAdapter(this.f2148t);
            this.f2147s.setItemAnimator(new C0290j());
        }
        findViewById(R.id.back).setOnClickListener(new ViewOnClickListenerC3991a(this, 5));
    }
}
