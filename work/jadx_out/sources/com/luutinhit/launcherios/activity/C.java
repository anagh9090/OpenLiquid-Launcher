package com.luutinhit.launcherios.activity;

import android.graphics.Bitmap;
import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class C implements com.luutinhit.launcher6.appslibrary.x {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19709k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ProtectAppsActivity f19710l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f19711m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f19712n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f19713o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Bitmap f19714p;

    public /* synthetic */ C(ProtectAppsActivity protectAppsActivity, int i6, String str, String str2, Bitmap bitmap, int i7) {
        this.f19709k = i7;
        this.f19710l = protectAppsActivity;
        this.f19711m = i6;
        this.f19712n = str;
        this.f19713o = str2;
        this.f19714p = bitmap;
    }

    @Override // com.luutinhit.launcher6.appslibrary.x
    public final void a() {
        int i6 = 0;
        String str = this.f19713o;
        String str2 = this.f19712n;
        int i7 = this.f19711m;
        Bitmap bitmap = this.f19714p;
        ProtectAppsActivity protectAppsActivity = this.f19710l;
        switch (this.f19709k) {
            case 0:
                int i8 = ProtectAppsActivity.f19895e0;
                protectAppsActivity.getClass();
                E3.h hVar = new E3.h(i7, str2, str, bitmap);
                protectAppsActivity.f19901P = Math.max(0, protectAppsActivity.f19901P - 1);
                E3.n nVar = protectAppsActivity.f19911Z;
                if (nVar != null && str != null) {
                    while (true) {
                        ArrayList arrayList = nVar.f1151p;
                        if (i6 < arrayList.size()) {
                            E3.h hVar2 = (E3.h) arrayList.get(i6);
                            if (hVar2 != null && str.equals(hVar2.f1125c)) {
                                arrayList.remove(i6);
                                nVar.h(i6);
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                E3.k kVar = protectAppsActivity.f19910Y;
                if (kVar != null) {
                    kVar.s(kVar.u(i7), hVar);
                }
                protectAppsActivity.F();
                Handler handler = protectAppsActivity.f19896K;
                B b2 = protectAppsActivity.f19914c0;
                handler.removeCallbacks(b2);
                handler.postDelayed(b2, 500L);
                return;
            default:
                int i9 = ProtectAppsActivity.f19895e0;
                protectAppsActivity.getClass();
                E3.h hVar3 = new E3.h(i7, str2, str, bitmap);
                E3.k kVar2 = protectAppsActivity.f19910Y;
                if (kVar2 != null && str != null) {
                    while (true) {
                        ArrayList arrayList2 = kVar2.f1133n;
                        if (i6 < arrayList2.size()) {
                            E3.h hVar4 = (E3.h) arrayList2.get(i6);
                            if (hVar4 != null && str.equals(hVar4.f1125c)) {
                                arrayList2.remove(i6);
                                kVar2.h(i6);
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                int i10 = protectAppsActivity.f19901P;
                protectAppsActivity.f19901P = i10 + 1;
                E3.n nVar2 = protectAppsActivity.f19911Z;
                if (nVar2 != null) {
                    nVar2.s(i10, hVar3);
                }
                protectAppsActivity.F();
                Handler handler2 = protectAppsActivity.f19896K;
                B b6 = protectAppsActivity.f19914c0;
                handler2.removeCallbacks(b6);
                handler2.postDelayed(b6, 500L);
                return;
        }
    }
}
