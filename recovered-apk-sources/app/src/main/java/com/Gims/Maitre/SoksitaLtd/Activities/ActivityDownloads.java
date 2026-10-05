package com.Gims.Maitre.SoksitaLtd.Activities;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.Gims.Maitre.SoksitaLtd.R;
import java.io.File;
import java.util.ArrayList;
import p000a.AbstractC0000a;
import p029c3.C0445a;
import p049d5.ViewOnClickListenerC3991a;
import p072f3.AbstractC4243a;
import p105i.AbstractActivityC4478i;
import p108i2.C4521k;
import p272x2.C6043c;

/* JADX INFO: loaded from: classes.dex */
public class ActivityDownloads extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ int f2136v = 0;

    /* JADX INFO: renamed from: s */
    public RecyclerView f2137s;

    /* JADX INFO: renamed from: t */
    public LinearLayout f2138t;

    /* JADX INFO: renamed from: u */
    public C6043c f2139u;

    /* JADX INFO: renamed from: f */
    public final void m1317f() {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        File fileM4E = AbstractC0000a.m4E(getApplicationContext());
        if (fileM4E.exists() && fileM4E.isDirectory() && (fileArrListFiles = fileM4E.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                if (file.getName().endsWith(".mp3")) {
                    String absolutePath = file.getAbsolutePath();
                    String name = file.getName();
                    int iLastIndexOf = name.lastIndexOf(46);
                    if (iLastIndexOf > 0) {
                        name = name.substring(0, iLastIndexOf);
                    }
                    arrayList.add(new C0445a(name, absolutePath, "", -1));
                }
            }
        }
        C6043c c6043c = new C6043c(arrayList, 0);
        this.f2139u = c6043c;
        this.f2137s.setAdapter(c6043c);
        this.f2139u.notifyDataSetChanged();
        this.f2139u.f9196c = new C4521k(this, 29);
        if (arrayList.isEmpty()) {
            this.f2138t.setVisibility(0);
        } else {
            this.f2138t.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_downloads);
        try {
            AbstractC4243a.m2895c(this, (RelativeLayout) findViewById(R.id.bannerLayout));
        } catch (Exception unused) {
        }
        this.f2138t = (LinearLayout) findViewById(R.id.empty);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        this.f2137s = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        m1317f();
        findViewById(R.id.back).setOnClickListener(new ViewOnClickListenerC3991a(this, 4));
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, android.app.Activity
    public final void onResume() {
        super.onResume();
        C6043c c6043c = this.f2139u;
        if (c6043c != null) {
            c6043c.notifyDataSetChanged();
        }
    }
}
