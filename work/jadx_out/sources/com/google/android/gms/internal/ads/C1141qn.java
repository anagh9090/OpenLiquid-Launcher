package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;
import p0.InterfaceC2002b;

/* renamed from: com.google.android.gms.internal.ads.qn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1141qn implements InterfaceC0786ij {

    /* renamed from: k, reason: collision with root package name */
    public boolean f13885k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f13886l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f13887m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f13888n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f13889o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f13890p;

    /* renamed from: q, reason: collision with root package name */
    public Object f13891q;

    /* renamed from: r, reason: collision with root package name */
    public Object f13892r;

    public C1141qn(E1.a aVar, C0264Cd c0264Cd, C1539zq c1539zq, C0354Qe c0354Qe, Iq iq, boolean z5, C1076p9 c1076p9, Vm vm) {
        this.f13886l = aVar;
        this.f13887m = c0264Cd;
        this.f13888n = c1539zq;
        this.f13889o = c0354Qe;
        this.f13890p = iq;
        this.f13885k = z5;
        this.f13891q = c1076p9;
        this.f13892r = vm;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    @Override // com.google.android.gms.internal.ads.InterfaceC0786ij
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(boolean z5, Context context, Lh lh) {
        boolean z6;
        boolean z7;
        float f6;
        int i6;
        Vm vm;
        C1352vf c1352vf = (C1352vf) At.c0((C0264Cd) this.f13887m);
        ((C0354Qe) this.f13889o).o0(true);
        C1076p9 c1076p9 = (C1076p9) this.f13891q;
        boolean z8 = this.f13885k;
        if (z8) {
            z6 = c1076p9.c(true);
        } else {
            z6 = true;
        }
        if (z8) {
            synchronized (c1076p9) {
                z7 = c1076p9.f13517b;
            }
        } else {
            z7 = false;
        }
        if (z8) {
            f6 = c1076p9.a();
        } else {
            f6 = 0.0f;
        }
        C1539zq c1539zq = (C1539zq) this.f13888n;
        A1.i iVar = new A1.i(z6, true, z7, f6, z5, c1539zq.f15931O, false);
        if (lh != null) {
            lh.c();
        }
        P2.e eVar = A1.r.f67A.f69b;
        C0699gj c0699gj = (C0699gj) c1352vf.f14987K.e();
        int i7 = c1539zq.f15933Q;
        Iq iq = (Iq) this.f13890p;
        if (i7 == -1) {
            B1.b1 b1Var = iq.f8781j;
            if (b1Var != null) {
                int i8 = b1Var.f392k;
                if (i8 == 1) {
                    i6 = 7;
                } else if (i8 == 2) {
                    i6 = 6;
                }
                String str = c1539zq.f15918B;
                Cq cq = c1539zq.f15976s;
                String str2 = cq.f7560b;
                if (!c1539zq.f15957i0) {
                    vm = (Vm) this.f13892r;
                } else {
                    vm = null;
                }
                Vm vm2 = vm;
                P2.e.l(context, new AdOverlayInfoParcel(c0699gj, (C0354Qe) this.f13889o, i6, (E1.a) this.f13886l, str, iVar, str2, cq.f7559a, iq.f8778f, lh, vm2), true);
            }
            E1.k.d("Error setting app open orientation; no targeting orientation available.");
            i7 = c1539zq.f15933Q;
        }
        i6 = i7;
        String str3 = c1539zq.f15918B;
        Cq cq2 = c1539zq.f15976s;
        String str22 = cq2.f7560b;
        if (!c1539zq.f15957i0) {
        }
        Vm vm22 = vm;
        P2.e.l(context, new AdOverlayInfoParcel(c0699gj, (C0354Qe) this.f13889o, i6, (E1.a) this.f13886l, str3, iVar, str22, cq2.f7559a, iq.f8778f, lh, vm22), true);
    }

    public FileInputStream b(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null) {
                message.contains("compressed");
                return null;
            }
            return null;
        }
    }

    public void c(int i6, Serializable serializable) {
        ((Executor) this.f13886l).execute(new com.luutinhit.launcher6.leftpage.widgets.B(this, i6, serializable, 5));
    }

    public C1141qn(AssetManager assetManager, Executor executor, InterfaceC2002b interfaceC2002b, String str, File file) {
        this.f13885k = false;
        this.f13886l = executor;
        this.f13887m = interfaceC2002b;
        this.f13890p = str;
        this.f13889o = file;
        int i6 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i6 >= 24) {
            if (i6 >= 31) {
                bArr = p0.c.f23401d;
            } else {
                switch (i6) {
                    case 24:
                    case 25:
                        bArr = p0.c.f23403h;
                        break;
                    case 26:
                        bArr = p0.c.g;
                        break;
                    case 27:
                        bArr = p0.c.f23402f;
                        break;
                    case 28:
                    case 29:
                    case 30:
                        bArr = p0.c.e;
                        break;
                }
            }
        }
        this.f13888n = bArr;
    }
}
