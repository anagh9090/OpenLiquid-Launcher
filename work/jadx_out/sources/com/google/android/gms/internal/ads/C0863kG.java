package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.ads.kG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0863kG {

    /* renamed from: j, reason: collision with root package name */
    public static final C0754hu f12781j = new C0754hu(new B2(6));

    /* renamed from: a, reason: collision with root package name */
    public C0555dD f12782a;

    /* renamed from: b, reason: collision with root package name */
    public C1258tG f12783b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12784c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f12785d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public C0601eG f12786f;
    public final V0.b g;

    /* renamed from: h, reason: collision with root package name */
    public C0946mB f12787h;

    /* renamed from: i, reason: collision with root package name */
    public final C0512cE f12788i;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.cE, java.lang.Object] */
    public C0863kG(Context context) {
        Spatializer spatializer;
        V0.b bVar;
        ?? obj = new Object();
        int i6 = C0601eG.f12005t;
        C0601eG c0601eG = new C0601eG(new C0558dG(context));
        this.f12784c = new Object();
        this.f12785d = context.getApplicationContext();
        this.f12788i = obj;
        this.f12786f = c0601eG;
        this.f12787h = C0946mB.f13096b;
        boolean f6 = AbstractC1230sp.f(context);
        this.e = f6;
        if (!f6 && AbstractC1230sp.f14158a >= 32) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                spatializer = audioManager.getSpatializer();
                bVar = new V0.b(spatializer);
            } else {
                bVar = null;
            }
            this.g = bVar;
        }
        boolean z5 = this.f12786f.f12010o;
    }

    public static int b(A0 a02, String str, boolean z5) {
        if (!TextUtils.isEmpty(str) && str.equals(a02.f7123d)) {
            return 4;
        }
        String c6 = c(str);
        String c7 = c(a02.f7123d);
        if (c7 != null && c6 != null) {
            if (!c7.startsWith(c6) && !c6.startsWith(c7)) {
                int i6 = AbstractC1230sp.f14158a;
                if (!c7.split("-", 2)[0].equals(c6.split("-", 2)[0])) {
                    return 0;
                }
                return 2;
            }
            return 3;
        }
        if (!z5 || c7 != null) {
            return 0;
        }
        return 1;
    }

    public static String c(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "und")) {
            return str;
        }
        return null;
    }

    public static final Pair g(int i6, C0031n c0031n, int[][][] iArr, InterfaceC0733hG interfaceC0733hG, Comparator comparator) {
        RandomAccess randomAccess;
        C0031n c0031n2 = c0031n;
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (i7 < 2) {
            if (i6 == ((int[]) c0031n2.f429l)[i7]) {
                VF vf = ((VF[]) c0031n2.f430m)[i7];
                for (int i8 = 0; i8 < vf.f10612a; i8++) {
                    C1219se a6 = vf.a(i8);
                    Iu i9 = interfaceC0733hG.i(i7, a6, iArr[i7][i8]);
                    int i10 = a6.f14104a;
                    boolean[] zArr = new boolean[i10];
                    int i11 = 0;
                    while (i11 < i10) {
                        int i12 = i11 + 1;
                        AbstractC0777iG abstractC0777iG = (AbstractC0777iG) i9.get(i11);
                        int a7 = abstractC0777iG.a();
                        if (!zArr[i11] && a7 != 0) {
                            if (a7 == 1) {
                                randomAccess = AbstractC1191ru.o(abstractC0777iG);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(abstractC0777iG);
                                for (int i13 = i12; i13 < i10; i13++) {
                                    AbstractC0777iG abstractC0777iG2 = (AbstractC0777iG) i9.get(i13);
                                    if (abstractC0777iG2.a() == 2 && abstractC0777iG.b(abstractC0777iG2)) {
                                        arrayList2.add(abstractC0777iG2);
                                        zArr[i13] = true;
                                    }
                                }
                                randomAccess = arrayList2;
                            }
                            arrayList.add(randomAccess);
                        }
                        i11 = i12;
                    }
                }
            }
            i7++;
            c0031n2 = c0031n;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i14 = 0; i14 < list.size(); i14++) {
            iArr2[i14] = ((AbstractC0777iG) list.get(i14)).f12504m;
        }
        AbstractC0777iG abstractC0777iG3 = (AbstractC0777iG) list.get(0);
        return Pair.create(new C0907lG(abstractC0777iG3.f12503l, iArr2), Integer.valueOf(abstractC0777iG3.f12502k));
    }

    public final void a() {
        synchronized (this.f12784c) {
            this.f12786f.getClass();
        }
    }

    public final void d() {
        V0.b bVar;
        C0645fG c0645fG;
        synchronized (this.f12784c) {
            try {
                if (AbstractC1230sp.f14158a >= 32 && (bVar = this.g) != null && (c0645fG = (C0645fG) bVar.f3639n) != null && ((Handler) bVar.f3638m) != null) {
                    ((Spatializer) bVar.f3637l).removeOnSpatializerStateChangedListener(c0645fG);
                    ((Handler) bVar.f3638m).removeCallbacksAndMessages(null);
                    bVar.f3638m = null;
                    bVar.f3639n = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12782a = null;
        this.f12783b = null;
    }

    public final void e(C0558dG c0558dG) {
        boolean equals;
        C0601eG c0601eG = new C0601eG(c0558dG);
        synchronized (this.f12784c) {
            equals = this.f12786f.equals(c0601eG);
            this.f12786f = c0601eG;
        }
        if (!equals) {
            if (c0601eG.f12010o && this.f12785d == null) {
                AbstractC0821jb.x("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            C0555dD c0555dD = this.f12782a;
            if (c0555dD != null) {
                c0555dD.f11813r.c(10);
            }
        }
    }

    public final void f() {
        boolean z5;
        C0555dD c0555dD;
        V0.b bVar;
        synchronized (this.f12784c) {
            try {
                z5 = false;
                if (this.f12786f.f12010o && !this.e && AbstractC1230sp.f14158a >= 32 && (bVar = this.g) != null && bVar.f3636k) {
                    z5 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z5 && (c0555dD = this.f12782a) != null) {
            c0555dD.f11813r.c(10);
        }
    }
}
