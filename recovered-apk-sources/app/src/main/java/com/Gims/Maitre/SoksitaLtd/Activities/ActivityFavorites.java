package com.Gims.Maitre.SoksitaLtd.Activities;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.Gims.Maitre.SoksitaLtd.R;
import java.util.ArrayList;
import p029c3.C0445a;
import p072f3.AbstractC4243a;
import p105i.AbstractActivityC4478i;
import p176o6.C5216c;
import p260w2.ViewOnClickListenerC5949b;
import p272x2.C6043c;
import p283y2.C6120a;

/* JADX INFO: loaded from: classes.dex */
public class ActivityFavorites extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ int f2140x = 0;

    /* JADX INFO: renamed from: s */
    public RecyclerView f2141s;

    /* JADX INFO: renamed from: t */
    public LinearLayout f2142t;

    /* JADX INFO: renamed from: u */
    public ImageView f2143u;

    /* JADX INFO: renamed from: v */
    public C6120a f2144v;

    /* JADX INFO: renamed from: w */
    public C6043c f2145w;

    /* JADX INFO: renamed from: f */
    public final void m1318f() {
        C6120a c6120a = this.f2144v;
        c6120a.getClass();
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = c6120a.getReadableDatabase();
        try {
            Cursor cursorQuery = readableDatabase.query("audioTable", null, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(new C0445a(cursorQuery.getString(cursorQuery.getColumnIndex("audioName")), cursorQuery.getString(cursorQuery.getColumnIndex("audioPath")), cursorQuery.getString(cursorQuery.getColumnIndex("audioLyrics")), 0));
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            cursorQuery.close();
            readableDatabase.close();
            C6043c c6043c = new C6043c(arrayList, 1);
            this.f2145w = c6043c;
            this.f2141s.setAdapter(c6043c);
            this.f2145w.notifyDataSetChanged();
            this.f2145w.f9196c = new C5216c(this, 26);
            this.f2143u.setOnClickListener(new ViewOnClickListenerC5949b(this, 1));
            if (arrayList.isEmpty()) {
                this.f2142t.setVisibility(0);
                this.f2143u.setVisibility(8);
            } else {
                this.f2142t.setVisibility(8);
                this.f2143u.setVisibility(0);
            }
        } catch (Throwable th3) {
            if (readableDatabase != null) {
                try {
                    readableDatabase.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_favorites);
        try {
            AbstractC4243a.m2895c(this, (RelativeLayout) findViewById(R.id.bannerLayout));
        } catch (Exception unused) {
        }
        this.f2144v = new C6120a(getApplicationContext());
        this.f2142t = (LinearLayout) findViewById(R.id.empty);
        this.f2143u = (ImageView) findViewById(R.id.clear_all);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        this.f2141s = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        m1318f();
        findViewById(R.id.back).setOnClickListener(new ViewOnClickListenerC5949b(this, 0));
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, android.app.Activity
    public final void onResume() {
        super.onResume();
        C6043c c6043c = this.f2145w;
        if (c6043c != null) {
            c6043c.notifyDataSetChanged();
        }
    }
}
