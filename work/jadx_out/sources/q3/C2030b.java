package q3;

import B1.r;
import E1.h;
import E1.i;
import E1.j;
import K1.k;
import T4.A;
import T4.z;
import V1.g;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Base64;
import android.util.JsonReader;
import android.util.JsonWriter;
import com.bumptech.glide.e;
import com.google.android.gms.internal.ads.AC;
import com.google.android.gms.internal.ads.AbstractC0637f8;
import com.google.android.gms.internal.ads.AbstractC0821jb;
import com.google.android.gms.internal.ads.AbstractC1230sp;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1386wC;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.Bq;
import com.google.android.gms.internal.ads.C0385Vf;
import com.google.android.gms.internal.ads.C0390We;
import com.google.android.gms.internal.ads.C0400Yc;
import com.google.android.gms.internal.ads.C0413a2;
import com.google.android.gms.internal.ads.C0484bm;
import com.google.android.gms.internal.ads.C0521cg;
import com.google.android.gms.internal.ads.C0660fo;
import com.google.android.gms.internal.ads.C0739hf;
import com.google.android.gms.internal.ads.C0825jf;
import com.google.android.gms.internal.ads.C0849k2;
import com.google.android.gms.internal.ads.C0857kA;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.C0910lc;
import com.google.android.gms.internal.ads.C0916li;
import com.google.android.gms.internal.ads.C0974mw;
import com.google.android.gms.internal.ads.C1040oa;
import com.google.android.gms.internal.ads.C1045of;
import com.google.android.gms.internal.ads.C1090pg;
import com.google.android.gms.internal.ads.C1103pt;
import com.google.android.gms.internal.ads.C1308uf;
import com.google.android.gms.internal.ads.C1430xC;
import com.google.android.gms.internal.ads.C1459xy;
import com.google.android.gms.internal.ads.C1503yy;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.C1547zy;
import com.google.android.gms.internal.ads.Ct;
import com.google.android.gms.internal.ads.Cw;
import com.google.android.gms.internal.ads.DC;
import com.google.android.gms.internal.ads.Dh;
import com.google.android.gms.internal.ads.Dk;
import com.google.android.gms.internal.ads.Dq;
import com.google.android.gms.internal.ads.EnumC1057or;
import com.google.android.gms.internal.ads.GA;
import com.google.android.gms.internal.ads.Hw;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.google.android.gms.internal.ads.InterfaceC1474yC;
import com.google.android.gms.internal.ads.Mm;
import com.google.android.gms.internal.ads.Nr;
import com.google.android.gms.internal.ads.Qm;
import com.google.android.gms.internal.ads.Qv;
import com.google.android.gms.internal.ads.Rp;
import com.google.android.gms.internal.ads.RunnableC1540zr;
import com.google.android.gms.internal.ads.T1;
import com.google.android.gms.internal.ads.Ux;
import com.google.android.gms.internal.ads.Xl;
import com.google.android.gms.internal.ads.Y1;
import com.luutinhit.launcher6.leftpage.database.LeftPageWidgetDatabase_Impl;
import j2.d;
import j2.f;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.Reader;
import java.io.StringReader;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import m2.l;
import org.json.JSONException;
import org.json.JSONObject;
import r3.C2093a;
import s0.n;
import x0.C2230j;

