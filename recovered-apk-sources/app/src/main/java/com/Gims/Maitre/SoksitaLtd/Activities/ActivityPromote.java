package com.Gims.Maitre.SoksitaLtd.Activities;

import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.Gims.Maitre.SoksitaLtd.R;
import java.util.ArrayList;
import p049d5.ViewOnClickListenerC3991a;
import p096h3.C4422a;
import p105i.AbstractActivityC4478i;
import p272x2.C6043c;

/* JADX INFO: loaded from: classes.dex */
public class ActivityPromote extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f2185s = 0;

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_promote_apps);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.empty);
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        ArrayList arrayList = C4422a.f4725e;
        if (arrayList.isEmpty()) {
            recyclerView.setVisibility(8);
            linearLayout.setVisibility(0);
        } else {
            recyclerView.setVisibility(0);
            linearLayout.setVisibility(8);
            recyclerView.setAdapter(new C6043c(getApplicationContext(), arrayList));
        }
        findViewById(R.id.back).setOnClickListener(new ViewOnClickListenerC3991a(this, 7));
    }
}
