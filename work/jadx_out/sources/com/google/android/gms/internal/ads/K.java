package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.util.C0244m;
import d2.InterfaceC1722a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.lang.Character;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public abstract class K {

    /* renamed from: a, reason: collision with root package name */
    public static int f8968a = 2;

    public static O0 A(int i6, String str, C0660fo c0660fo, boolean z5, boolean z6) {
        int r5 = r(c0660fo);
        if (z6) {
            r5 = Math.min(1, r5);
        }
        if (r5 >= 0) {
            if (z5) {
                return new T0(str, null, AbstractC1191ru.o(Integer.toString(r5)));
            }
            return new L0("und", str, Integer.toString(r5));
        }
        AbstractC0821jb.x("Failed to parse uint8 attribute: ".concat(AbstractC1024o1.i(i6)));
        return null;
    }

    public static String B(String str, Context context, boolean z5, HashMap hashMap) {
        C0562dd c0562dd;
        String a6;
        C1161r7 c1161r7 = AbstractC1293u7.f14595g0;
        B1.r rVar = B1.r.f441d;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue() || z5) {
            A1.r rVar2 = A1.r.f67A;
            if (rVar2.f88w.g(context) && !TextUtils.isEmpty(str) && (a6 = (c0562dd = rVar2.f88w).a(context)) != null) {
                C1161r7 c1161r72 = AbstractC1293u7.f14551Z;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                String str2 = (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72);
                boolean booleanValue = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14545Y)).booleanValue();
                com.google.android.gms.ads.internal.util.J j6 = rVar2.f70c;
                if (booleanValue && str.contains(str2)) {
                    j6.getClass();
                    if (com.google.android.gms.ads.internal.util.J.u(str, j6.f6998a, (String) rVar.f444c.a(AbstractC1293u7.f14528V))) {
                        c0562dd.d(context, a6, (Map) hashMap.get("_ac"));
                        return K(context, str).replace(str2, a6);
                    }
                    j6.getClass();
                    if (com.google.android.gms.ads.internal.util.J.u(str, j6.f6999b, (String) rVar.f444c.a(AbstractC1293u7.f14534W))) {
                        c0562dd.e(context, a6, (Map) hashMap.get("_ai"));
                        return K(context, str).replace(str2, a6);
                    }
                    return str;
                }
                if (!str.contains("fbs_aeid") && !((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14539X)).booleanValue()) {
                    j6.getClass();
                    if (com.google.android.gms.ads.internal.util.J.u(str, j6.f6998a, (String) rVar.f444c.a(AbstractC1293u7.f14528V))) {
                        c0562dd.d(context, a6, (Map) hashMap.get("_ac"));
                        return f(K(context, str), "fbs_aeid", a6).toString();
                    }
                    j6.getClass();
                    if (com.google.android.gms.ads.internal.util.J.u(str, j6.f6999b, (String) rVar.f444c.a(AbstractC1293u7.f14534W))) {
                        c0562dd.e(context, a6, (Map) hashMap.get("_ai"));
                        return f(K(context, str), "fbs_aeid", a6).toString();
                    }
                    return str;
                }
                return str;
            }
            return str;
        }
        return str;
    }

    public static void C(SQLiteDatabase sQLiteDatabase, long j6, byte[] bArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(j6));
        contentValues.put("serialized_proto_data", bArr);
        if (sQLiteDatabase.update("offline_signal_contents", contentValues, "timestamp = ?", new String[]{String.valueOf(j6)}) == 0) {
            sQLiteDatabase.insert("offline_signal_contents", null, contentValues);
        }
    }

    public static void D(String str, String str2, Bundle bundle) {
        if (str2 != null) {
            bundle.putString(str, str2);
        }
    }

    public static boolean E(B b2) {
        C0660fo c0660fo = new C0660fo(8);
        int i6 = C1114q3.a(b2, c0660fo).f13750a;
        if (i6 != 1380533830 && i6 != 1380333108) {
            return false;
        }
        b2.D(c0660fo.f12171a, 0, 4, false);
        c0660fo.i(0);
        int p5 = c0660fo.p();
        if (p5 != 1463899717) {
            AbstractC0821jb.p("Unsupported form type: " + p5);
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
    
        if (r4 != r25.f9401f) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0097, code lost:
    
        if ((r24.u() * 1000) == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
    
        if (r5 == r1) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean F(C0660fo c0660fo, N n2, int i6, J j6) {
        boolean z5;
        int i7 = c0660fo.f12172b;
        long C2 = c0660fo.C();
        long j7 = C2 >>> 16;
        if (j7 == i6) {
            if ((j7 & 1) == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            long j8 = C2 >> 12;
            long j9 = C2 >> 8;
            long j10 = C2 >> 4;
            long j11 = C2 >> 1;
            long j12 = C2 & 1;
            int i8 = (int) (j10 & 15);
            if (i8 > 7 ? !(i8 > 10 || n2.g != 2) : i8 == n2.g - 1) {
                int i9 = (int) (j11 & 7);
                if ((i9 == 0 || i9 == n2.f9403i) && j12 != 1) {
                    try {
                        long E5 = c0660fo.E();
                        if (!z5) {
                            E5 *= n2.f9398b;
                        }
                        j6.f8804k = E5;
                        int b2 = b((int) (j8 & 15), c0660fo);
                        if (b2 != -1 && b2 <= n2.f9398b) {
                            int i10 = (int) (j9 & 15);
                            if (i10 != 0) {
                                if (i10 > 11) {
                                    int i11 = n2.e;
                                    if (i10 != 12) {
                                        if (i10 <= 14) {
                                            int y5 = c0660fo.y();
                                            if (i10 == 14) {
                                                y5 *= 10;
                                            }
                                        }
                                    }
                                }
                            }
                            int u4 = c0660fo.u();
                            int i12 = c0660fo.f12172b;
                            byte[] bArr = c0660fo.f12171a;
                            int i13 = i12 - 1;
                            int i14 = AbstractC1230sp.f14158a;
                            int i15 = 0;
                            for (int i16 = i7; i16 < i13; i16++) {
                                i15 = AbstractC1230sp.f14168m[i15 ^ (bArr[i16] & 255)];
                            }
                            if (u4 == i15) {
                                return true;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x005b. Please report as an issue. */
    public static B1.A0 G(int i6, String str, B1.A0 a02) {
        String str2;
        int i7 = i6 - 1;
        if (str == null) {
            if (i6 != 0) {
                str = "No fill.";
                switch (i7) {
                    case 1:
                        str = "Invalid request.";
                        break;
                    case 2:
                        break;
                    case 3:
                        str = "App ID missing.";
                        break;
                    case 4:
                        str = "Network error.";
                        break;
                    case 5:
                        str = "Invalid request: Invalid ad unit ID.";
                        break;
                    case 6:
                        str = "Invalid request: Invalid ad size.";
                        break;
                    case 7:
                        str = "A mediation adapter failed to show the ad.";
                        break;
                    case 8:
                        str = "The ad is not ready.";
                        break;
                    case 9:
                        str = "The ad has already been shown.";
                        break;
                    case 10:
                        str = "The ad can not be shown when app is not in foreground.";
                        break;
                    case 11:
                    default:
                        str = "Internal error.";
                        break;
                    case 12:
                        if (((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.w7)).intValue() <= 0) {
                            str = "The mediation adapter did not return an ad.";
                            break;
                        }
                        break;
                    case 13:
                        str = "Mismatch request IDs.";
                        break;
                    case 14:
                        str = "Invalid ad string.";
                        break;
                    case 15:
                        str = "Ad inspector had an internal error.";
                        break;
                    case 16:
                        str = "Ad inspector failed to load.";
                        break;
                    case 17:
                        str = "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.";
                        break;
                    case 18:
                        str = "Ad inspector cannot be opened because it is already open.";
                        break;
                }
            } else {
                throw null;
            }
        }
        String str3 = str;
        if (i6 != 0) {
            int i8 = 2;
            switch (i7) {
                case 0:
                case 11:
                case 15:
                    i8 = 0;
                    return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                case 1:
                case 5:
                case 6:
                case 9:
                case 16:
                    i8 = 1;
                    return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                case 2:
                case 10:
                case 18:
                    i8 = 3;
                    return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                case 3:
                    i8 = 8;
                    return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                case 4:
                case 8:
                case 17:
                    return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                case 7:
                    i8 = 4;
                    return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                case 12:
                    if (((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.w7)).intValue() <= 0) {
                        i8 = 9;
                        return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                    }
                    i8 = 3;
                    return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                case 13:
                    i8 = 10;
                    return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                case 14:
                    i8 = 11;
                    return new B1.A0(i8, str3, "com.google.android.gms.ads", a02, null);
                default:
                    switch (i6) {
                        case 1:
                            str2 = "INTERNAL_ERROR";
                            break;
                        case 2:
                            str2 = "INVALID_REQUEST";
                            break;
                        case 3:
                            str2 = "NO_FILL";
                            break;
                        case 4:
                            str2 = "APP_ID_MISSING";
                            break;
                        case 5:
                            str2 = "NETWORK_ERROR";
                            break;
                        case 6:
                            str2 = "INVALID_AD_UNIT_ID";
                            break;
                        case 7:
                            str2 = "INVALID_AD_SIZE";
                            break;
                        case 8:
                            str2 = "MEDIATION_SHOW_ERROR";
                            break;
                        case 9:
                            str2 = "NOT_READY";
                            break;
                        case 10:
                            str2 = "AD_REUSED";
                            break;
                        case 11:
                            str2 = "APP_NOT_FOREGROUND";
                            break;
                        case 12:
                            str2 = "INTERNAL_SHOW_ERROR";
                            break;
                        case 13:
                            str2 = "MEDIATION_NO_FILL";
                            break;
                        case 14:
                            str2 = "REQUEST_ID_MISMATCH";
                            break;
                        case 15:
                            str2 = "INVALID_AD_STRING";
                            break;
                        case 16:
                            str2 = "AD_INSPECTOR_INTERNAL_ERROR";
                            break;
                        case 17:
                            str2 = "AD_INSPECTOR_FAILED_TO_LOAD";
                            break;
                        case 18:
                            str2 = "AD_INSPECTOR_NOT_IN_TEST_MODE";
                            break;
                        default:
                            str2 = "AD_INSPECTOR_ALREADY_OPEN";
                            break;
                    }
                    throw new AssertionError("Unknown SdkError: ".concat(str2));
            }
        }
        throw null;
    }

    public static final ResolveInfo H(Intent intent, ArrayList arrayList, Context context) {
        ResolveInfo resolveInfo = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 65536);
            if (queryIntentActivities != null && resolveActivity != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= queryIntentActivities.size()) {
                        break;
                    }
                    if (resolveActivity.activityInfo.name.equals(queryIntentActivities.get(i6).activityInfo.name)) {
                        resolveInfo = resolveActivity;
                        break;
                    }
                    i6++;
                }
            }
            arrayList.addAll(queryIntentActivities);
            return resolveInfo;
        } catch (Throwable th) {
            A1.r.f67A.g.i("OpenSystemBrowserHandler.getDefaultBrowserResolverForIntent", th);
            return resolveInfo;
        }
    }

    public static T0 I(int i6, String str, C0660fo c0660fo) {
        int p5 = c0660fo.p();
        if (c0660fo.p() == 1684108385 && p5 >= 22) {
            c0660fo.j(10);
            int y5 = c0660fo.y();
            if (y5 > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(y5);
                String sb2 = sb.toString();
                int y6 = c0660fo.y();
                if (y6 > 0) {
                    sb2 = sb2 + "/" + y6;
                }
                return new T0(str, null, AbstractC1191ru.o(sb2));
            }
        }
        AbstractC0821jb.x("Failed to parse index/count attribute: ".concat(AbstractC1024o1.i(i6)));
        return null;
    }

    public static C1114q3 J(int i6, B b2, C0660fo c0660fo) {
        C1114q3 a6 = C1114q3.a(b2, c0660fo);
        while (true) {
            int i7 = a6.f13750a;
            if (i7 != i6) {
                AbstractC1854a.t("Ignoring unknown WAV chunk: ", i7);
                long j6 = a6.f13751b;
                long j7 = 8 + j6;
                if ((1 & j6) != 0) {
                    j7 = 9 + j6;
                }
                if (j7 <= 2147483647L) {
                    b2.h((int) j7);
                    a6 = C1114q3.a(b2, c0660fo);
                } else {
                    throw C1303ua.b("Chunk is too large (~2GB+) to skip; id: " + i7);
                }
            } else {
                return a6;
            }
        }
    }

    public static String K(Context context, String str) {
        A1.r rVar = A1.r.f67A;
        String c6 = rVar.f88w.c(context);
        String b2 = rVar.f88w.b(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(c6)) {
            str = f(str, "gmp_app_id", c6).toString();
        }
        if (!str.contains("fbs_aiid") && !TextUtils.isEmpty(b2)) {
            return f(str, "fbs_aiid", b2).toString();
        }
        return str;
    }

    public static void L(C0542d0 c0542d0) {
        c0542d0.t(3);
        c0542d0.t(8);
        boolean v5 = c0542d0.v();
        boolean v6 = c0542d0.v();
        if (v5) {
            c0542d0.t(5);
        }
        if (v6) {
            c0542d0.t(6);
        }
    }

    public static void M(boolean z5) {
        if (z5) {
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static final void N(byte[] bArr, String str, V0.b bVar) {
        StringBuilder sb = new StringBuilder("os.arch:");
        sb.append(System.getProperty("os.arch"));
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            sb.append("dbg:");
            sb.append(str);
            sb.append(";");
        }
        bVar.k(4007, 0L, null, null, sb.toString());
    }

    public static T0 O(int i6, String str, C0660fo c0660fo) {
        int p5 = c0660fo.p();
        if (c0660fo.p() == 1684108385) {
            c0660fo.j(8);
            return new T0(str, null, AbstractC1191ru.o(c0660fo.H(p5 - 16)));
        }
        AbstractC0821jb.x("Failed to parse text attribute: ".concat(AbstractC1024o1.i(i6)));
        return null;
    }

    public static ArrayList P(byte[] bArr) {
        long j6 = ((bArr[11] & 255) << 8) | (bArr[10] & 255);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((j6 * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static void Q(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putInt("init_without_write", 0).putInt("crash_without_write", 0).commit();
    }

    public static void R(C0542d0 c0542d0) {
        int i6;
        int f6;
        int f7 = c0542d0.f(2);
        int i7 = 6;
        if (f7 == 0) {
            c0542d0.t(6);
            return;
        }
        int i8 = 5;
        int y5 = y(c0542d0, 5, 8, 16) + 1;
        if (f7 == 1) {
            c0542d0.t(y5 * 7);
            return;
        }
        if (f7 == 2) {
            boolean v5 = c0542d0.v();
            if (true != v5) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            if (true == v5) {
                i8 = 7;
            }
            if (true == v5) {
                i7 = 8;
            }
            int i9 = 0;
            while (i9 < y5) {
                if (c0542d0.v()) {
                    c0542d0.t(7);
                    f6 = 0;
                } else {
                    if (c0542d0.f(2) == 3 && c0542d0.f(i8) * i6 != 0) {
                        c0542d0.s();
                    }
                    f6 = c0542d0.f(i7) * i6;
                    if (f6 != 0 && f6 != 180) {
                        c0542d0.s();
                    }
                    c0542d0.s();
                }
                if (f6 != 0 && f6 != 180 && c0542d0.v()) {
                    i9++;
                }
                i9++;
            }
        }
    }

    public static void S(String str, boolean z5) {
        if (z5) {
        } else {
            throw new IllegalArgumentException(str);
        }
    }

    public static int T(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences != null) {
            try {
                return sharedPreferences.getInt(str, 0);
            } catch (ClassCastException unused) {
                return 0;
            }
        }
        return 0;
    }

    public static Pair U(RandomAccessFile randomAccessFile, int i6) {
        int i7;
        long length = randomAccessFile.length();
        if (length >= 22) {
            ByteBuffer allocate = ByteBuffer.allocate(((int) Math.min(i6, (-22) + length)) + 22);
            allocate.order(ByteOrder.LITTLE_ENDIAN);
            long capacity = length - allocate.capacity();
            randomAccessFile.seek(capacity);
            randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
            a0(allocate);
            int capacity2 = allocate.capacity();
            if (capacity2 >= 22) {
                int i8 = capacity2 - 22;
                int min = Math.min(i8, 65535);
                for (int i9 = 0; i9 < min; i9++) {
                    i7 = i8 - i9;
                    if (allocate.getInt(i7) == 101010256 && ((char) allocate.getShort(i7 + 20)) == i9) {
                        break;
                    }
                }
            }
            i7 = -1;
            if (i7 != -1) {
                allocate.position(i7);
                ByteBuffer slice = allocate.slice();
                slice.order(ByteOrder.LITTLE_ENDIAN);
                return Pair.create(slice, Long.valueOf(capacity + i7));
            }
            return null;
        }
        return null;
    }

    public static void V(Bundle bundle, String str, String str2, boolean z5) {
        if (z5 && str2 != null) {
            bundle.putString(str, str2);
        }
    }

    public static void W(boolean z5) {
        if (z5) {
        } else {
            throw new IllegalStateException();
        }
    }

    public static long X(byte b2, byte b6) {
        int i6;
        int i7;
        int i8 = b2 & 255;
        int i9 = b2 & 3;
        if (i9 != 0) {
            i6 = 2;
            if (i9 != 1 && i9 != 2) {
                i6 = b6 & 63;
            }
        } else {
            i6 = 1;
        }
        int i10 = i8 >> 3;
        int i11 = i10 & 3;
        if (i10 >= 16) {
            i7 = 2500 << i11;
        } else if (i10 >= 12) {
            i7 = 10000 << (i10 & 1);
        } else if (i11 == 3) {
            i7 = 60000;
        } else {
            i7 = 10000 << i11;
        }
        return i6 * i7;
    }

    public static Cursor Y(SQLiteDatabase sQLiteDatabase, int i6) {
        String[] strArr = {"value"};
        String[] strArr2 = new String[1];
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    strArr2[0] = "completed_requests";
                } else {
                    strArr2[0] = "last_successful_request_time";
                }
            } else {
                strArr2[0] = "total_requests";
            }
        } else {
            strArr2[0] = "failed_requests";
        }
        return sQLiteDatabase.query("offline_signal_statistics", strArr, "statistic_name = ?", strArr2, null, null, null);
    }

    public static void Z(Bundle bundle, String str, boolean z5, boolean z6) {
        if (z6) {
            bundle.putBoolean(str, z5);
        }
    }

    public static int a(int i6) {
        switch (i6) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            default:
                return 0;
        }
    }

    public static void a0(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
        } else {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static int b(int i6, C0660fo c0660fo) {
        switch (i6) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i6 - 2);
            case 6:
                return c0660fo.u() + 1;
            case 7:
                return c0660fo.y() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i6 - 8);
            default:
                return -1;
        }
    }

    public static void b0(SQLiteDatabase sQLiteDatabase, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("statistic_name", str);
        contentValues.put("value", (Integer) 0);
        sQLiteDatabase.insert("offline_signal_statistics", null, contentValues);
    }

    public static int c(SQLiteDatabase sQLiteDatabase, int i6) {
        int i7 = 0;
        if (i6 == 2) {
            return 0;
        }
        Cursor Y5 = Y(sQLiteDatabase, i6);
        if (Y5.getCount() > 0) {
            Y5.moveToNext();
            i7 = Y5.getInt(Y5.getColumnIndexOrThrow("value"));
        }
        Y5.close();
        return i7;
    }

    public static void c0(SQLiteDatabase sQLiteDatabase, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("value", (Integer) 0);
        sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = ?", new String[]{str});
    }

    public static int d(String str) {
        byte[] bytes;
        int i6;
        try {
            bytes = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        int length = bytes.length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i6 = length & (-4);
            if (i8 >= i6) {
                break;
            }
            int i10 = ((bytes[i8] & 255) | ((bytes[i8 + 1] & 255) << 8) | ((bytes[i8 + 2] & 255) << 16) | (bytes[i8 + 3] << 24)) * (-862048943);
            int i11 = i9 ^ (((i10 >>> 17) | (i10 << 15)) * 461845907);
            i9 = (((i11 >>> 19) | (i11 << 13)) * 5) - 430675100;
            i8 += 4;
        }
        int i12 = length & 3;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 == 3) {
                    i7 = (bytes[i6 + 2] & 255) << 16;
                }
                int i13 = i9 ^ length;
                int i14 = (i13 ^ (i13 >>> 16)) * (-2048144789);
                int i15 = (i14 ^ (i14 >>> 13)) * (-1028477387);
                return i15 ^ (i15 >>> 16);
            }
            i7 |= (bytes[i6 + 1] & 255) << 8;
        }
        int i16 = ((bytes[i6] & 255) | i7) * (-862048943);
        i9 ^= ((i16 >>> 17) | (i16 << 15)) * 461845907;
        int i132 = i9 ^ length;
        int i142 = (i132 ^ (i132 >>> 16)) * (-2048144789);
        int i152 = (i142 ^ (i142 >>> 13)) * (-1028477387);
        return i152 ^ (i152 >>> 16);
    }

    public static final Set d0(C1182rl c1182rl, Wv wv) {
        if (((Boolean) X7.f10914a.t()).booleanValue()) {
            return Collections.singleton(new Oi(c1182rl, wv));
        }
        return Collections.EMPTY_SET;
    }

    public static B1.A0 e(Throwable th) {
        if (th instanceof C0790in) {
            C0790in c0790in = (C0790in) th;
            return z(c0790in.f10949k, c0790in.f12539l);
        }
        if (th instanceof Xl) {
            if (th.getMessage() == null) {
                return G(((Xl) th).f10949k, null, null);
            }
            return G(((Xl) th).f10949k, th.getMessage(), null);
        }
        if (th instanceof C0244m) {
            C0244m c0244m = (C0244m) th;
            int i6 = c0244m.f7048k;
            String message = c0244m.getMessage();
            if (message == null) {
                message = "";
            }
            return new B1.A0(i6, message, "com.google.android.gms.ads", null, null);
        }
        return G(1, null, null);
    }

    public static final void e0(WebView webView, String str) {
        if (webView != null && !TextUtils.isEmpty(str)) {
            try {
                webView.evaluateJavascript(str, null);
            } catch (IllegalStateException unused) {
                webView.loadUrl("javascript: ".concat(String.valueOf(str)));
            }
        }
    }

    public static Uri f(String str, String str2, String str3) {
        int indexOf = str.indexOf("&adurl");
        if (indexOf == -1) {
            indexOf = str.indexOf("?adurl");
        }
        if (indexOf != -1) {
            int i6 = indexOf + 1;
            return Uri.parse(str.substring(0, i6) + str2 + "=" + str3 + "&" + str.substring(i6));
        }
        return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
    }

    public static Bundle g(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 == null) {
            return new Bundle();
        }
        return bundle2;
    }

    public static C1376w2 h(C1376w2 c1376w2, String[] strArr, Map map) {
        int length;
        int i6 = 0;
        if (c1376w2 == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (C1376w2) map.get(strArr[0]);
            }
            if (length2 > 1) {
                C1376w2 c1376w22 = new C1376w2();
                while (i6 < length2) {
                    c1376w22.b((C1376w2) map.get(strArr[i6]));
                    i6++;
                }
                return c1376w22;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                c1376w2.b((C1376w2) map.get(strArr[0]));
                return c1376w2;
            }
            if (strArr != null && (length = strArr.length) > 1) {
                while (i6 < length) {
                    c1376w2.b((C1376w2) map.get(strArr[i6]));
                    i6++;
                }
            }
        }
        return c1376w2;
    }

    public static C1115q4 i(Context context, String str, String str2) {
        C1115q4 c1115q4;
        try {
            c1115q4 = (C1115q4) ((LinkedBlockingQueue) new C0031n(context, str, str2).f432o).poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            c1115q4 = null;
        }
        if (c1115q4 == null) {
            return C0031n.t();
        }
        return c1115q4;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, com.google.android.gms.internal.ads.ur] */
    public static InterfaceC1320ur j(Context context, int i6) {
        boolean booleanValue;
        if (RunnableC1540zr.a()) {
            int i7 = i6 - 2;
            if (i7 != 20 && i7 != 21) {
                switch (i7) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        booleanValue = ((Boolean) O7.f9566c.t()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        booleanValue = ((Boolean) O7.f9567d.t()).booleanValue();
                        break;
                    case 5:
                        booleanValue = ((Boolean) O7.f9565b.t()).booleanValue();
                        break;
                }
            } else {
                booleanValue = ((Boolean) O7.e.t()).booleanValue();
            }
            if (booleanValue) {
                return new C1364vr(context, i6);
            }
        }
        return new Object();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.dt, java.lang.Object] */
    public static C0577dt k(r2.l lVar) {
        ?? obj = new Object();
        obj.f11913r = lVar;
        Lv lv = Lv.f9260k;
        Cl cl = new Cl(18, (Object) obj);
        lVar.getClass();
        lVar.f23896b.h(new r2.i(lv, cl));
        lVar.l();
        return obj;
    }

    public static ArrayList l(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new B3((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    public static void m(int i6, int i7) {
        if (i6 >= 0 && i6 < i7) {
        } else {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void n(InterfaceC1722a interfaceC1722a, Throwable th, String str) {
        C0363Sb.b((Context) d2.b.U2(interfaceC1722a)).d(th, str, ((Double) AbstractC0593e8.g.t()).floatValue());
    }

    public static void o(String str, boolean z5) {
        if (z5) {
        } else {
            throw new Exception(str);
        }
    }

    public static void p(AtomicReference atomicReference, Si si) {
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                si.mo1k(obj);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int q(Context context, V0.b bVar) {
        V0.b bVar2;
        char c6;
        int i6;
        int i7;
        FileInputStream fileInputStream;
        byte[] bArr;
        int i8;
        String str;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (!file.exists()) {
            bVar2 = bVar;
            c6 = 0;
            i6 = 1;
            bVar2.k(5017, 0L, null, null, "No lib/");
        } else {
            bVar2 = bVar;
            c6 = 0;
            i6 = 1;
            File[] listFiles = file.listFiles(new C0449av(Pattern.compile(".*\\.so$", 2)));
            if (listFiles != null && listFiles.length != 0) {
                try {
                    fileInputStream = new FileInputStream(listFiles[0]);
                    try {
                        bArr = new byte[20];
                    } finally {
                    }
                } catch (IOException e) {
                    N(null, e.toString(), bVar2);
                }
                if (fileInputStream.read(bArr) == 20) {
                    byte[] bArr2 = {0, 0};
                    if (bArr[5] == 2) {
                        N(bArr, null, bVar2);
                    } else {
                        bArr2[0] = bArr[19];
                        bArr2[1] = bArr[18];
                        short s4 = ByteBuffer.wrap(bArr2).getShort();
                        if (s4 != 3) {
                            if (s4 != 40) {
                                if (s4 != 62) {
                                    if (s4 != 183) {
                                        if (s4 != 243) {
                                            N(bArr, null, bVar2);
                                        } else {
                                            fileInputStream.close();
                                            i7 = 8;
                                        }
                                    } else {
                                        fileInputStream.close();
                                        i7 = 6;
                                    }
                                } else {
                                    fileInputStream.close();
                                    i7 = 7;
                                }
                            } else {
                                fileInputStream.close();
                                i7 = 3;
                            }
                        } else {
                            fileInputStream.close();
                            i7 = 5;
                        }
                        if (i7 == 1000) {
                            HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
                            String property = System.getProperty("os.arch");
                            if (TextUtils.isEmpty(property) || !hashSet.contains(property)) {
                                try {
                                    String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                                    if (strArr != null && strArr.length > 0) {
                                        property = strArr[c6];
                                    }
                                } catch (IllegalAccessException e4) {
                                    bVar2.g(2024, 0L, e4);
                                } catch (NoSuchFieldException e6) {
                                    bVar2.g(2024, 0L, e6);
                                }
                                property = Build.CPU_ABI;
                                if (property == null) {
                                    property = Build.CPU_ABI2;
                                }
                            }
                            if (TextUtils.isEmpty(property)) {
                                N(null, "Empty dev arch", bVar2);
                            } else if (property.equalsIgnoreCase("i686") || property.equalsIgnoreCase("x86")) {
                                i8 = 5;
                            } else if (property.equalsIgnoreCase("x86_64")) {
                                i8 = 7;
                            } else if (property.equalsIgnoreCase("arm64-v8a")) {
                                i8 = 6;
                            } else if (property.equalsIgnoreCase("armeabi-v7a") || property.equalsIgnoreCase("armv71")) {
                                i8 = 3;
                            } else if (property.equalsIgnoreCase("riscv64")) {
                                i8 = 8;
                            } else {
                                N(null, property, bVar2);
                            }
                            i8 = 1;
                        } else {
                            i8 = i7;
                        }
                        if (i8 != i6) {
                            if (i8 != 3) {
                                if (i8 != 5) {
                                    if (i8 != 6) {
                                        if (i8 != 7) {
                                            if (i8 != 8) {
                                                str = "null";
                                            } else {
                                                str = "RISCV64";
                                            }
                                        } else {
                                            str = "X86_64";
                                        }
                                    } else {
                                        str = "ARM64";
                                    }
                                } else {
                                    str = "X86";
                                }
                            } else {
                                str = "ARM7";
                            }
                        } else {
                            str = "UNSUPPORTED";
                        }
                        bVar2.k(5018, 0L, null, null, str);
                        return i8;
                    }
                }
                fileInputStream.close();
                i7 = 1;
                if (i7 == 1000) {
                }
                if (i8 != i6) {
                }
                bVar2.k(5018, 0L, null, null, str);
                return i8;
            }
            bVar2.k(5017, 0L, null, null, "No .so");
        }
        i7 = 1000;
        if (i7 == 1000) {
        }
        if (i8 != i6) {
        }
        bVar2.k(5018, 0L, null, null, str);
        return i8;
    }

    public static int r(C0660fo c0660fo) {
        int p5 = c0660fo.p();
        if (c0660fo.p() == 1684108385) {
            c0660fo.j(8);
            int i6 = p5 - 16;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 4 && (c0660fo.f12171a[c0660fo.f12172b] & 128) == 0) {
                            return c0660fo.x();
                        }
                    } else {
                        return c0660fo.w();
                    }
                } else {
                    return c0660fo.y();
                }
            } else {
                return c0660fo.u();
            }
        }
        AbstractC0821jb.x("Failed to parse data atom to int");
        return -1;
    }

    public static B1.A0 s(Throwable th, C0833jn c0833jn) {
        B1.A0 a02;
        B1.A0 e = e(th);
        int i6 = e.f289k;
        if ((i6 == 3 || i6 == 0) && (a02 = e.f292n) != null && !a02.f291m.equals("com.google.android.gms.ads")) {
            e.f292n = null;
        }
        if (c0833jn != null) {
            e.f293o = new Bh(c0833jn.e, "", c0833jn, c0833jn.f12709d, c0833jn.f12708c);
        }
        return e;
    }

    public static final Intent t(Intent intent, ResolveInfo resolveInfo) {
        Intent intent2 = new Intent(intent);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent2.setClassName(activityInfo.packageName, activityInfo.name);
        return intent2;
    }

    public static InterfaceC1320ur u(Context context, int i6, int i7, B1.V0 v02) {
        boolean matches;
        InterfaceC1320ur j6 = j(context, i6);
        if (j6 instanceof C1364vr) {
            j6.d();
            j6.c(i7);
            j6.a(com.bumptech.glide.d.k0(v02.f358w));
            String str = v02.f361z;
            if (TextUtils.isEmpty(str)) {
                matches = false;
            } else {
                matches = Pattern.matches((String) B1.r.f441d.f444c.a(AbstractC1293u7.S7), str);
            }
            if (matches) {
                j6.a0(str);
            }
        }
        return j6;
    }

    public static void v(WebView webView, String str, Object... objArr) {
        if (webView != null) {
            StringBuilder sb = new StringBuilder(128);
            sb.append("if(window.omidBridge!==undefined){omidBridge.");
            sb.append(str);
            sb.append("(");
            for (Object obj : objArr) {
                if (obj == null) {
                    sb.append("null");
                } else if (obj instanceof String) {
                    String obj2 = obj.toString();
                    if (obj2.startsWith("{")) {
                        sb.append(obj2);
                    } else {
                        sb.append('\"');
                        sb.append(obj2);
                        sb.append('\"');
                    }
                } else {
                    sb.append(obj);
                }
                sb.append(",");
            }
            sb.setLength(sb.length() - 1);
            sb.append(")}");
            String sb2 = sb.toString();
            Handler handler = webView.getHandler();
            if (handler != null && Looper.myLooper() != handler.getLooper()) {
                handler.post(new Ym(10, webView, sb2));
            } else {
                e0(webView, sb2);
            }
        }
    }

    public static void w(Object obj) {
        if (obj != null) {
        } else {
            throw new IllegalStateException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ee, code lost:
    
        if (true != r4) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f0, code lost:
    
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f1, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0100, code lost:
    
        if (true != r4) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] x(String str, boolean z5) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        char[] charArray = str.toCharArray();
        int i6 = 0;
        boolean z6 = false;
        int i7 = 0;
        while (i6 < str.length()) {
            int codePointAt = Character.codePointAt(charArray, i6);
            int charCount = Character.charCount(codePointAt);
            if (Character.isLetter(codePointAt)) {
                Character.UnicodeBlock of = Character.UnicodeBlock.of(codePointAt);
                if (of.equals(Character.UnicodeBlock.BOPOMOFO) || of.equals(Character.UnicodeBlock.BOPOMOFO_EXTENDED) || of.equals(Character.UnicodeBlock.CJK_COMPATIBILITY) || of.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS) || of.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT) || of.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS) || of.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A) || of.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B) || of.equals(Character.UnicodeBlock.ENCLOSED_CJK_LETTERS_AND_MONTHS) || of.equals(Character.UnicodeBlock.HANGUL_JAMO) || of.equals(Character.UnicodeBlock.HANGUL_SYLLABLES) || of.equals(Character.UnicodeBlock.HIRAGANA) || of.equals(Character.UnicodeBlock.KATAKANA) || of.equals(Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS) || ((codePointAt >= 65382 && codePointAt <= 65437) || (codePointAt >= 65441 && codePointAt <= 65500))) {
                    if (z6) {
                        arrayList.add(new String(charArray, i7, i6 - i7));
                    }
                    arrayList.add(new String(charArray, i6, charCount));
                    z6 = false;
                    i6 += charCount;
                }
            }
            if (!Character.isLetterOrDigit(codePointAt) && Character.getType(codePointAt) != 6 && Character.getType(codePointAt) != 8) {
                if (!z5 || Character.charCount(codePointAt) != 1 || Character.toChars(codePointAt)[0] != '\'') {
                    if (z6) {
                        arrayList.add(new String(charArray, i7, i6 - i7));
                    }
                    z6 = false;
                }
            }
            i6 += charCount;
        }
        if (z6) {
            arrayList.add(new String(charArray, i7, i6 - i7));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static int y(C0542d0 c0542d0, int i6, int i7, int i8) {
        boolean z5;
        if (Math.max(Math.max(i6, i7), i8) <= 31) {
            z5 = true;
        } else {
            z5 = false;
        }
        M(z5);
        int i9 = (1 << i6) - 1;
        int i10 = (1 << i7) - 1;
        Ct.b(Ct.b(i9, i10), 1 << i8);
        if (c0542d0.a() >= i6) {
            int f6 = c0542d0.f(i6);
            if (f6 == i9) {
                if (c0542d0.a() >= i7) {
                    int f7 = c0542d0.f(i7);
                    f6 += f7;
                    if (f7 == i10) {
                        if (c0542d0.a() >= i8) {
                            return c0542d0.f(i8) + f6;
                        }
                    }
                }
            }
            return f6;
        }
        return -1;
    }

    public static B1.A0 z(int i6, B1.A0 a02) {
        if (i6 != 0) {
            if (i6 == 8) {
                if (((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.t7)).intValue() <= 0) {
                    i6 = 8;
                } else {
                    return a02;
                }
            }
            return G(i6, null, a02);
        }
        throw null;
    }
}