/* renamed from: q3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2030b implements i, Y1, Qv {

    /* renamed from: k, reason: collision with root package name */
    public Object f23487k;

    /* renamed from: l, reason: collision with root package name */
    public Object f23488l;

    /* renamed from: m, reason: collision with root package name */
    public Object f23489m;

    /* renamed from: n, reason: collision with root package name */
    public Object f23490n;

    public C2030b(C1308uf c1308uf, h hVar) {
        int i6 = 2;
        int i7 = 24;
        this.f23488l = c1308uf;
        this.f23487k = hVar;
        this.f23489m = C1430xC.b(new C0484bm(c1308uf.f14852p, i6));
        Rp rp = new Rp(hVar, 1);
        Rp rp2 = new Rp(hVar, i6);
        Rp rp3 = new Rp(hVar, 4);
        C0739hf c0739hf = c1308uf.g;
        C1430xC c1430xC = c1308uf.f14831d;
        new C1090pg(c0739hf, c1430xC, rp, rp2, rp3);
        Rp rp4 = new Rp(hVar, 0);
        C1430xC c1430xC2 = c1308uf.f14811M;
        new k(rp, c0739hf, c1430xC2, c1430xC, rp4);
        new C0825jf(c0739hf, i7);
        new C0385Vf(23, rp4);
        new C1045of(c1430xC, c0739hf, 8);
        new C1090pg(c1430xC2, (InterfaceC1474yC) new Rp(hVar, 3), (InterfaceC1474yC) rp3, (InterfaceC1474yC) rp4, c1430xC, 16);
        new C0400Yc(rp4, c1430xC2, c1430xC, i7);
        Rp rp5 = new Rp(hVar, 5);
        C1430xC b2 = C1430xC.b(GA.f8275E);
        C1430xC b6 = C1430xC.b(AbstractC0821jb.f12671x);
        C1430xC b7 = C1430xC.b(AbstractC0821jb.f12672y);
        C1430xC b8 = C1430xC.b(GA.f8276F);
        int i8 = AC.f7169b;
        LinkedHashMap w5 = At.w(4);
        EnumC1057or enumC1057or = EnumC1057or.f13460p;
        Ct.n(b2, "provider");
        w5.put(enumC1057or, b2);
        EnumC1057or enumC1057or2 = EnumC1057or.f13461q;
        Ct.n(b6, "provider");
        w5.put(enumC1057or2, b6);
        EnumC1057or enumC1057or3 = EnumC1057or.f13463s;
        Ct.n(b7, "provider");
        w5.put(enumC1057or3, b7);
        EnumC1057or enumC1057or4 = EnumC1057or.f13465u;
        Ct.n(b8, "provider");
        w5.put(enumC1057or4, b8);
        C1430xC b9 = C1430xC.b(new C0400Yc(rp5, c1308uf.g, new AbstractC1386wC(w5), 12));
        int i9 = DC.f7610c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(b9);
        this.f23490n = C1430xC.b(new Mm(c1308uf.f14831d, new Dh(new DC(list, arrayList), i7), 29));
    }

    public static C2030b q(Reader reader, C0910lc c0910lc) {
        try {
            try {
                return new C2030b(new JsonReader(reader), c0910lc);
            } finally {
                a2.b.b(reader);
            }
        } catch (IOException | AssertionError | IllegalStateException | NumberFormatException | JSONException e) {
            throw new Xl("unable to parse ServerResponse", e);
        }
    }

    public void a(z zVar) {
        synchronized (this) {
            ((ArrayDeque) this.f23488l).add(zVar);
            zVar.f3531o.getClass();
            z f6 = f(zVar.f3531o.f3314m.f3316a.f3456d);
            if (f6 != null) {
                zVar.f3530n = f6.f3530n;
            }
        }
        m();
    }

    public synchronized void b(A a6) {
        ((ArrayDeque) this.f23490n).add(a6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x007b, code lost:
    
        r8.h(r0);
        r0 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    @Override // com.google.android.gms.internal.ads.Y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(int i6, int i7, C0413a2 c0413a2, byte[] bArr) {
        C0916li c0916li;
        int i8;
        int i9;
        C0660fo c0660fo;
        int w5;
        boolean z5;
        int i10 = 128;
        C0660fo c0660fo2 = (C0660fo) this.f23487k;
        c0660fo2.g(i6 + i7, bArr);
        c0660fo2.i(i6);
        int i11 = 255;
        int i12 = 0;
        if (c0660fo2.n() > 0 && (c0660fo2.f12171a[c0660fo2.f12172b] & 255) == 120) {
            if (((Inflater) this.f23490n) == null) {
                this.f23490n = new Inflater();
            }
            Inflater inflater = (Inflater) this.f23490n;
            int i13 = AbstractC1230sp.f14158a;
            int n2 = c0660fo2.n();
            C0660fo c0660fo3 = (C0660fo) this.f23488l;
            if (n2 <= 0) {
                z5 = false;
            } else {
                if (c0660fo3.f12171a.length < c0660fo2.n()) {
                    int n5 = c0660fo2.n();
                    c0660fo3.d(n5 + n5);
                }
                if (inflater == null) {
                    inflater = new Inflater();
                }
                Inflater inflater2 = inflater;
                inflater2.setInput(c0660fo2.f12171a, c0660fo2.f12172b, c0660fo2.n());
                int i14 = 0;
                while (true) {
                    try {
                        byte[] bArr2 = c0660fo3.f12171a;
                        i14 += inflater2.inflate(bArr2, i14, bArr2.length - i14);
                        if (!inflater2.finished()) {
                            if (inflater2.needsDictionary() || inflater2.needsInput()) {
                                break;
                            }
                            byte[] bArr3 = c0660fo3.f12171a;
                            if (i14 == bArr3.length) {
                                int length = bArr3.length;
                                c0660fo3.d(length + length);
                            }
                        } else {
                            break;
                        }
                    } catch (DataFormatException unused) {
                    } catch (Throwable th) {
                        inflater2.reset();
                        throw th;
                    }
                }
                inflater2.reset();
            }
            if (z5) {
                c0660fo2.g(c0660fo3.f12173c, c0660fo3.f12171a);
            }
        }
        C0849k2 c0849k2 = (C0849k2) this.f23489m;
        c0849k2.f12746d = 0;
        c0849k2.e = 0;
        c0849k2.f12747f = 0;
        c0849k2.g = 0;
        c0849k2.f12748h = 0;
        c0849k2.f12749i = 0;
        C0660fo c0660fo4 = c0849k2.f12743a;
        c0660fo4.f(0);
        c0849k2.f12745c = false;
        ArrayList arrayList = new ArrayList();
        while (c0660fo2.n() >= 3) {
            int i15 = c0660fo2.f12173c;
            int u4 = c0660fo2.u();
            int y5 = c0660fo2.y();
            int i16 = c0660fo2.f12172b + y5;
            if (i16 > i15) {
                c0660fo2.i(i15);
                c0916li = null;
            } else {
                int[] iArr = c0849k2.f12744b;
                if (u4 != i10) {
                    switch (u4) {
                        case 20:
                            if (y5 % 5 != 2) {
                                c0660fo = c0660fo2;
                            } else {
                                c0660fo2.j(2);
                                Arrays.fill(iArr, i12);
                                int i17 = y5 / 5;
                                int i18 = 0;
                                while (i18 < i17) {
                                    int u5 = c0660fo2.u();
                                    double u6 = c0660fo2.u();
                                    int u7 = c0660fo2.u() - 128;
                                    int u8 = c0660fo2.u() - 128;
                                    int u9 = c0660fo2.u() << 24;
                                    double d6 = u7;
                                    int max = Math.max(0, Math.min((int) ((1.402d * d6) + u6), i11)) << 16;
                                    double d7 = u8;
                                    iArr[u5] = u9 | max | (Math.max(0, Math.min((int) ((u6 - (0.34414d * d7)) - (d6 * 0.71414d)), 255)) << 8) | Math.max(0, Math.min((int) ((d7 * 1.772d) + u6), 255));
                                    i18++;
                                    c0660fo2 = c0660fo2;
                                    i11 = 255;
                                }
                                c0660fo = c0660fo2;
                                c0849k2.f12745c = true;
                            }
                            c0660fo2 = c0660fo;
                            break;
                        case C0898l7.zzm /* 21 */:
                            if (y5 >= 4) {
                                c0660fo2.j(3);
                                int i19 = y5 - 4;
                                if ((c0660fo2.u() & i10) != 0) {
                                    if (i19 >= 7 && (w5 = c0660fo2.w()) >= 4) {
                                        c0849k2.f12748h = c0660fo2.y();
                                        c0849k2.f12749i = c0660fo2.y();
                                        c0660fo4.f(w5 - 4);
                                        i19 = y5 - 11;
                                    }
                                }
                                int i20 = c0660fo4.f12172b;
                                int i21 = c0660fo4.f12173c;
                                if (i20 < i21 && i19 > 0) {
                                    int min = Math.min(i19, i21 - i20);
                                    c0660fo2.e(c0660fo4.f12171a, i20, min);
                                    c0660fo4.i(i20 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (y5 >= 19) {
                                c0849k2.f12746d = c0660fo2.y();
                                c0849k2.e = c0660fo2.y();
                                c0660fo2.j(11);
                                c0849k2.f12747f = c0660fo2.y();
                                c0849k2.g = c0660fo2.y();
                                break;
                            }
                            break;
                    }
                    c0916li = null;
                } else {
                    C0660fo c0660fo5 = c0660fo2;
                    if (c0849k2.f12746d != 0 && c0849k2.e != 0 && c0849k2.f12748h != 0 && c0849k2.f12749i != 0 && (i8 = c0660fo4.f12173c) != 0 && c0660fo4.f12172b == i8 && c0849k2.f12745c) {
                        c0660fo4.i(0);
                        int i22 = c0849k2.f12748h * c0849k2.f12749i;
                        int[] iArr2 = new int[i22];
                        int i23 = 0;
                        while (i23 < i22) {
                            int u10 = c0660fo4.u();
                            if (u10 != 0) {
                                iArr2[i23] = iArr[u10];
                                i23++;
                            } else {
                                int u11 = c0660fo4.u();
                                if (u11 != 0) {
                                    int i24 = u11 & 63;
                                    if ((u11 & 64) != 0) {
                                        i24 = (i24 << 8) | c0660fo4.u();
                                    }
                                    if ((u11 & 128) == 0) {
                                        i9 = iArr[0];
                                    } else {
                                        i9 = iArr[c0660fo4.u()];
                                    }
                                    int i25 = i23 + i24;
                                    Arrays.fill(iArr2, i23, i25, i9);
                                    i23 = i25;
                                }
                            }
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, c0849k2.f12748h, c0849k2.f12749i, Bitmap.Config.ARGB_8888);
                        float f6 = c0849k2.f12747f;
                        float f7 = c0849k2.f12746d;
                        float f8 = f6 / f7;
                        float f9 = c0849k2.g;
                        float f10 = c0849k2.e;
                        c0916li = new C0916li(null, null, null, createBitmap, f9 / f10, 0, 0, f8, 0, Integer.MIN_VALUE, -3.4028235E38f, c0849k2.f12748h / f7, c0849k2.f12749i / f10, Integer.MIN_VALUE, 0.0f);
                    } else {
                        c0916li = null;
                    }
                    c0849k2.f12746d = 0;
                    c0849k2.e = 0;
                    c0849k2.f12747f = 0;
                    c0849k2.g = 0;
                    c0849k2.f12748h = 0;
                    c0849k2.f12749i = 0;
                    c0660fo4.f(0);
                    c0849k2.f12745c = false;
                    c0660fo2 = c0660fo5;
                }
                c0660fo2.i(i16);
            }
            if (c0916li != null) {
                arrayList.add(c0916li);
            }
            i10 = 128;
            i11 = 255;
            i12 = 0;
        }
        c0413a2.mo1k(new T1(arrayList, -9223372036854775807L, -9223372036854775807L));
        z5 = false;
        inflater2.reset();
        if (z5) {
        }
        C0849k2 c0849k22 = (C0849k2) this.f23489m;
        c0849k22.f12746d = 0;
        c0849k22.e = 0;
        c0849k22.f12747f = 0;
        c0849k22.g = 0;
        c0849k22.f12748h = 0;
        c0849k22.f12749i = 0;
        C0660fo c0660fo42 = c0849k22.f12743a;
        c0660fo42.f(0);
        c0849k22.f12745c = false;
        ArrayList arrayList2 = new ArrayList();
        while (c0660fo2.n() >= 3) {
        }
        c0413a2.mo1k(new T1(arrayList2, -9223372036854775807L, -9223372036854775807L));
    }

    public synchronized ExecutorService d() {
        try {
            if (((ThreadPoolExecutor) this.f23487k) == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                SynchronousQueue synchronousQueue = new SynchronousQueue();
                byte[] bArr = U4.b.f3586a;
                this.f23487k = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new U4.a("OkHttp Dispatcher", false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ThreadPoolExecutor) this.f23487k;
    }

    public z f(String str) {
        Iterator it = ((ArrayDeque) this.f23489m).iterator();
        while (it.hasNext()) {
            z zVar = (z) it.next();
            if (zVar.f3531o.f3314m.f3316a.f3456d.equals(str)) {
                return zVar;
            }
        }
        Iterator it2 = ((ArrayDeque) this.f23488l).iterator();
        while (it2.hasNext()) {
            z zVar2 = (z) it2.next();
            if (zVar2.f3531o.f3314m.f3316a.f3456d.equals(str)) {
                return zVar2;
            }
        }
        return null;
    }

    public void g(z zVar) {
        zVar.f3530n.decrementAndGet();
        h((ArrayDeque) this.f23489m, zVar);
    }

    public void h(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        m();
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [r3.a, java.lang.Object] */
    public ArrayList i() {
        n g = n.g(0, "SELECT * FROM leftpagewidget ORDER BY `order`");
        LeftPageWidgetDatabase_Impl leftPageWidgetDatabase_Impl = (LeftPageWidgetDatabase_Impl) this.f23487k;
        leftPageWidgetDatabase_Impl.b();
        Cursor l2 = leftPageWidgetDatabase_Impl.l(g);
        try {
            int G4 = e.G(l2, "widgetId");
            int G5 = e.G(l2, "layoutId");
            int G6 = e.G(l2, "order");
            int G7 = e.G(l2, "size");
            int G8 = e.G(l2, "type");
            ArrayList arrayList = new ArrayList(l2.getCount());
            while (l2.moveToNext()) {
                ?? obj = new Object();
                obj.f23900a = l2.getInt(G4);
                obj.f23901b = l2.getInt(G5);
                obj.f23902c = l2.getInt(G6);
                obj.f23903d = l2.getInt(G7);
                obj.e = l2.getInt(G8);
                arrayList.add(obj);
            }
            return arrayList;
        } finally {
            l2.close();
            g.j();
        }
    }

    public long j(C2093a c2093a) {
        LeftPageWidgetDatabase_Impl leftPageWidgetDatabase_Impl = (LeftPageWidgetDatabase_Impl) this.f23487k;
        leftPageWidgetDatabase_Impl.b();
        leftPageWidgetDatabase_Impl.c();
        try {
            Q0.b bVar = (Q0.b) this.f23488l;
            C2230j a6 = bVar.a();
            try {
                bVar.d(a6, c2093a);
                long a7 = a6.a();
                bVar.c(a6);
                leftPageWidgetDatabase_Impl.m();
                return a7;
            } catch (Throwable th) {
                bVar.c(a6);
                throw th;
            }
        } finally {
            leftPageWidgetDatabase_Impl.j();
        }
    }

    @Override // E1.i
    public void k(JsonWriter jsonWriter) {
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("uri").value((String) this.f23487k);
        jsonWriter.name("verb").value((String) this.f23488l);
        jsonWriter.endObject();
        j.e(jsonWriter, (Map) this.f23489m);
        byte[] bArr = (byte[]) this.f23490n;
        if (bArr != null) {
            jsonWriter.name("body").value(Base64.encodeToString(bArr, 0));
        }
        jsonWriter.endObject();
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
        interfaceC0306Ie.E((C1539zq) this.f23487k, (Bq) this.f23488l);
        C0390We J2 = interfaceC0306Ie.J();
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.h9)).booleanValue() && J2 != null) {
            Dk dk = (Dk) this.f23490n;
            Nr nr = dk.f7805j;
            C0521cg c0521cg = (C0521cg) this.f23489m;
            Qm qm = dk.f7804i;
            J2.e(c0521cg, qm, nr);
            J2.f(c0521cg, qm, dk.f7801d);
        }
    }

    public void m() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.f23488l).iterator();
                while (it.hasNext()) {
                    z zVar = (z) it.next();
                    if (((ArrayDeque) this.f23489m).size() >= 64) {
                        break;
                    }
                    if (zVar.f3530n.get() < 5) {
                        it.remove();
                        zVar.f3530n.incrementAndGet();
                        arrayList.add(zVar);
                        ((ArrayDeque) this.f23489m).add(zVar);
                    }
                }
                n();
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            z zVar2 = (z) arrayList.get(i6);
            ExecutorService d6 = d();
            A a6 = zVar2.f3531o;
            try {
                try {
                    ((ThreadPoolExecutor) d6).execute(zVar2);
                } catch (Throwable th2) {
                    a6.f3312k.f3505k.g(zVar2);
                    throw th2;
                }
            } catch (RejectedExecutionException e) {
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(e);
                a6.f3313l.f(interruptedIOException);
                zVar2.f3529m.o(interruptedIOException);
                a6.f3312k.f3505k.g(zVar2);
            }
        }
    }

    public synchronized int n() {
        return ((ArrayDeque) this.f23489m).size() + ((ArrayDeque) this.f23490n).size();
    }

    public void o(int i6, int i7) {
        LeftPageWidgetDatabase_Impl leftPageWidgetDatabase_Impl = (LeftPageWidgetDatabase_Impl) this.f23487k;
        leftPageWidgetDatabase_Impl.b();
        Q0.e eVar = (Q0.e) this.f23490n;
        C2230j a6 = eVar.a();
        a6.o(1, i7);
        a6.o(2, i6);
        try {
            leftPageWidgetDatabase_Impl.c();
            try {
                a6.c();
                leftPageWidgetDatabase_Impl.m();
            } finally {
                leftPageWidgetDatabase_Impl.j();
            }
        } finally {
            eVar.c(a6);
        }
    }

    public C1040oa p(Context context, E1.a aVar, RunnableC1540zr runnableC1540zr) {
        C1040oa c1040oa;
        synchronized (this.f23487k) {
            try {
                if (((C1040oa) this.f23489m) == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    this.f23489m = new C1040oa(context, aVar, (String) r.f441d.f444c.a(AbstractC1293u7.f14557a), runnableC1540zr);
                }
                c1040oa = (C1040oa) this.f23489m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1040oa;
    }

    public C1040oa r(Context context, E1.a aVar, RunnableC1540zr runnableC1540zr) {
        C1040oa c1040oa;
        synchronized (this.f23488l) {
            try {
                if (((C1040oa) this.f23490n) == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    this.f23490n = new C1040oa(context, aVar, (String) AbstractC0637f8.f12100a.t(), runnableC1540zr);
                }
                c1040oa = (C1040oa) this.f23490n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1040oa;
    }

    public void s(int i6) {
        this.f23487k = Integer.valueOf(i6);
    }

    public void t(int i6) {
        this.f23488l = Integer.valueOf(i6);
    }

    public Cw u() {
        C1103pt c1103pt;
        C0857kA b2;
        Hw hw = (Hw) this.f23487k;
        if (hw != null) {
            C1103pt c1103pt2 = (C1103pt) this.f23488l;
            if (c1103pt2 != null && (c1103pt = (C1103pt) this.f23489m) != null) {
                if (hw.f8669a == ((C0857kA) c1103pt2.f13715l).f12761a.length) {
                    if (hw.f8670b == ((C0857kA) c1103pt.f13715l).f12761a.length) {
                        if (hw.a() && ((Integer) this.f23490n) == null) {
                            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                        }
                        if (!((Hw) this.f23487k).a() && ((Integer) this.f23490n) != null) {
                            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
                        }
                        C0974mw c0974mw = ((Hw) this.f23487k).e;
                        if (c0974mw == C0974mw.f13192r) {
                            b2 = Ux.f10484a;
                        } else if (c0974mw == C0974mw.f13191q) {
                            b2 = Ux.a(((Integer) this.f23490n).intValue());
                        } else if (c0974mw == C0974mw.f13190p) {
                            b2 = Ux.b(((Integer) this.f23490n).intValue());
                        } else {
                            throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(((Hw) this.f23487k).e)));
                        }
                        return new Cw((Hw) this.f23487k, (C1103pt) this.f23488l, (C1103pt) this.f23489m, b2, (Integer) this.f23490n);
                    }
                    throw new GeneralSecurityException("HMAC key size mismatch");
                }
                throw new GeneralSecurityException("AES key size mismatch");
            }
            throw new GeneralSecurityException("Cannot build without key material");
        }
        throw new GeneralSecurityException("Cannot build without parameters");
    }

    public C1547zy v() {
        Integer num = (Integer) this.f23487k;
        if (num != null) {
            if (((Integer) this.f23488l) != null) {
                if (((C1459xy) this.f23489m) != null) {
                    if (num.intValue() >= 16) {
                        Integer num2 = (Integer) this.f23488l;
                        int intValue = num2.intValue();
                        C1459xy c1459xy = (C1459xy) this.f23489m;
                        if (intValue >= 10) {
                            if (c1459xy == C1459xy.f15470b) {
                                if (intValue > 20) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
                                }
                            } else if (c1459xy == C1459xy.f15471c) {
                                if (intValue > 28) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
                                }
                            } else if (c1459xy == C1459xy.f15472d) {
                                if (intValue > 32) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
                                }
                            } else if (c1459xy == C1459xy.e) {
                                if (intValue > 48) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
                                }
                            } else if (c1459xy == C1459xy.f15473f) {
                                if (intValue > 64) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
                                }
                            } else {
                                throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                            }
                            return new C1547zy(((Integer) this.f23487k).intValue(), ((Integer) this.f23488l).intValue(), (C1503yy) this.f23490n, (C1459xy) this.f23489m);
                        }
                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
                    }
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f23487k));
                }
                throw new GeneralSecurityException("hash type is not set");
            }
            throw new GeneralSecurityException("tag size is not set");
        }
        throw new GeneralSecurityException("key size is not set");
    }

    public void x(j2.i iVar, V1.i iVar2, m2.j jVar) {
        f fVar;
        IInterface abstractC1379w5;
        IInterface bVar;
        IBinder asBinder;
        ((j2.h) ((androidx.media.j) this.f23487k).f6352l).o();
        g gVar = (g) iVar2.f3708c;
        IBinder iBinder = null;
        if (gVar == null) {
            fVar = null;
        } else {
            synchronized (((HashMap) this.f23490n)) {
                try {
                    fVar = (f) ((HashMap) this.f23490n).get(gVar);
                    if (fVar == null) {
                        fVar = new f(iVar2);
                    }
                    ((HashMap) this.f23490n).put(gVar, fVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (fVar == null) {
            return;
        }
        j2.e s4 = ((androidx.media.j) this.f23487k).s();
        int i6 = f.f21872m;
        IInterface queryLocalInterface = fVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        if (queryLocalInterface instanceof l) {
            abstractC1379w5 = (l) queryLocalInterface;
        } else {
            abstractC1379w5 = new AbstractC1379w5(fVar, "com.google.android.gms.location.ILocationCallback", 3);
        }
        IInterface queryLocalInterface2 = jVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
        if (queryLocalInterface2 instanceof d) {
            bVar = (d) queryLocalInterface2;
        } else {
            bVar = new j2.b(jVar);
        }
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(s4.f15111m);
        int i7 = j2.j.f21889a;
        obtain.writeInt(1);
        int b02 = android.support.v4.media.session.i.b0(obtain, 20293);
        android.support.v4.media.session.i.f0(obtain, 1, 4);
        obtain.writeInt(1);
        android.support.v4.media.session.i.V(obtain, 2, iVar, 0);
        if (abstractC1379w5 == null) {
            asBinder = null;
        } else {
            asBinder = abstractC1379w5.asBinder();
        }
        android.support.v4.media.session.i.U(obtain, 5, asBinder);
        if (bVar != null) {
            iBinder = bVar.asBinder();
        }
        android.support.v4.media.session.i.U(obtain, 6, iBinder);
        android.support.v4.media.session.i.d0(obtain, b02);
        s4.U2(obtain, 59);
    }

    public void y() {
        IInterface abstractC1379w5;
        synchronized (((HashMap) this.f23488l)) {
            try {
                Iterator it = ((HashMap) this.f23488l).values().iterator();
                while (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                }
                ((HashMap) this.f23488l).clear();
            } finally {
            }
        }
        synchronized (((HashMap) this.f23490n)) {
            try {
                for (f fVar : ((HashMap) this.f23490n).values()) {
                    if (fVar != null) {
                        j2.e s4 = ((androidx.media.j) this.f23487k).s();
                        int i6 = f.f21872m;
                        IInterface queryLocalInterface = fVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                        if (queryLocalInterface instanceof l) {
                            abstractC1379w5 = (l) queryLocalInterface;
                        } else {
                            abstractC1379w5 = new AbstractC1379w5(fVar, "com.google.android.gms.location.ILocationCallback", 3);
                        }
                        Parcel obtain = Parcel.obtain();
                        obtain.writeInterfaceToken(s4.f15111m);
                        int i7 = j2.j.f21889a;
                        obtain.writeInt(1);
                        int b02 = android.support.v4.media.session.i.b0(obtain, 20293);
                        android.support.v4.media.session.i.f0(obtain, 1, 4);
                        obtain.writeInt(2);
                        IBinder iBinder = null;
                        if (abstractC1379w5 != null) {
                            iBinder = abstractC1379w5.asBinder();
                        }
                        android.support.v4.media.session.i.U(obtain, 5, iBinder);
                        android.support.v4.media.session.i.d0(obtain, b02);
                        s4.U2(obtain, 59);
                    }
                }
                ((HashMap) this.f23490n).clear();
            } finally {
            }
        }
        synchronized (((HashMap) this.f23489m)) {
            try {
                Iterator it2 = ((HashMap) this.f23489m).values().iterator();
                while (it2.hasNext()) {
                    if (it2.next() != null) {
                        throw new ClassCastException();
                    }
                }
                ((HashMap) this.f23489m).clear();
            } finally {
            }
        }
    }

    public /* synthetic */ C2030b(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f23487k = obj2;
        this.f23488l = obj3;
        this.f23489m = obj4;
        this.f23490n = obj;
    }

    public /* synthetic */ C2030b(String str, String str2, Map map, byte[] bArr) {
        this.f23487k = str;
        this.f23488l = str2;
        this.f23489m = map;
        this.f23490n = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public C2030b(JsonReader jsonReader, C0910lc c0910lc) {
        Bundle bundle;
        this.f23490n = c0910lc;
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue() && c0910lc != null && (bundle = c0910lc.f12942w) != null) {
            A1.r.f67A.f75j.getClass();
            bundle.putLong("server-response-parse-start", System.currentTimeMillis());
        }
        ?? r9 = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList();
        jsonReader.beginObject();
        Bq bq = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if ("responses".equals(nextName)) {
                jsonReader.beginArray();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    if ("ad_configs".equals(nextName2)) {
                        r9 = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            r9.add(new C1539zq(jsonReader));
                        }
                        jsonReader.endArray();
                    } else if (nextName2.equals("common")) {
                        bq = new Bq(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                jsonReader.endArray();
            } else if (nextName.equals("actions")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginObject();
                    String str = null;
                    JSONObject jSONObject = null;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        if ("name".equals(nextName3)) {
                            str = jsonReader.nextString();
                        } else if ("info".equals(nextName3)) {
                            jSONObject = android.support.v4.media.session.i.j0(jsonReader);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    if (str != null) {
                        arrayList.add(new Dq(str, jSONObject));
                    }
                    jsonReader.endObject();
                }
                jsonReader.endArray();
            }
        }
        this.f23489m = arrayList;
        this.f23487k = r9;
        this.f23488l = bq == null ? new Bq(new JsonReader(new StringReader("{}"))) : bq;
    }

    @Override // com.google.android.gms.internal.ads.Y1
    /* renamed from: e */
    public /* synthetic */ void mo9e() {
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
    }

    public C2030b(LeftPageWidgetDatabase_Impl leftPageWidgetDatabase_Impl) {
        this.f23487k = leftPageWidgetDatabase_Impl;
        new Q0.b(leftPageWidgetDatabase_Impl, 7);
        this.f23488l = new Q0.b(leftPageWidgetDatabase_Impl, 8);
        this.f23489m = new C2029a(leftPageWidgetDatabase_Impl, 0);
        new C2029a(leftPageWidgetDatabase_Impl, 1);
        this.f23490n = new Q0.e(leftPageWidgetDatabase_Impl, 11);
    }

    public C2030b(int i6) {
        switch (i6) {
            case 3:
                this.f23487k = new C0660fo();
                this.f23488l = new C0660fo();
                this.f23489m = new C0849k2();
                return;
            case 4:
                this.f23487k = new Object();
                this.f23488l = new Object();
                return;
            case 9:
                this.f23487k = null;
                this.f23488l = null;
                this.f23489m = null;
                this.f23490n = null;
                return;
            case 10:
                this.f23487k = null;
                this.f23488l = null;
                this.f23489m = null;
                this.f23490n = C1503yy.e;
                return;
            default:
                this.f23488l = new ArrayDeque();
                this.f23489m = new ArrayDeque();
                this.f23490n = new ArrayDeque();
                return;
        }
    }
}
