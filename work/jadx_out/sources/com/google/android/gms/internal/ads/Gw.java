package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Gw implements Qv, InterfaceC1531zi, InterfaceC0837jr {

    /* renamed from: A, reason: collision with root package name */
    public static final Gw f8478A;

    /* renamed from: B, reason: collision with root package name */
    public static final Gw f8479B;

    /* renamed from: C, reason: collision with root package name */
    public static final Gw f8480C;

    /* renamed from: D, reason: collision with root package name */
    public static final Gw f8481D;

    /* renamed from: E, reason: collision with root package name */
    public static final Gw f8482E;

    /* renamed from: m, reason: collision with root package name */
    public static final Gw f8483m;

    /* renamed from: n, reason: collision with root package name */
    public static final Gw f8484n;

    /* renamed from: o, reason: collision with root package name */
    public static final Gw f8485o;

    /* renamed from: p, reason: collision with root package name */
    public static final Gw f8486p;

    /* renamed from: q, reason: collision with root package name */
    public static final Gw f8487q;

    /* renamed from: r, reason: collision with root package name */
    public static final Gw f8488r;

    /* renamed from: s, reason: collision with root package name */
    public static final Gw f8489s;

    /* renamed from: t, reason: collision with root package name */
    public static final Gw f8490t;

    /* renamed from: u, reason: collision with root package name */
    public static final Gw f8491u;

    /* renamed from: v, reason: collision with root package name */
    public static final Gw f8492v;

    /* renamed from: w, reason: collision with root package name */
    public static final Gw f8493w;

    /* renamed from: x, reason: collision with root package name */
    public static final Gw f8494x;

    /* renamed from: y, reason: collision with root package name */
    public static final Gw f8495y;

    /* renamed from: z, reason: collision with root package name */
    public static final Gw f8496z;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8497k;

    /* renamed from: l, reason: collision with root package name */
    public String f8498l;

    static {
        int i6 = 0;
        f8483m = new Gw("SHA1", i6);
        f8484n = new Gw("SHA224", i6);
        f8485o = new Gw("SHA256", i6);
        f8486p = new Gw("SHA384", i6);
        f8487q = new Gw("SHA512", i6);
        int i7 = 1;
        f8488r = new Gw("TINK", i7);
        f8489s = new Gw("CRUNCHY", i7);
        f8490t = new Gw("NO_PREFIX", i7);
        int i8 = 2;
        f8491u = new Gw("TINK", i8);
        f8492v = new Gw("CRUNCHY", i8);
        f8493w = new Gw("NO_PREFIX", i8);
        int i9 = 3;
        f8494x = new Gw("TINK", i9);
        f8495y = new Gw("NO_PREFIX", i9);
        int i10 = 4;
        f8496z = new Gw("TINK", i10);
        f8478A = new Gw("NO_PREFIX", i10);
        int i11 = 5;
        f8479B = new Gw("TINK", i11);
        f8480C = new Gw("CRUNCHY", i11);
        f8481D = new Gw("LEGACY", i11);
        f8482E = new Gw("NO_PREFIX", i11);
    }

    public static Gw a(C0660fo c0660fo) {
        String str;
        c0660fo.j(2);
        int u4 = c0660fo.u();
        int i6 = u4 >> 1;
        int i7 = u4 & 1;
        int u5 = c0660fo.u() >> 3;
        if (i6 != 4 && i6 != 5 && i6 != 7) {
            if (i6 == 8) {
                str = "hev1";
            } else if (i6 == 9) {
                str = "avc3";
            } else {
                return null;
            }
        } else {
            str = "dvhe";
        }
        int i8 = u5 | (i7 << 5);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = ".0";
        sb.append(".0");
        sb.append(i6);
        if (i8 >= 10) {
            str2 = ".";
        }
        sb.append(str2);
        sb.append(i8);
        return new Gw(sb.toString(), 6);
    }

    public static String f(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                "Unable to format ".concat(str2);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return Up.o(str, " : ", str2);
    }

    public void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            f(this.f8498l, str, objArr);
        }
    }

    public void c(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            f(this.f8498l, str, objArr);
        }
    }

    public void d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            f(this.f8498l, str, objArr);
        }
    }

    public void e(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            f(this.f8498l, str, objArr);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        ((SQLiteDatabase) obj).delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{this.f8498l, Integer.toString(0)});
        return null;
    }

    public String toString() {
        switch (this.f8497k) {
            case 0:
                return this.f8498l;
            case 1:
                return this.f8498l;
            case 2:
                return this.f8498l;
            case 3:
                return this.f8498l;
            case 4:
                return this.f8498l;
            case 5:
                return this.f8498l;
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        A1.r.f67A.g.i(this.f8498l, th);
    }

    public /* synthetic */ Gw(String str, int i6) {
        this.f8497k = i6;
        this.f8498l = str;
    }

    public Gw(String str) {
        this.f8497k = 12;
        this.f8498l = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k, reason: collision with other method in class */
    public void mo1k(Object obj) {
        switch (this.f8497k) {
            case 8:
                ((Gi) obj).H(this.f8498l);
                return;
            default:
                ((Xi) obj).a(this.f8498l);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
    }
}
