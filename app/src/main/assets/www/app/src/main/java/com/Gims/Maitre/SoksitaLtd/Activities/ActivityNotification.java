package com.Gims.Maitre.SoksitaLtd.Activities;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivityNotification;
import com.Gims.Maitre.SoksitaLtd.R;
import p069f0.AbstractC4196b;
import p105i.AbstractActivityC4478i;

/* JADX INFO: loaded from: classes.dex */
public class ActivityNotification extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f2150s = 0;

    /* JADX INFO: renamed from: f */
    public final void m1319f() {
        startActivity(new Intent(getApplicationContext(), (Class<?>) MainActivity.class));
        finish();
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_notification);
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.getDecorView().setSystemUiVisibility(1024);
        window.setStatusBarColor(0);
        final int i10 = 0;
        findViewById(R.id.acceptPermission).setOnClickListener(new View.OnClickListener(this) { // from class: w2.d

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityNotification f8936n;

            {
                this.f8936n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityNotification activityNotification = this.f8936n;
                switch (i10) {
                    case 0:
                        int i11 = ActivityNotification.f2150s;
                        if (!(Build.VERSION.SDK_INT >= 33)) {
                            activityNotification.m1319f();
                        } else if (activityNotification.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                            activityNotification.m1319f();
                        } else {
                            AbstractC4196b.m2842d(activityNotification, new String[]{"android.permission.POST_NOTIFICATIONS"}, 22);
                        }
                        break;
                    default:
                        int i12 = ActivityNotification.f2150s;
                        activityNotification.m1319f();
                        break;
                }
            }
        });
        final int i11 = 1;
        findViewById(R.id.skipPermission).setOnClickListener(new View.OnClickListener(this) { // from class: w2.d

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivityNotification f8936n;

            {
                this.f8936n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityNotification activityNotification = this.f8936n;
                switch (i11) {
                    case 0:
                        int i12 = ActivityNotification.f2150s;
                        if (!(Build.VERSION.SDK_INT >= 33)) {
                            activityNotification.m1319f();
                        } else if (activityNotification.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                            activityNotification.m1319f();
                        } else {
                            AbstractC4196b.m2842d(activityNotification, new String[]{"android.permission.POST_NOTIFICATIONS"}, 22);
                        }
                        break;
                    default:
                        int i13 = ActivityNotification.f2150s;
                        activityNotification.m1319f();
                        break;
                }
            }
        });
    }

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 22 && iArr.length > 0 && iArr[0] == 0) {
            m1319f();
        }
    }
}
