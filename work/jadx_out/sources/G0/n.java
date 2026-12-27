package G0;

import V1.o;
import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.gms.internal.ads.C0347Pd;
import com.google.android.gms.internal.ads.C1115q4;
import com.google.android.gms.internal.ads.IC;
import com.google.android.gms.internal.ads.JC;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.TextureViewSurfaceTextureListenerC0323Ld;
import com.google.android.gms.internal.ads.TextureViewSurfaceTextureListenerC0563de;
import com.google.android.gms.internal.ads.WC;
import com.google.android.gms.internal.ads.X4;
import com.google.android.gms.internal.ads.ZC;
import com.luutinhit.launcher6.C1563d0;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.InterfaceC1595l0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.weather.WeatherActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1275k;

    /* renamed from: l, reason: collision with root package name */
    public int f1276l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f1277m;

    public /* synthetic */ n(int i6, int i7, Object obj) {
        this.f1275k = i7;
        this.f1277m = obj;
        this.f1276l = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1115q4 c1115q4;
        boolean z5;
        switch (this.f1275k) {
            case 0:
                ((l) this.f1277m).s0(this.f1276l);
                return;
            case 1:
                G.b bVar = (G.b) ((R0.f) this.f1277m).f2873l;
                if (bVar != null) {
                    bVar.i(this.f1276l);
                    return;
                }
                return;
            case 2:
                ((SystemForegroundService) this.f1277m).f6665o.cancel(this.f1276l);
                return;
            case 3:
                ((o) this.f1277m).f(this.f1276l);
                return;
            case 4:
                ArrayList arrayList = (ArrayList) this.f1277m;
                int size = arrayList.size();
                int i6 = 0;
                if (this.f1276l != 1) {
                    while (i6 < size) {
                        ((androidx.emoji2.text.f) arrayList.get(i6)).a();
                        i6++;
                    }
                    return;
                } else {
                    while (i6 < size) {
                        ((androidx.emoji2.text.f) arrayList.get(i6)).b();
                        i6++;
                    }
                    return;
                }
            case 5:
                int i7 = this.f1276l;
                X4 x42 = (X4) this.f1277m;
                if (i7 > 0) {
                    try {
                        Thread.sleep(i7 * 1000);
                    } catch (InterruptedException unused) {
                    }
                }
                try {
                    PackageInfo packageInfo = x42.f10899a.getPackageManager().getPackageInfo(x42.f10899a.getPackageName(), 0);
                    Context context = x42.f10899a;
                    c1115q4 = K.i(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
                } catch (Throwable unused2) {
                    c1115q4 = null;
                }
                ((X4) this.f1277m).f10906j = c1115q4;
                if (this.f1276l < 4) {
                    if (c1115q4 == null || !c1115q4.h0() || c1115q4.v0().equals("0000000000000000000000000000000000000000000000000000000000000000") || !c1115q4.i0() || !c1115q4.t0().z() || c1115q4.t0().x() == -2) {
                        X4 x43 = (X4) this.f1277m;
                        int i8 = this.f1276l + 1;
                        if (x43.f10910n) {
                            Future<?> submit = x43.f10900b.submit(new n(i8, 5, x43));
                            if (i8 == 0) {
                                x43.f10907k = submit;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                C0347Pd c0347Pd = ((TextureViewSurfaceTextureListenerC0323Ld) this.f1277m).f9184z;
                if (c0347Pd != null) {
                    c0347Pd.onWindowVisibilityChanged(this.f1276l);
                    return;
                }
                return;
            case 7:
                C0347Pd c0347Pd2 = ((TextureViewSurfaceTextureListenerC0563de) this.f1277m).f11852p;
                if (c0347Pd2 != null) {
                    c0347Pd2.onWindowVisibilityChanged(this.f1276l);
                    return;
                }
                return;
            case 8:
                int i9 = 2;
                int i10 = 1;
                JC jc = ((IC) this.f1277m).f8714b;
                int i11 = this.f1276l;
                if (i11 != -3 && i11 != -2) {
                    if (i11 != -1) {
                        if (i11 != 1) {
                            AbstractC1854a.t("Unknown focus change type: ", i11);
                            return;
                        }
                        jc.b(1);
                        WC wc = jc.f8852c;
                        if (wc != null) {
                            ZC zc = wc.f10780k;
                            zc.t1(1, 1, zc.z1());
                            return;
                        }
                        return;
                    }
                    WC wc2 = jc.f8852c;
                    if (wc2 != null) {
                        ZC zc2 = wc2.f10780k;
                        boolean z12 = zc2.z1();
                        if (!z12) {
                            i9 = 1;
                        }
                        zc2.t1(-1, i9, z12);
                    }
                    jc.a();
                    return;
                }
                if (i11 != -2) {
                    jc.b(3);
                    return;
                }
                WC wc3 = jc.f8852c;
                if (wc3 != null) {
                    ZC zc3 = wc3.f10780k;
                    boolean z13 = zc3.z1();
                    if (z13) {
                        i10 = 2;
                    }
                    zc3.t1(0, i10, z13);
                }
                jc.b(2);
                return;
            case 9:
                ((com.google.android.material.datepicker.l) this.f1277m).f16197j0.s0(this.f1276l);
                return;
            case 10:
                C1563d0 c1563d0 = (C1563d0) this.f1277m;
                InterfaceC1595l0 interfaceC1595l0 = c1563d0.f17983q;
                if (interfaceC1595l0 != null) {
                    if (this.f1276l == 0) {
                        ((Workspace) interfaceC1595l0).i0();
                    } else {
                        ((Workspace) interfaceC1595l0).j0();
                    }
                    c1563d0.f17984r = 0;
                    c1563d0.f17990x = 0;
                    Workspace workspace = (Workspace) c1563d0.f17983q;
                    if (workspace.f17500r1) {
                        workspace.invalidate();
                        CellLayout currentDropLayout = workspace.getCurrentDropLayout();
                        workspace.setCurrentDropLayout(currentDropLayout);
                        workspace.setCurrentDragOverlappingLayout(currentDropLayout);
                        workspace.f17500r1 = false;
                    }
                    c1563d0.f17969a.getDragLayer().onExitScrollArea();
                    if (c1563d0.f17973f) {
                        int[] iArr = c1563d0.f17988v;
                        c1563d0.b(iArr[0], iArr[1]);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                if (this.f1276l != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ((Launcher) this.f1277m).exitSpringLoadedDragModeDelayed(z5, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, null);
                return;
            default:
                WeatherActivity weatherActivity = (WeatherActivity) this.f1277m;
                Y3.b bVar2 = weatherActivity.f20797S;
                int i12 = weatherActivity.f20803Y;
                int i13 = weatherActivity.f20804Z;
                bVar2.getClass();
                int i14 = this.f1276l;
                if (i14 < 1) {
                    i14 = 1;
                }
                bVar2.f4118o = i14;
                bVar2.f4116m = i12;
                bVar2.f4117n = i13;
                bVar2.a();
                weatherActivity.f20797S.setWaterRadius(1.5f);
                return;
        }
    }

    public n(C1563d0 c1563d0) {
        this.f1275k = 10;
        this.f1277m = c1563d0;
    }

    public n(int i6, l lVar) {
        this.f1275k = 0;
        this.f1276l = i6;
        this.f1277m = lVar;
    }

    public n(List list, int i6, Throwable th) {
        this.f1275k = 4;
        com.bumptech.glide.d.j(list, "initCallbacks cannot be null");
        this.f1277m = new ArrayList(list);
        this.f1276l = i6;
    }
}
