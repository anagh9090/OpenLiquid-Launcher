package com.luutinhit.launcher6;

import B1.C0031n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import com.google.android.gms.internal.ads.C0846k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import w3.AbstractC2197t;
import w3.C2196s;

/* renamed from: com.luutinhit.launcher6.u2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1657u2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final int f19168k;

    /* renamed from: l, reason: collision with root package name */
    public final int f19169l;

    /* renamed from: m, reason: collision with root package name */
    public final int f19170m;

    /* renamed from: n, reason: collision with root package name */
    public final int f19171n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f19172o;

    /* renamed from: p, reason: collision with root package name */
    public final String f19173p;

    /* renamed from: q, reason: collision with root package name */
    public final String f19174q;

    /* renamed from: r, reason: collision with root package name */
    public final String[] f19175r;

    /* renamed from: s, reason: collision with root package name */
    public final String f19176s;

    /* renamed from: t, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.q f19177t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ LauncherModel f19178u;

    public RunnableC1657u2(LauncherModel launcherModel, int i6, String[] strArr, com.luutinhit.launcher6.compat.q qVar) {
        this.f19178u = launcherModel;
        this.f19172o = true;
        this.f19169l = i6;
        this.f19175r = strArr;
        this.f19177t = qVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x0074. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0518 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:115:0x0450, B:116:0x0456, B:118:0x045c, B:120:0x0468, B:122:0x0471, B:124:0x047b, B:126:0x047f, B:128:0x0487, B:130:0x0493, B:131:0x049e, B:133:0x04a4, B:135:0x04ae, B:137:0x04bd, B:139:0x04c4, B:141:0x04e5, B:143:0x04ef, B:147:0x0502, B:149:0x0518, B:150:0x051c, B:152:0x0538, B:154:0x0546, B:156:0x054a, B:157:0x055f, B:163:0x057c, B:167:0x0577, B:169:0x0505, B:179:0x058e, B:181:0x0592, B:183:0x0599, B:185:0x05a3, B:187:0x05aa, B:189:0x05b6, B:201:0x05c8), top: B:114:0x0450 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0575 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x057c A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:115:0x0450, B:116:0x0456, B:118:0x045c, B:120:0x0468, B:122:0x0471, B:124:0x047b, B:126:0x047f, B:128:0x0487, B:130:0x0493, B:131:0x049e, B:133:0x04a4, B:135:0x04ae, B:137:0x04bd, B:139:0x04c4, B:141:0x04e5, B:143:0x04ef, B:147:0x0502, B:149:0x0518, B:150:0x051c, B:152:0x0538, B:154:0x0546, B:156:0x054a, B:157:0x055f, B:163:0x057c, B:167:0x0577, B:169:0x0505, B:179:0x058e, B:181:0x0592, B:183:0x0599, B:185:0x05a3, B:187:0x05aa, B:189:0x05b6, B:201:0x05c8), top: B:114:0x0450 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0508 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0592 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:115:0x0450, B:116:0x0456, B:118:0x045c, B:120:0x0468, B:122:0x0471, B:124:0x047b, B:126:0x047f, B:128:0x0487, B:130:0x0493, B:131:0x049e, B:133:0x04a4, B:135:0x04ae, B:137:0x04bd, B:139:0x04c4, B:141:0x04e5, B:143:0x04ef, B:147:0x0502, B:149:0x0518, B:150:0x051c, B:152:0x0538, B:154:0x0546, B:156:0x054a, B:157:0x055f, B:163:0x057c, B:167:0x0577, B:169:0x0505, B:179:0x058e, B:181:0x0592, B:183:0x0599, B:185:0x05a3, B:187:0x05aa, B:189:0x05b6, B:201:0x05c8), top: B:114:0x0450 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0508 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01bf  */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, w3.j0] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        w3.r rVar;
        boolean z5;
        w3.r rVar2;
        AbstractC2197t c2196s;
        int i6;
        w3.h0 h0Var;
        w3.h0 h0Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        w3.Q q5;
        int i7;
        boolean z6;
        ComponentName g;
        boolean z7;
        boolean z8;
        C1558c c1558c;
        String str;
        String str2;
        String str3;
        LauncherModel launcherModel = this.f19178u;
        if (!launcherModel.f17137q) {
            int i8 = this.f19169l;
            if (i8 == 8 && (str3 = this.f19176s) != null) {
                launcherModel.f17144x.f(str3, this.f19177t, this.f19170m, this.f19173p, this.f19168k);
                return;
            }
            if (i8 == 9 && (str2 = this.f19176s) != null) {
                launcherModel.f17144x.b(str2, this.f19177t, this.f19174q);
                return;
            }
            if (i8 == 10 && (str = this.f19176s) != null) {
                launcherModel.f17144x.a(str, this.f19177t, this.f19171n);
                return;
            } else {
                if (i8 == 3) {
                    launcherModel.f17132l.getClass();
                    LauncherModel.a(T1.f17363i, this.f19175r, this.f19177t);
                    return;
                }
                return;
            }
        }
        launcherModel.f17132l.getClass();
        Context context = T1.f17363i;
        String[] strArr = this.f19175r;
        int length = strArr.length;
        w3.r rVar3 = AbstractC2197t.f24903a;
        w3.h0 h0Var3 = new w3.h0(new HashSet(Arrays.asList(strArr)));
        int i9 = this.f19169l;
        switch (i9) {
            case 1:
                for (int i10 = 0; i10 < length; i10++) {
                    this.f19178u.f17144x.W(strArr[i10], this.f19177t);
                    C0031n c0031n = this.f19178u.f17142v;
                    String str4 = strArr[i10];
                    com.luutinhit.launcher6.compat.q qVar = this.f19177t;
                    c0031n.getClass();
                    Iterator it = com.luutinhit.launcher6.compat.j.c(context).b(str4, qVar).iterator();
                    while (it.hasNext()) {
                        c0031n.a(new C1558c(context, (com.luutinhit.launcher6.compat.f) it.next(), qVar, (X0) c0031n.f433p));
                    }
                }
                C0846k c6 = C0846k.c(context, this.f19177t);
                if (c6 != null) {
                    String[] strArr2 = this.f19175r;
                    c6.f12732h = new ArrayList();
                    c6.f12733i = new ArrayList();
                    c6.f12734j = new HashMap();
                    HashSet hashSet = new HashSet();
                    Set<String> stringSet = ((SharedPreferences) c6.f12731f).getStringSet((String) c6.g, null);
                    if (stringSet == null) {
                        z5 = false;
                    } else {
                        hashSet.addAll(stringSet);
                        z5 = true;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    com.luutinhit.launcher6.compat.j c7 = com.luutinhit.launcher6.compat.j.c((Context) c6.f12729c);
                    int length2 = strArr2.length;
                    int i11 = 0;
                    boolean z9 = false;
                    while (i11 < length2) {
                        String str5 = strArr2[i11];
                        if (!hashSet.contains(str5)) {
                            hashSet.add(str5);
                            rVar2 = rVar3;
                            List b2 = c7.b(str5, (com.luutinhit.launcher6.compat.q) c6.f12730d);
                            if (!b2.isEmpty()) {
                                c6.d((com.luutinhit.launcher6.compat.f) b2.get(0), currentTimeMillis);
                            }
                            z9 = true;
                        } else {
                            rVar2 = rVar3;
                        }
                        i11++;
                        rVar3 = rVar2;
                    }
                    rVar = rVar3;
                    if (z9) {
                        ((SharedPreferences) c6.f12731f).edit().putStringSet((String) c6.g, hashSet).apply();
                        c6.a(z5);
                    }
                    c2196s = rVar;
                    h0Var2 = h0Var3;
                    break;
                } else {
                    rVar = rVar3;
                    c2196s = rVar;
                    h0Var2 = h0Var3;
                }
            case 2:
                for (int i12 = 0; i12 < length; i12++) {
                    this.f19178u.f17144x.W(strArr[i12], this.f19177t);
                    this.f19178u.f17142v.q(context, strArr[i12], this.f19177t);
                    l3 l3Var = this.f19178u.f17132l.f17367c;
                    String str6 = strArr[i12];
                    com.luutinhit.launcher6.compat.q qVar2 = this.f19177t;
                    l3Var.getClass();
                    Objects.toString(qVar2);
                    l3Var.e(str6, qVar2, l3Var.e.f(qVar2));
                }
                c2196s = new C2196s(2, 1);
                h0Var = h0Var3;
                h0Var2 = h0Var;
                break;
            case 3:
                LauncherModel.a(context, strArr, this.f19177t);
                C0846k c8 = C0846k.c(context, this.f19177t);
                if (c8 != null) {
                    String[] strArr3 = this.f19175r;
                    HashSet hashSet2 = new HashSet();
                    Set<String> stringSet2 = ((SharedPreferences) c8.f12731f).getStringSet((String) c8.g, null);
                    if (stringSet2 != null) {
                        hashSet2.addAll(stringSet2);
                    }
                    boolean z10 = false;
                    for (String str7 : strArr3) {
                        if (hashSet2.remove(str7)) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        ((SharedPreferences) c8.f12731f).edit().putStringSet((String) c8.g, hashSet2).apply();
                    }
                }
                for (String str8 : strArr) {
                    this.f19178u.f17144x.R(str8, this.f19177t);
                }
                for (i6 = 0; i6 < length; i6++) {
                    C0031n c0031n2 = this.f19178u.f17142v;
                    String str9 = strArr[i6];
                    com.luutinhit.launcher6.compat.q qVar3 = this.f19177t;
                    ArrayList arrayList5 = (ArrayList) c0031n2.f429l;
                    for (int size = arrayList5.size() - 1; size >= 0; size--) {
                        C1558c c1558c2 = (C1558c) arrayList5.get(size);
                        ComponentName component = c1558c2.f17839B.getComponent();
                        if (c1558c2.f18356A.equals(qVar3) && str9.equals(component.getPackageName())) {
                            ((ArrayList) c0031n2.f431n).add(c1558c2);
                            arrayList5.remove(size);
                        }
                    }
                    l3 l3Var2 = this.f19178u.f17132l.f17367c;
                    String str10 = strArr[i6];
                    com.luutinhit.launcher6.compat.q qVar4 = this.f19177t;
                    l3Var2.getClass();
                    Objects.toString(qVar4);
                    l3Var2.e(str10, qVar4, l3Var2.e.f(qVar4));
                }
                c2196s = new C2196s(2, 0);
                h0Var = h0Var3;
                h0Var2 = h0Var;
                break;
            case 4:
                while (i6 < length) {
                }
                c2196s = new C2196s(2, 0);
                h0Var = h0Var3;
                h0Var2 = h0Var;
                break;
            case 5:
            case 6:
                if (i9 == 5) {
                    c2196s = new C2196s(4, 0);
                } else {
                    c2196s = new C2196s(4, 1);
                }
                this.f19178u.f17142v.r(h0Var3, this.f19177t, c2196s);
                h0Var = h0Var3;
                h0Var2 = h0Var;
                break;
            case 7:
                if (com.luutinhit.launcher6.compat.r.e(context).j(this.f19177t)) {
                    c2196s = new C2196s(8, 0);
                } else {
                    c2196s = new C2196s(8, 1);
                }
                ?? obj = new Object();
                this.f19178u.f17142v.r(obj, this.f19177t, c2196s);
                h0Var = obj;
                h0Var2 = h0Var;
                break;
            case 8:
                for (String str11 : strArr) {
                    this.f19178u.f17144x.f(this.f19176s, this.f19177t, this.f19170m, this.f19173p, this.f19168k);
                    this.f19178u.f17142v.q(context, str11, this.f19177t);
                }
                c2196s = new C2196s(2, 1);
                h0Var = h0Var3;
                h0Var2 = h0Var;
                break;
            case 9:
                for (String str12 : strArr) {
                    this.f19178u.f17144x.b(this.f19176s, this.f19177t, this.f19174q);
                    this.f19178u.f17142v.q(context, str12, this.f19177t);
                }
                c2196s = new C2196s(2, 1);
                h0Var = h0Var3;
                h0Var2 = h0Var;
                break;
            case 10:
                this.f19178u.f17144x.a(this.f19176s, this.f19177t, this.f19171n);
                if (this.f19172o) {
                    for (String str13 : strArr) {
                        this.f19178u.f17142v.q(context, str13, this.f19177t);
                    }
                    c2196s = new C2196s(2, 1);
                    h0Var = h0Var3;
                    h0Var2 = h0Var;
                    break;
                }
            default:
                rVar = rVar3;
                c2196s = rVar;
                h0Var2 = h0Var3;
                break;
        }
        ArrayList arrayList6 = new ArrayList();
        if (((ArrayList) this.f19178u.f17142v.f430m).size() > 0) {
            arrayList = new ArrayList((ArrayList) this.f19178u.f17142v.f430m);
            ((ArrayList) this.f19178u.f17142v.f430m).clear();
        } else {
            arrayList = null;
        }
        if (((ArrayList) this.f19178u.f17142v.f432o).size() > 0) {
            arrayList2 = new ArrayList((ArrayList) this.f19178u.f17142v.f432o);
            ((ArrayList) this.f19178u.f17142v.f432o).clear();
        } else {
            arrayList2 = null;
        }
        if (((ArrayList) this.f19178u.f17142v.f431n).size() > 0) {
            arrayList6.addAll((ArrayList) this.f19178u.f17142v.f431n);
            ((ArrayList) this.f19178u.f17142v.f431n).clear();
        }
        HashMap hashMap = new HashMap();
        if (arrayList != null) {
            if (T1.b().e.f18278b) {
                this.f19178u.b(context, arrayList);
            } else {
                LauncherModel launcherModel2 = this.f19178u;
                launcherModel2.getClass();
                Objects.toString(context);
                Objects.toString(arrayList);
                InterfaceC1597l2 m5 = launcherModel2.m();
                if (!arrayList.isEmpty()) {
                    LauncherModel.A(new RunnableC1593k2(launcherModel2, m5, arrayList, 2));
                }
            }
            int size2 = arrayList.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj2 = arrayList.get(i13);
                i13++;
                C1558c c1558c3 = (C1558c) obj2;
                hashMap.put(c1558c3.f17842E, c1558c3);
            }
        }
        if (arrayList2 != null) {
            InterfaceC1597l2 m6 = this.f19178u.m();
            int size3 = arrayList2.size();
            int i14 = 0;
            while (i14 < size3) {
                Object obj3 = arrayList2.get(i14);
                i14++;
                C1558c c1558c4 = (C1558c) obj3;
                hashMap.put(c1558c4.f17842E, c1558c4);
            }
            this.f19178u.f17134n.d(new RunnableC1649s2(this, m6, arrayList2, 0));
        }
        if (this.f19169l != 1 && c2196s == AbstractC2197t.f24903a) {
            arrayList3 = arrayList6;
        } else {
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            synchronized (LauncherModel.f17123E) {
                try {
                    w3.Q q6 = LauncherModel.f17124F;
                    q6.getClass();
                    int i15 = 0;
                    while (i15 < q6.size()) {
                        int i16 = i15 + 1;
                        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) q6.valueAt(i15);
                        if (abstractC1584i1 instanceof W2) {
                            W2 w22 = (W2) abstractC1584i1;
                            q5 = q6;
                            com.luutinhit.launcher6.compat.q qVar5 = this.f19177t;
                            if (qVar5 != null) {
                                i7 = i16;
                                if (qVar5.equals(abstractC1584i1.f18356A)) {
                                    Intent.ShortcutIconResource shortcutIconResource = w22.f17432F;
                                    if (shortcutIconResource != null && h0Var2.B(shortcutIconResource.packageName)) {
                                        Intent.ShortcutIconResource shortcutIconResource2 = w22.f17432F;
                                        Bitmap g5 = f3.g(context, shortcutIconResource2.packageName, shortcutIconResource2.resourceName);
                                        if (g5 != null) {
                                            w22.f17433G = g5;
                                            w22.f17430D = false;
                                            z6 = true;
                                            g = w22.g();
                                            if (g == null && h0Var2.B(g.getPackageName())) {
                                                C1558c c1558c5 = (C1558c) hashMap.get(g);
                                                z7 = z6;
                                                if (w22.h(3)) {
                                                    if (w22.h(2)) {
                                                        PackageManager packageManager = context.getPackageManager();
                                                        c1558c = c1558c5;
                                                        arrayList4 = arrayList6;
                                                        if (packageManager.resolveActivity(new Intent("android.intent.action.MAIN").setComponent(g).addCategory("android.intent.category.LAUNCHER"), 65536) == null) {
                                                            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(g.getPackageName());
                                                            if (launchIntentForPackage != null) {
                                                                c1558c5 = (C1558c) hashMap.get(launchIntentForPackage.getComponent());
                                                            } else {
                                                                c1558c5 = c1558c;
                                                            }
                                                            if (launchIntentForPackage != null && c1558c5 != null) {
                                                                w22.f17438L = launchIntentForPackage;
                                                                if (c1558c5 != null) {
                                                                    w22.f17437K = c1558c5.f17844G;
                                                                }
                                                                w22.f17428B = w22.f17438L;
                                                                w22.f17438L = null;
                                                                w22.f17435I = 0;
                                                                w22.i(this.f19178u.f17144x);
                                                                z7 = true;
                                                            }
                                                            arrayList8.add(w22);
                                                            q6 = q5;
                                                            i15 = i7;
                                                            arrayList6 = arrayList4;
                                                        }
                                                    } else {
                                                        arrayList4 = arrayList6;
                                                        c1558c = c1558c5;
                                                    }
                                                    c1558c5 = c1558c;
                                                    if (c1558c5 != null) {
                                                    }
                                                    w22.f17428B = w22.f17438L;
                                                    w22.f17438L = null;
                                                    w22.f17435I = 0;
                                                    w22.i(this.f19178u.f17144x);
                                                    z7 = true;
                                                } else {
                                                    arrayList4 = arrayList6;
                                                }
                                                if (c1558c5 != null && "android.intent.action.MAIN".equals(w22.f17428B.getAction()) && w22.f18358l == 0) {
                                                    w22.i(this.f19178u.f17144x);
                                                    w22.f18371y = f3.J(c1558c5.f18371y);
                                                    w22.f18372z = c1558c5.f18372z;
                                                    z7 = true;
                                                }
                                                int i17 = w22.f17434H;
                                                int a6 = c2196s.a(i17);
                                                w22.f17434H = a6;
                                                if (a6 != i17) {
                                                    z8 = true;
                                                    if (!z7 || z8) {
                                                        arrayList7.add(w22);
                                                    }
                                                    if (z7) {
                                                        LauncherModel.G(context, w22);
                                                    }
                                                    q6 = q5;
                                                    i15 = i7;
                                                    arrayList6 = arrayList4;
                                                }
                                            } else {
                                                arrayList4 = arrayList6;
                                                z7 = z6;
                                            }
                                            z8 = false;
                                            if (!z7) {
                                            }
                                            arrayList7.add(w22);
                                            if (z7) {
                                            }
                                            q6 = q5;
                                            i15 = i7;
                                            arrayList6 = arrayList4;
                                        }
                                    }
                                    z6 = false;
                                    g = w22.g();
                                    if (g == null) {
                                    }
                                    arrayList4 = arrayList6;
                                    z7 = z6;
                                    z8 = false;
                                    if (!z7) {
                                    }
                                    arrayList7.add(w22);
                                    if (z7) {
                                    }
                                    q6 = q5;
                                    i15 = i7;
                                    arrayList6 = arrayList4;
                                } else {
                                    arrayList4 = arrayList6;
                                    if (!(abstractC1584i1 instanceof C1557b2)) {
                                        C1557b2 c1557b2 = (C1557b2) abstractC1584i1;
                                        if (this.f19169l == 1 && this.f19177t.equals(c1557b2.f18356A) && c1557b2.f(2) && h0Var2.B(c1557b2.f17834C.getPackageName())) {
                                            c1557b2.f17835D = (c1557b2.f17835D & (-11)) | 4;
                                            arrayList9.add(c1557b2);
                                            LauncherModel.G(context, c1557b2);
                                        }
                                    }
                                    q6 = q5;
                                    i15 = i7;
                                    arrayList6 = arrayList4;
                                }
                            } else {
                                arrayList4 = arrayList6;
                            }
                        } else {
                            arrayList4 = arrayList6;
                            q5 = q6;
                        }
                        i7 = i16;
                        if (!(abstractC1584i1 instanceof C1557b2)) {
                        }
                        q6 = q5;
                        i15 = i7;
                        arrayList6 = arrayList4;
                    }
                    arrayList3 = arrayList6;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!arrayList7.isEmpty() || !arrayList8.isEmpty()) {
                this.f19178u.f17134n.d(new F1.c(this, this.f19178u.m(), arrayList7, arrayList8, 15, false));
                if (!arrayList8.isEmpty()) {
                    LauncherModel.g(context, arrayList8);
                }
            }
            if (!arrayList9.isEmpty()) {
                this.f19178u.f17134n.d(new RunnableC1649s2(this, this.f19178u.m(), arrayList9, 1));
            }
        }
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        int i18 = this.f19169l;
        if (i18 == 3) {
            Collections.addAll(hashSet3, strArr);
        } else if (i18 == 2) {
            for (int i19 = 0; i19 < length; i19++) {
                String str14 = strArr[i19];
                com.luutinhit.launcher6.compat.q qVar6 = this.f19177t;
                Objects.toString(context);
                Objects.toString(qVar6);
                if (!com.luutinhit.launcher6.compat.j.c(context).f(str14, qVar6)) {
                    hashSet3.add(strArr[i19]);
                }
            }
            int size4 = arrayList3.size();
            int i20 = 0;
            while (i20 < size4) {
                Object obj4 = arrayList3.get(i20);
                i20++;
                hashSet4.add(((C1558c) obj4).f17842E);
            }
        }
        ArrayList arrayList10 = arrayList3;
        if (!hashSet3.isEmpty() || !hashSet4.isEmpty()) {
            Iterator it2 = hashSet3.iterator();
            while (it2.hasNext()) {
                String str15 = (String) it2.next();
                com.luutinhit.launcher6.compat.q qVar7 = this.f19177t;
                Objects.toString(context);
                Objects.toString(qVar7);
                Objects.toString(qVar7);
                LauncherModel.g(context, LauncherModel.i(LauncherModel.f17124F, new P2(4, str15, qVar7)));
            }
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ComponentName componentName = (ComponentName) it3.next();
                LauncherModel launcherModel3 = this.f19178u;
                com.luutinhit.launcher6.compat.q qVar8 = this.f19177t;
                launcherModel3.getClass();
                Objects.toString(componentName);
                Objects.toString(qVar8);
                LauncherModel.g(context, LauncherModel.i(LauncherModel.f17124F, new P2(5, componentName, qVar8)));
            }
            InstallShortcutReceiver.d(context, hashSet3, this.f19177t);
            this.f19178u.f17134n.d(new F1.c(this, this.f19178u.m(), hashSet3, hashSet4, 16, false));
        }
        if (!arrayList10.isEmpty()) {
            this.f19178u.f17134n.d(new RunnableC1649s2(this, this.f19178u.m(), arrayList10, 2));
        }
        int i21 = this.f19169l;
        if (i21 != 1 && i21 != 3 && i21 != 2) {
            return;
        }
        InterfaceC1597l2 m7 = this.f19178u.m();
        if (!f3.f18255h) {
            this.f19178u.f17134n.d(new RunnableC1653t2(this, m7, 0));
        }
        this.f19178u.f17134n.d(new RunnableC1653t2(this, m7, 1));
    }

    public RunnableC1657u2(LauncherModel launcherModel, String[] strArr, String str, com.luutinhit.launcher6.compat.q qVar, int i6, String str2, int i7) {
        this.f19178u = launcherModel;
        this.f19172o = true;
        this.f19169l = 8;
        this.f19175r = strArr;
        this.f19176s = str;
        this.f19177t = qVar;
        this.f19170m = i6;
        this.f19173p = str2;
        this.f19168k = i7;
    }

    public RunnableC1657u2(LauncherModel launcherModel, String[] strArr, String str, com.luutinhit.launcher6.compat.q qVar, String str2) {
        this.f19178u = launcherModel;
        this.f19172o = true;
        this.f19169l = 9;
        this.f19175r = strArr;
        this.f19176s = str;
        this.f19177t = qVar;
        this.f19174q = str2;
    }

    public RunnableC1657u2(LauncherModel launcherModel, String[] strArr, String str, com.luutinhit.launcher6.compat.q qVar, int i6, boolean z5) {
        this.f19178u = launcherModel;
        this.f19169l = 10;
        this.f19176s = str;
        this.f19177t = qVar;
        this.f19171n = i6;
        this.f19172o = z5;
        this.f19175r = strArr == null ? new String[0] : strArr;
    }
}
