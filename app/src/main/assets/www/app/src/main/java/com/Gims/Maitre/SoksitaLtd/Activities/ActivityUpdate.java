package com.Gims.Maitre.SoksitaLtd.Activities;

import android.os.Bundle;
import com.Gims.Maitre.SoksitaLtd.R;
import p049d5.ViewOnClickListenerC3991a;
import p105i.AbstractActivityC4478i;
import p162n3.ViewOnClickListenerC5138a;

/* JADX INFO: loaded from: classes.dex */
public class ActivityUpdate extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f2190s = 0;

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_update);
        findViewById(R.id.update).setOnClickListener(new ViewOnClickListenerC5138a(2, this, getIntent().getStringExtra("StringExtraUpdate")));
        findViewById(R.id.close).setOnClickListener(new ViewOnClickListenerC3991a(this, 9));
    }
}
