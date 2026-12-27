package com.luutinhit.launcherios.themestudio;

import I3.r;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1576g1;
import com.luutinhit.launcher6.RunnableC1674z;
import com.luutinhit.launcherios.MainActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import w3.B;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements B, r, androidx.activity.result.b, R3.d {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20482k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ThemeStudioActivity f20483l;

    public /* synthetic */ i(ThemeStudioActivity themeStudioActivity, int i6) {
        this.f20482k = i6;
        this.f20483l = themeStudioActivity;
    }

    @Override // w3.B
    public void a(float f6) {
        P3.n nVar;
        ThemeStudioActivity themeStudioActivity = this.f20483l;
        if (!themeStudioActivity.f20420N && themeStudioActivity.f20403B0 && (nVar = themeStudioActivity.f20416K) != null && nVar.f2587z && nVar.f2582u == 0) {
            int round = Math.round(f6);
            themeStudioActivity.f20404C0 = true;
            try {
                P3.n nVar2 = themeStudioActivity.f20416K;
                nVar2.getClass();
                int b2 = P3.n.b(round, 0, 360);
                if (nVar2.f2586y != b2) {
                    nVar2.f2586y = b2;
                    nVar2.f(4);
                }
                Q3.e eVar = themeStudioActivity.f20453v0;
                if (eVar != null) {
                    eVar.f2750r.b(round);
                }
            } finally {
                themeStudioActivity.f20404C0 = false;
            }
        }
    }

    @Override // I3.r
    public void b(int i6) {
        int i7 = ThemeStudioActivity.f20401L0;
        ThemeStudioActivity themeStudioActivity = this.f20483l;
        if (i6 == 0) {
            try {
                Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("application/zip");
                intent.putExtra("android.intent.extra.TITLE", "LauncherTheme_" + new SimpleDateFormat("yyyyMMdd_HHmm", Locale.US).format(new Date()) + ".zip");
                themeStudioActivity.f20407F0.Y(intent);
                return;
            } catch (Throwable unused) {
                Toast.makeText(themeStudioActivity.getApplicationContext(), R.string.theme_studio_backup_failed, 0).show();
                return;
            }
        }
        if (i6 == 1) {
            try {
                Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent2.addCategory("android.intent.category.OPENABLE");
                intent2.setType("*/*");
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/zip", "application/octet-stream"});
                intent2.addFlags(1);
                themeStudioActivity.f20409G0.Y(intent2);
                return;
            } catch (Throwable unused2) {
                Toast.makeText(themeStudioActivity.getApplicationContext(), R.string.theme_studio_restore_failed, 0).show();
                return;
            }
        }
        if (i6 == 2) {
            P3.n nVar = themeStudioActivity.f20416K;
            nVar.f2565b = "";
            nVar.f2566c = "sunset_liquid";
            nVar.f2567d = null;
            nVar.e = false;
            nVar.f2568f = 3;
            nVar.g = false;
            nVar.f2569h = -10508056;
            nVar.f2570i = 148;
            nVar.f2571j = 88;
            nVar.f2572k = 70;
            nVar.f2573l = 45;
            nVar.f2574m = -1;
            nVar.f2575n = 0;
            nVar.f2576o = 0;
            nVar.f2577p = 100;
            nVar.f2578q = true;
            nVar.f2579r = 100;
            nVar.f2580s = true;
            nVar.f2581t = -1;
            nVar.f2582u = 0;
            nVar.f2583v = 0;
            nVar.f2584w = 50;
            nVar.f2585x = 62;
            nVar.f2586y = 45;
            nVar.f2587z = false;
            nVar.f2560A = C1576g1.c(themeStudioActivity);
            nVar.f2561B = 0;
            nVar.f2562C = true;
            nVar.f2563D = true;
            nVar.f(15);
            themeStudioActivity.O();
            themeStudioActivity.f20455x0.u(themeStudioActivity.f20416K.f2565b);
            themeStudioActivity.J(true, true);
            Toast.makeText(themeStudioActivity.getApplicationContext(), R.string.theme_studio_reset_toast, 0).show();
            return;
        }
        if (i6 == 3) {
            Intent intent3 = new Intent(themeStudioActivity, (Class<?>) MainActivity.class);
            intent3.addFlags(335544320);
            themeStudioActivity.startActivity(intent3);
        }
    }

    @Override // androidx.activity.result.b
    public void m(Object obj) {
        Intent intent;
        Intent intent2;
        Uri data;
        Intent intent3;
        Uri data2;
        ThemeStudioActivity themeStudioActivity = this.f20483l;
        androidx.activity.result.a aVar = (androidx.activity.result.a) obj;
        switch (this.f20482k) {
            case 3:
                int i6 = ThemeStudioActivity.f20401L0;
                themeStudioActivity.getClass();
                if (aVar.f4815k == -1) {
                    P3.n nVar = themeStudioActivity.f20416K;
                    nVar.f2567d = null;
                    nVar.e = false;
                    themeStudioActivity.f20431Y = "";
                    Q3.n nVar2 = themeStudioActivity.f20451t0;
                    if (nVar2 != null) {
                        nVar2.b(nVar);
                    }
                    themeStudioActivity.J(false, true);
                    return;
                }
                return;
            case 4:
                int i7 = ThemeStudioActivity.f20401L0;
                if (aVar.f4815k == -1 && (intent = aVar.f4816l) != null) {
                    P3.l c6 = P3.g.c(intent.getStringExtra("extra_selected_theme_id"));
                    if (c6 == null) {
                        c6 = (P3.l) P3.g.f2520a.get(0);
                    }
                    if (c6 != null) {
                        themeStudioActivity.f20416K.a(c6);
                        themeStudioActivity.O();
                        O3.b bVar = themeStudioActivity.f20455x0;
                        if (bVar != null) {
                            bVar.u(c6.f2536a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                int i8 = ThemeStudioActivity.f20401L0;
                ThemeStudioActivity themeStudioActivity2 = this.f20483l;
                if (aVar.f4815k == -1 && (intent2 = aVar.f4816l) != null && (data = intent2.getData()) != null) {
                    themeStudioActivity2.f20408G.execute(new RunnableC1674z(themeStudioActivity2, themeStudioActivity2.getApplicationContext(), themeStudioActivity2.f20416K.c(), data, 4));
                    return;
                }
                return;
            default:
                int i9 = ThemeStudioActivity.f20401L0;
                if (aVar.f4815k == -1 && (intent3 = aVar.f4816l) != null && (data2 = intent3.getData()) != null) {
                    themeStudioActivity.f20408G.execute(new D3.n(themeStudioActivity, themeStudioActivity.getApplicationContext(), data2, 6));
                    return;
                }
                return;
        }
    }
}
