package com.Gims.Maitre.SoksitaLtd.Activities;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.Gims.Maitre.SoksitaLtd.Activities.ActivitySettings;
import com.Gims.Maitre.SoksitaLtd.R;
import p000a.AbstractC0000a;
import p105i.AbstractActivityC4478i;

/* JADX INFO: loaded from: classes.dex */
public class ActivitySettings extends AbstractActivityC4478i {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f2186s = 0;

    @Override // androidx.fragment.app.AbstractActivityC0162l0, androidx.activity.AbstractActivityC0098o, p069f0.AbstractActivityC4205h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_settings);
        TextView textView = (TextView) findViewById(R.id.version);
        try {
            textView.setText("Version: " + getPackageManager().getPackageInfo(getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        final int i10 = 0;
        findViewById(R.id.privacy).setOnClickListener(new View.OnClickListener(this) { // from class: w2.j

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivitySettings f8948n;

            {
                this.f8948n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivitySettings activitySettings = this.f8948n;
                switch (i10) {
                    case 0:
                        int i11 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 1:
                        int i12 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 2:
                        int i13 = ActivitySettings.f2186s;
                        AbstractC0000a.m18S(activitySettings.getApplicationContext());
                        break;
                    case 3:
                        int i14 = ActivitySettings.f2186s;
                        Context applicationContext = activitySettings.getApplicationContext();
                        try {
                            String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Contact us about: " + applicationContext.getResources().getString(R.string.app_name) + " with package: " + applicationContext.getPackageName() + " with version: " + str);
                            intent.addFlags(268435456);
                            applicationContext.startActivity(Intent.createChooser(intent, "Contact").addFlags(268435456));
                        } catch (Exception unused2) {
                            Toast.makeText(applicationContext, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 4:
                        int i15 = ActivitySettings.f2186s;
                        Context applicationContext2 = activitySettings.getApplicationContext();
                        try {
                            String str2 = applicationContext2.getPackageManager().getPackageInfo(applicationContext2.getPackageName(), 0).versionName;
                            Intent intent2 = new Intent("android.intent.action.SENDTO");
                            intent2.setData(Uri.parse("mailto:"));
                            intent2.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent2.putExtra("android.intent.extra.SUBJECT", "App report about: " + applicationContext2.getResources().getString(R.string.app_name) + " with package: " + applicationContext2.getPackageName() + " with version: " + str2);
                            intent2.addFlags(268435456);
                            applicationContext2.startActivity(Intent.createChooser(intent2, "Report").addFlags(268435456));
                        } catch (Exception unused3) {
                            Toast.makeText(applicationContext2, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 5:
                        int i16 = ActivitySettings.f2186s;
                        AbstractC0000a.m17R(activitySettings.getApplicationContext());
                        break;
                    case 6:
                        int i17 = ActivitySettings.f2186s;
                        Context applicationContext3 = activitySettings.getApplicationContext();
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/developer?id=SoksitaLtd"));
                        intent3.setFlags(268468224);
                        intent3.addFlags(67108864);
                        try {
                            applicationContext3.startActivity(intent3);
                        } catch (Exception unused4) {
                            Toast.makeText(applicationContext3, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    default:
                        int i18 = ActivitySettings.f2186s;
                        activitySettings.finish();
                        break;
                }
            }
        });
        final int i11 = 1;
        findViewById(R.id.terms).setOnClickListener(new View.OnClickListener(this) { // from class: w2.j

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivitySettings f8948n;

            {
                this.f8948n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivitySettings activitySettings = this.f8948n;
                switch (i11) {
                    case 0:
                        int i12 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 1:
                        int i13 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 2:
                        int i14 = ActivitySettings.f2186s;
                        AbstractC0000a.m18S(activitySettings.getApplicationContext());
                        break;
                    case 3:
                        int i15 = ActivitySettings.f2186s;
                        Context applicationContext = activitySettings.getApplicationContext();
                        try {
                            String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Contact us about: " + applicationContext.getResources().getString(R.string.app_name) + " with package: " + applicationContext.getPackageName() + " with version: " + str);
                            intent.addFlags(268435456);
                            applicationContext.startActivity(Intent.createChooser(intent, "Contact").addFlags(268435456));
                        } catch (Exception unused2) {
                            Toast.makeText(applicationContext, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 4:
                        int i16 = ActivitySettings.f2186s;
                        Context applicationContext2 = activitySettings.getApplicationContext();
                        try {
                            String str2 = applicationContext2.getPackageManager().getPackageInfo(applicationContext2.getPackageName(), 0).versionName;
                            Intent intent2 = new Intent("android.intent.action.SENDTO");
                            intent2.setData(Uri.parse("mailto:"));
                            intent2.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent2.putExtra("android.intent.extra.SUBJECT", "App report about: " + applicationContext2.getResources().getString(R.string.app_name) + " with package: " + applicationContext2.getPackageName() + " with version: " + str2);
                            intent2.addFlags(268435456);
                            applicationContext2.startActivity(Intent.createChooser(intent2, "Report").addFlags(268435456));
                        } catch (Exception unused3) {
                            Toast.makeText(applicationContext2, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 5:
                        int i17 = ActivitySettings.f2186s;
                        AbstractC0000a.m17R(activitySettings.getApplicationContext());
                        break;
                    case 6:
                        int i18 = ActivitySettings.f2186s;
                        Context applicationContext3 = activitySettings.getApplicationContext();
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/developer?id=SoksitaLtd"));
                        intent3.setFlags(268468224);
                        intent3.addFlags(67108864);
                        try {
                            applicationContext3.startActivity(intent3);
                        } catch (Exception unused4) {
                            Toast.makeText(applicationContext3, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    default:
                        int i19 = ActivitySettings.f2186s;
                        activitySettings.finish();
                        break;
                }
            }
        });
        final int i12 = 2;
        findViewById(R.id.share).setOnClickListener(new View.OnClickListener(this) { // from class: w2.j

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivitySettings f8948n;

            {
                this.f8948n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivitySettings activitySettings = this.f8948n;
                switch (i12) {
                    case 0:
                        int i13 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 1:
                        int i14 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 2:
                        int i15 = ActivitySettings.f2186s;
                        AbstractC0000a.m18S(activitySettings.getApplicationContext());
                        break;
                    case 3:
                        int i16 = ActivitySettings.f2186s;
                        Context applicationContext = activitySettings.getApplicationContext();
                        try {
                            String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Contact us about: " + applicationContext.getResources().getString(R.string.app_name) + " with package: " + applicationContext.getPackageName() + " with version: " + str);
                            intent.addFlags(268435456);
                            applicationContext.startActivity(Intent.createChooser(intent, "Contact").addFlags(268435456));
                        } catch (Exception unused2) {
                            Toast.makeText(applicationContext, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 4:
                        int i17 = ActivitySettings.f2186s;
                        Context applicationContext2 = activitySettings.getApplicationContext();
                        try {
                            String str2 = applicationContext2.getPackageManager().getPackageInfo(applicationContext2.getPackageName(), 0).versionName;
                            Intent intent2 = new Intent("android.intent.action.SENDTO");
                            intent2.setData(Uri.parse("mailto:"));
                            intent2.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent2.putExtra("android.intent.extra.SUBJECT", "App report about: " + applicationContext2.getResources().getString(R.string.app_name) + " with package: " + applicationContext2.getPackageName() + " with version: " + str2);
                            intent2.addFlags(268435456);
                            applicationContext2.startActivity(Intent.createChooser(intent2, "Report").addFlags(268435456));
                        } catch (Exception unused3) {
                            Toast.makeText(applicationContext2, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 5:
                        int i18 = ActivitySettings.f2186s;
                        AbstractC0000a.m17R(activitySettings.getApplicationContext());
                        break;
                    case 6:
                        int i19 = ActivitySettings.f2186s;
                        Context applicationContext3 = activitySettings.getApplicationContext();
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/developer?id=SoksitaLtd"));
                        intent3.setFlags(268468224);
                        intent3.addFlags(67108864);
                        try {
                            applicationContext3.startActivity(intent3);
                        } catch (Exception unused4) {
                            Toast.makeText(applicationContext3, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    default:
                        int i110 = ActivitySettings.f2186s;
                        activitySettings.finish();
                        break;
                }
            }
        });
        final int i13 = 3;
        findViewById(R.id.contact_us).setOnClickListener(new View.OnClickListener(this) { // from class: w2.j

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivitySettings f8948n;

            {
                this.f8948n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivitySettings activitySettings = this.f8948n;
                switch (i13) {
                    case 0:
                        int i14 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 1:
                        int i15 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 2:
                        int i16 = ActivitySettings.f2186s;
                        AbstractC0000a.m18S(activitySettings.getApplicationContext());
                        break;
                    case 3:
                        int i17 = ActivitySettings.f2186s;
                        Context applicationContext = activitySettings.getApplicationContext();
                        try {
                            String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Contact us about: " + applicationContext.getResources().getString(R.string.app_name) + " with package: " + applicationContext.getPackageName() + " with version: " + str);
                            intent.addFlags(268435456);
                            applicationContext.startActivity(Intent.createChooser(intent, "Contact").addFlags(268435456));
                        } catch (Exception unused2) {
                            Toast.makeText(applicationContext, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 4:
                        int i18 = ActivitySettings.f2186s;
                        Context applicationContext2 = activitySettings.getApplicationContext();
                        try {
                            String str2 = applicationContext2.getPackageManager().getPackageInfo(applicationContext2.getPackageName(), 0).versionName;
                            Intent intent2 = new Intent("android.intent.action.SENDTO");
                            intent2.setData(Uri.parse("mailto:"));
                            intent2.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent2.putExtra("android.intent.extra.SUBJECT", "App report about: " + applicationContext2.getResources().getString(R.string.app_name) + " with package: " + applicationContext2.getPackageName() + " with version: " + str2);
                            intent2.addFlags(268435456);
                            applicationContext2.startActivity(Intent.createChooser(intent2, "Report").addFlags(268435456));
                        } catch (Exception unused3) {
                            Toast.makeText(applicationContext2, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 5:
                        int i19 = ActivitySettings.f2186s;
                        AbstractC0000a.m17R(activitySettings.getApplicationContext());
                        break;
                    case 6:
                        int i110 = ActivitySettings.f2186s;
                        Context applicationContext3 = activitySettings.getApplicationContext();
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/developer?id=SoksitaLtd"));
                        intent3.setFlags(268468224);
                        intent3.addFlags(67108864);
                        try {
                            applicationContext3.startActivity(intent3);
                        } catch (Exception unused4) {
                            Toast.makeText(applicationContext3, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    default:
                        int i111 = ActivitySettings.f2186s;
                        activitySettings.finish();
                        break;
                }
            }
        });
        final int i14 = 4;
        findViewById(R.id.reportBugs).setOnClickListener(new View.OnClickListener(this) { // from class: w2.j

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivitySettings f8948n;

            {
                this.f8948n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivitySettings activitySettings = this.f8948n;
                switch (i14) {
                    case 0:
                        int i15 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 1:
                        int i16 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 2:
                        int i17 = ActivitySettings.f2186s;
                        AbstractC0000a.m18S(activitySettings.getApplicationContext());
                        break;
                    case 3:
                        int i18 = ActivitySettings.f2186s;
                        Context applicationContext = activitySettings.getApplicationContext();
                        try {
                            String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Contact us about: " + applicationContext.getResources().getString(R.string.app_name) + " with package: " + applicationContext.getPackageName() + " with version: " + str);
                            intent.addFlags(268435456);
                            applicationContext.startActivity(Intent.createChooser(intent, "Contact").addFlags(268435456));
                        } catch (Exception unused2) {
                            Toast.makeText(applicationContext, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 4:
                        int i19 = ActivitySettings.f2186s;
                        Context applicationContext2 = activitySettings.getApplicationContext();
                        try {
                            String str2 = applicationContext2.getPackageManager().getPackageInfo(applicationContext2.getPackageName(), 0).versionName;
                            Intent intent2 = new Intent("android.intent.action.SENDTO");
                            intent2.setData(Uri.parse("mailto:"));
                            intent2.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent2.putExtra("android.intent.extra.SUBJECT", "App report about: " + applicationContext2.getResources().getString(R.string.app_name) + " with package: " + applicationContext2.getPackageName() + " with version: " + str2);
                            intent2.addFlags(268435456);
                            applicationContext2.startActivity(Intent.createChooser(intent2, "Report").addFlags(268435456));
                        } catch (Exception unused3) {
                            Toast.makeText(applicationContext2, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 5:
                        int i110 = ActivitySettings.f2186s;
                        AbstractC0000a.m17R(activitySettings.getApplicationContext());
                        break;
                    case 6:
                        int i111 = ActivitySettings.f2186s;
                        Context applicationContext3 = activitySettings.getApplicationContext();
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/developer?id=SoksitaLtd"));
                        intent3.setFlags(268468224);
                        intent3.addFlags(67108864);
                        try {
                            applicationContext3.startActivity(intent3);
                        } catch (Exception unused4) {
                            Toast.makeText(applicationContext3, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    default:
                        int i112 = ActivitySettings.f2186s;
                        activitySettings.finish();
                        break;
                }
            }
        });
        final int i15 = 5;
        findViewById(R.id.rate).setOnClickListener(new View.OnClickListener(this) { // from class: w2.j

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivitySettings f8948n;

            {
                this.f8948n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivitySettings activitySettings = this.f8948n;
                switch (i15) {
                    case 0:
                        int i16 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 1:
                        int i17 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 2:
                        int i18 = ActivitySettings.f2186s;
                        AbstractC0000a.m18S(activitySettings.getApplicationContext());
                        break;
                    case 3:
                        int i19 = ActivitySettings.f2186s;
                        Context applicationContext = activitySettings.getApplicationContext();
                        try {
                            String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Contact us about: " + applicationContext.getResources().getString(R.string.app_name) + " with package: " + applicationContext.getPackageName() + " with version: " + str);
                            intent.addFlags(268435456);
                            applicationContext.startActivity(Intent.createChooser(intent, "Contact").addFlags(268435456));
                        } catch (Exception unused2) {
                            Toast.makeText(applicationContext, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 4:
                        int i110 = ActivitySettings.f2186s;
                        Context applicationContext2 = activitySettings.getApplicationContext();
                        try {
                            String str2 = applicationContext2.getPackageManager().getPackageInfo(applicationContext2.getPackageName(), 0).versionName;
                            Intent intent2 = new Intent("android.intent.action.SENDTO");
                            intent2.setData(Uri.parse("mailto:"));
                            intent2.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent2.putExtra("android.intent.extra.SUBJECT", "App report about: " + applicationContext2.getResources().getString(R.string.app_name) + " with package: " + applicationContext2.getPackageName() + " with version: " + str2);
                            intent2.addFlags(268435456);
                            applicationContext2.startActivity(Intent.createChooser(intent2, "Report").addFlags(268435456));
                        } catch (Exception unused3) {
                            Toast.makeText(applicationContext2, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 5:
                        int i111 = ActivitySettings.f2186s;
                        AbstractC0000a.m17R(activitySettings.getApplicationContext());
                        break;
                    case 6:
                        int i112 = ActivitySettings.f2186s;
                        Context applicationContext3 = activitySettings.getApplicationContext();
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/developer?id=SoksitaLtd"));
                        intent3.setFlags(268468224);
                        intent3.addFlags(67108864);
                        try {
                            applicationContext3.startActivity(intent3);
                        } catch (Exception unused4) {
                            Toast.makeText(applicationContext3, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    default:
                        int i113 = ActivitySettings.f2186s;
                        activitySettings.finish();
                        break;
                }
            }
        });
        final int i16 = 6;
        findViewById(R.id.more_apps).setOnClickListener(new View.OnClickListener(this) { // from class: w2.j

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivitySettings f8948n;

            {
                this.f8948n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivitySettings activitySettings = this.f8948n;
                switch (i16) {
                    case 0:
                        int i17 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 1:
                        int i18 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 2:
                        int i19 = ActivitySettings.f2186s;
                        AbstractC0000a.m18S(activitySettings.getApplicationContext());
                        break;
                    case 3:
                        int i110 = ActivitySettings.f2186s;
                        Context applicationContext = activitySettings.getApplicationContext();
                        try {
                            String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Contact us about: " + applicationContext.getResources().getString(R.string.app_name) + " with package: " + applicationContext.getPackageName() + " with version: " + str);
                            intent.addFlags(268435456);
                            applicationContext.startActivity(Intent.createChooser(intent, "Contact").addFlags(268435456));
                        } catch (Exception unused2) {
                            Toast.makeText(applicationContext, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 4:
                        int i111 = ActivitySettings.f2186s;
                        Context applicationContext2 = activitySettings.getApplicationContext();
                        try {
                            String str2 = applicationContext2.getPackageManager().getPackageInfo(applicationContext2.getPackageName(), 0).versionName;
                            Intent intent2 = new Intent("android.intent.action.SENDTO");
                            intent2.setData(Uri.parse("mailto:"));
                            intent2.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent2.putExtra("android.intent.extra.SUBJECT", "App report about: " + applicationContext2.getResources().getString(R.string.app_name) + " with package: " + applicationContext2.getPackageName() + " with version: " + str2);
                            intent2.addFlags(268435456);
                            applicationContext2.startActivity(Intent.createChooser(intent2, "Report").addFlags(268435456));
                        } catch (Exception unused3) {
                            Toast.makeText(applicationContext2, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 5:
                        int i112 = ActivitySettings.f2186s;
                        AbstractC0000a.m17R(activitySettings.getApplicationContext());
                        break;
                    case 6:
                        int i113 = ActivitySettings.f2186s;
                        Context applicationContext3 = activitySettings.getApplicationContext();
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/developer?id=SoksitaLtd"));
                        intent3.setFlags(268468224);
                        intent3.addFlags(67108864);
                        try {
                            applicationContext3.startActivity(intent3);
                        } catch (Exception unused4) {
                            Toast.makeText(applicationContext3, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    default:
                        int i114 = ActivitySettings.f2186s;
                        activitySettings.finish();
                        break;
                }
            }
        });
        final int i17 = 7;
        findViewById(R.id.back).setOnClickListener(new View.OnClickListener(this) { // from class: w2.j

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ActivitySettings f8948n;

            {
                this.f8948n = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivitySettings activitySettings = this.f8948n;
                switch (i17) {
                    case 0:
                        int i18 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 1:
                        int i19 = ActivitySettings.f2186s;
                        AbstractC0000a.m19V(activitySettings.getApplicationContext(), "https://soksitaltd.blogspot.com/2023/09/soksitaltd.html");
                        break;
                    case 2:
                        int i110 = ActivitySettings.f2186s;
                        AbstractC0000a.m18S(activitySettings.getApplicationContext());
                        break;
                    case 3:
                        int i111 = ActivitySettings.f2186s;
                        Context applicationContext = activitySettings.getApplicationContext();
                        try {
                            String str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                            Intent intent = new Intent("android.intent.action.SENDTO");
                            intent.setData(Uri.parse("mailto:"));
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent.putExtra("android.intent.extra.SUBJECT", "Contact us about: " + applicationContext.getResources().getString(R.string.app_name) + " with package: " + applicationContext.getPackageName() + " with version: " + str);
                            intent.addFlags(268435456);
                            applicationContext.startActivity(Intent.createChooser(intent, "Contact").addFlags(268435456));
                        } catch (Exception unused2) {
                            Toast.makeText(applicationContext, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 4:
                        int i112 = ActivitySettings.f2186s;
                        Context applicationContext2 = activitySettings.getApplicationContext();
                        try {
                            String str2 = applicationContext2.getPackageManager().getPackageInfo(applicationContext2.getPackageName(), 0).versionName;
                            Intent intent2 = new Intent("android.intent.action.SENDTO");
                            intent2.setData(Uri.parse("mailto:"));
                            intent2.putExtra("android.intent.extra.EMAIL", new String[]{"SoksitaLtd@gmail.com"});
                            intent2.putExtra("android.intent.extra.SUBJECT", "App report about: " + applicationContext2.getResources().getString(R.string.app_name) + " with package: " + applicationContext2.getPackageName() + " with version: " + str2);
                            intent2.addFlags(268435456);
                            applicationContext2.startActivity(Intent.createChooser(intent2, "Report").addFlags(268435456));
                        } catch (Exception unused3) {
                            Toast.makeText(applicationContext2, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    case 5:
                        int i113 = ActivitySettings.f2186s;
                        AbstractC0000a.m17R(activitySettings.getApplicationContext());
                        break;
                    case 6:
                        int i114 = ActivitySettings.f2186s;
                        Context applicationContext3 = activitySettings.getApplicationContext();
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/developer?id=SoksitaLtd"));
                        intent3.setFlags(268468224);
                        intent3.addFlags(67108864);
                        try {
                            applicationContext3.startActivity(intent3);
                        } catch (Exception unused4) {
                            Toast.makeText(applicationContext3, "There is no app available", 0).show();
                            return;
                        }
                        break;
                    default:
                        int i115 = ActivitySettings.f2186s;
                        activitySettings.finish();
                        break;
                }
            }
        });
    }
}
