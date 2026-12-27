package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class Mn implements InterfaceC0786ij, Iy {

    /* renamed from: o, reason: collision with root package name */
    public static Mn f9360o;

    /* renamed from: k, reason: collision with root package name */
    public int f9361k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f9362l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f9363m;

    /* renamed from: n, reason: collision with root package name */
    public Object f9364n;

    public Mn(C1539zq c1539zq, InterfaceC0691gb interfaceC0691gb, int i6) {
        this.f9364n = null;
        this.f9362l = c1539zq;
        this.f9363m = interfaceC0691gb;
        this.f9361k = i6;
    }

    public static synchronized Mn f(Context context) {
        Mn mn;
        synchronized (Mn.class) {
            try {
                if (f9360o == null) {
                    f9360o = new Mn(context);
                }
                mn = f9360o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mn;
    }

    public static /* synthetic */ void g(Mn mn, int i6) {
        synchronized (mn.f9364n) {
            try {
                if (mn.f9361k == i6) {
                    return;
                }
                mn.f9361k = i6;
                Iterator it = ((CopyOnWriteArrayList) mn.f9363m).iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    C1214sG c1214sG = (C1214sG) weakReference.get();
                    if (c1214sG != null) {
                        C1258tG.c(c1214sG.f14091a, i6);
                    } else {
                        ((CopyOnWriteArrayList) mn.f9363m).remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0786ij
    public void a(boolean z5, Context context, Lh lh) {
        boolean N5;
        try {
            int a6 = u.f.a(this.f9361k);
            InterfaceC0691gb interfaceC0691gb = (InterfaceC0691gb) this.f9363m;
            if (a6 != 1) {
                if (a6 != 2) {
                    if (a6 == 5) {
                        N5 = interfaceC0691gb.U(new d2.b(context));
                    }
                    throw new Exception("Adapter failed to show.");
                }
                N5 = interfaceC0691gb.q1(new d2.b(context));
            } else {
                N5 = interfaceC0691gb.N(new d2.b(context));
            }
            if (N5) {
                if (((Nh) this.f9364n) != null) {
                    if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.m1)).booleanValue() && ((C1539zq) this.f9362l).f15941Y == 2) {
                        ((Nh) this.f9364n).f();
                        return;
                    }
                    return;
                }
                return;
            }
            throw new Exception("Adapter failed to show.");
        } catch (Throwable th) {
            throw new Exception(th);
        }
    }

    @Override // com.google.android.gms.internal.ads.Iy
    public byte[] b(int i6, byte[] bArr) {
        if (i6 <= this.f9361k) {
            C0771iA c0771iA = (C0771iA) this.f9362l;
            ((Mac) c0771iA.get()).update(bArr);
            return Arrays.copyOf(((Mac) c0771iA.get()).doFinal(), i6);
        }
        throw new InvalidAlgorithmParameterException("tag size too big");
    }

    public int c() {
        int i6;
        synchronized (this.f9364n) {
            i6 = this.f9361k;
        }
        return i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (r10 == false) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(C1247t5 c1247t5, C1110q c1110q) {
        boolean z5;
        C1335v5 e;
        C1335v5 e4;
        boolean z6;
        String F4 = c1247t5.y().F();
        byte[] c6 = c1247t5.A().c();
        byte[] c7 = c1247t5.z().c();
        if (!TextUtils.isEmpty(F4) && c7 != null && c7.length != 0) {
            File file = (File) this.f9363m;
            L.W(file);
            file.mkdirs();
            L.O(file, F4).mkdirs();
            File D5 = L.D(F4, "pcam.jar", file);
            if ((c6 == null || c6.length <= 0 || L.b0(D5, c6)) && L.b0(L.D(F4, "pcbc", file), c7)) {
                File D6 = L.D(c1247t5.y().F(), "pcam.jar", file);
                if (D6.exists() && c1110q != null) {
                    try {
                        z6 = C1110q.o(D6);
                    } catch (GeneralSecurityException unused) {
                        z6 = false;
                    }
                }
                String F5 = c1247t5.y().F();
                if (!TextUtils.isEmpty(F5)) {
                    File D7 = L.D(F5, "pcam.jar", file);
                    File D8 = L.D(F5, "pcbc", file);
                    File D9 = L.D(F5, "pcam.jar", h());
                    File D10 = L.D(F5, "pcbc", h());
                    if ((!D7.exists() || D7.renameTo(D9)) && D8.exists() && D8.renameTo(D10)) {
                        C1291u5 A5 = C1335v5.A();
                        String F6 = c1247t5.y().F();
                        A5.e();
                        C1335v5.G((C1335v5) A5.f8546l, F6);
                        String E5 = c1247t5.y().E();
                        A5.e();
                        C1335v5.I((C1335v5) A5.f8546l, E5);
                        long x2 = c1247t5.y().x();
                        A5.e();
                        C1335v5.K((C1335v5) A5.f8546l, x2);
                        long z7 = c1247t5.y().z();
                        A5.e();
                        C1335v5.H((C1335v5) A5.f8546l, z7);
                        long y5 = c1247t5.y().y();
                        A5.e();
                        C1335v5.J((C1335v5) A5.f8546l, y5);
                        C1335v5 c1335v5 = (C1335v5) A5.b();
                        C1335v5 e6 = e(1);
                        SharedPreferences.Editor edit = ((SharedPreferences) this.f9364n).edit();
                        int i6 = this.f9361k;
                        if (e6 != null && !c1335v5.F().equals(e6.F())) {
                            StringBuilder sb = new StringBuilder("FBAMTD");
                            sb.append(i6 - 1);
                            edit.putString(sb.toString(), a2.b.a(e6.d()));
                        }
                        StringBuilder sb2 = new StringBuilder("LATMTD");
                        sb2.append(i6 - 1);
                        edit.putString(sb2.toString(), a2.b.a(c1335v5.d()));
                        if (edit.commit()) {
                            z5 = true;
                            HashSet hashSet = new HashSet();
                            e = e(1);
                            if (e != null) {
                                hashSet.add(e.F());
                            }
                            e4 = e(2);
                            if (e4 != null) {
                                hashSet.add(e4.F());
                            }
                            for (File file2 : h().listFiles()) {
                                String name = file2.getName();
                                if (!hashSet.contains(name)) {
                                    L.W(L.O(h(), name));
                                }
                            }
                            return z5;
                        }
                    }
                }
                z5 = false;
                HashSet hashSet2 = new HashSet();
                e = e(1);
                if (e != null) {
                }
                e4 = e(2);
                if (e4 != null) {
                }
                while (r4 < r1) {
                }
                return z5;
            }
        }
        return false;
    }

    public C1335v5 e(int i6) {
        String string;
        int i7 = this.f9361k;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f9364n;
        if (i6 == 1) {
            StringBuilder sb = new StringBuilder("LATMTD");
            sb.append(i7 - 1);
            string = sharedPreferences.getString(sb.toString(), null);
        } else {
            StringBuilder sb2 = new StringBuilder("FBAMTD");
            sb2.append(i7 - 1);
            string = sharedPreferences.getString(sb2.toString(), null);
        }
        if (!TextUtils.isEmpty(string)) {
            try {
                byte[] i8 = a2.b.i(string);
                C1335v5 C2 = C1335v5.C(AbstractC1296uA.s(i8, 0, i8.length));
                String F4 = C2.F();
                File D5 = L.D(F4, "pcam.jar", h());
                if (!D5.exists()) {
                    D5 = L.D(F4, "pcam", h());
                }
                File D6 = L.D(F4, "pcbc", h());
                if (D5.exists()) {
                    if (D6.exists()) {
                        return C2;
                    }
                }
            } catch (TA unused) {
            }
        }
        return null;
    }

    public File h() {
        File file = new File((File) this.f9362l, Integer.toString(this.f9361k - 1));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public Mn(Vs vs, C1103pt c1103pt) {
        Object obj = new Object();
        this.f9362l = vs;
        this.f9363m = c1103pt;
        this.f9364n = obj;
        this.f9361k = 1048576;
    }

    public Mn(Context context) {
        this.f9362l = new Handler(Looper.getMainLooper());
        this.f9363m = new CopyOnWriteArrayList();
        this.f9364n = new Object();
        this.f9361k = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new zzeh(this), intentFilter);
    }

    public Mn(Context context, int i6) {
        this.f9364n = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        L.t(dir, false);
        this.f9362l = dir;
        File dir2 = context.getDir("tmppccache", 0);
        L.t(dir2, true);
        this.f9363m = dir2;
        this.f9361k = i6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Mn(String str, SecretKeySpec secretKeySpec) {
        char c6;
        int i6;
        C0771iA c0771iA = new C0771iA(this);
        this.f9362l = c0771iA;
        if (At.j(2)) {
            this.f9363m = str;
            this.f9364n = secretKeySpec;
            if (secretKeySpec.getEncoded().length >= 16) {
                switch (str.hashCode()) {
                    case -1823053428:
                        if (str.equals("HMACSHA1")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 392315023:
                        if (str.equals("HMACSHA224")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 392315118:
                        if (str.equals("HMACSHA256")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 392316170:
                        if (str.equals("HMACSHA384")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 392317873:
                        if (str.equals("HMACSHA512")) {
                            c6 = 4;
                            break;
                        }
                        c6 = 65535;
                        break;
                    default:
                        c6 = 65535;
                        break;
                }
                if (c6 == 0) {
                    i6 = 20;
                } else if (c6 == 1) {
                    i6 = 28;
                } else if (c6 == 2) {
                    i6 = 32;
                } else if (c6 == 3) {
                    i6 = 48;
                } else {
                    if (c6 != 4) {
                        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
                    }
                    i6 = 64;
                }
                this.f9361k = i6;
                c0771iA.get();
                return;
            }
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
