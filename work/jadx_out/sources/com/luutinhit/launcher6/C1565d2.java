package com.luutinhit.launcher6;

import android.app.backup.BackupDataInputStream;
import android.app.backup.BackupDataOutput;
import android.app.backup.BackupHelper;
import android.app.backup.BackupManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Base64;
import f3.AbstractC1743d;
import f3.C1742c;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.zip.CRC32;
import k3.C1867a;
import k3.C1868b;
import k3.C1869c;
import s3.C2116e;

/* renamed from: com.luutinhit.launcher6.d2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1565d2 implements BackupHelper {

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f17993r = {"_id", "modified", "intent", "appWidgetProvider", "appWidgetId", "cellX", "cellY", "container", "icon", "iconPackage", "iconResource", "iconType", "itemType", "screen", "spanX", "spanY", "title", "profileId", "rank"};

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f17994s = {"_id", "modified", "screenRank"};

    /* renamed from: a, reason: collision with root package name */
    public final LauncherBackupAgentHelper f17995a;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public BackupManager f17999f;

    /* renamed from: h, reason: collision with root package name */
    public long f18000h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f18001i;

    /* renamed from: j, reason: collision with root package name */
    public X0 f18002j;

    /* renamed from: k, reason: collision with root package name */
    public C1868b f18003k;

    /* renamed from: l, reason: collision with root package name */
    public C1576g1 f18004l;

    /* renamed from: m, reason: collision with root package name */
    public C1868b f18005m;
    public byte[] g = new byte[512];

    /* renamed from: n, reason: collision with root package name */
    public final HashSet f18006n = new HashSet();

    /* renamed from: p, reason: collision with root package name */
    public int f18008p = 1;

    /* renamed from: q, reason: collision with root package name */
    public int f18009q = 0;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f17996b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f17997c = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public boolean f18007o = true;

    /* renamed from: d, reason: collision with root package name */
    public final J0[] f17998d = new J0[7];

    public C1565d2(LauncherBackupAgentHelper launcherBackupAgentHelper) {
        this.f17995a = launcherBackupAgentHelper;
        this.e = com.luutinhit.launcher6.compat.r.e(launcherBackupAgentHelper).f(com.luutinhit.launcher6.compat.q.b());
    }

    public static k3.e d(String str) {
        byte[] decode;
        try {
            decode = Base64.decode(str, 0);
        } catch (C1742c | IllegalArgumentException e) {
            e = e;
        }
        try {
            k3.e eVar = new k3.e();
            AbstractC1743d.c(eVar, decode, decode.length);
            if (eVar.e == g(eVar)) {
                return eVar;
            }
            throw new IOException("invalid key read from stream" + str);
        } catch (IllegalArgumentException e4) {
            e = e4;
            throw new IOException(e);
        }
    }

    public static long g(k3.e eVar) {
        CRC32 crc32 = new CRC32();
        crc32.update(eVar.f22083b);
        crc32.update((int) (eVar.f22085d & 65535));
        crc32.update((int) ((eVar.f22085d >> 32) & 65535));
        if (!TextUtils.isEmpty(eVar.f22084c)) {
            crc32.update(eVar.f22084c.getBytes());
        }
        return crc32.getValue();
    }

    public static C1868b k(C1576g1 c1576g1) {
        C1868b c1868b = new C1868b();
        c1868b.f22056b = c1576g1.f18279c;
        c1868b.f22057c = c1576g1.f18280d;
        c1868b.f22058d = c1576g1.f18285k;
        c1868b.e = c1576g1.f18286l;
        return c1868b;
    }

    public static String m(k3.e eVar) {
        return Base64.encodeToString(AbstractC1743d.d(eVar), 2);
    }

    public static k3.f o(Bitmap bitmap, int i6) {
        k3.f fVar = new k3.f();
        fVar.f22086b = i6;
        fVar.f22087c = f3.s(bitmap);
        return fVar;
    }

    public static byte[] q(int i6, byte[] bArr) {
        C1867a c1867a = new C1867a();
        AbstractC1743d.c(c1867a, bArr, i6);
        CRC32 crc32 = new CRC32();
        crc32.update(c1867a.f22054b);
        if (c1867a.f22055c == crc32.getValue()) {
            return c1867a.f22054b;
        }
        throw new IOException("checksum does not match");
    }

    public static byte[] v(AbstractC1743d abstractC1743d) {
        C1867a c1867a = new C1867a();
        c1867a.f22054b = AbstractC1743d.d(abstractC1743d);
        CRC32 crc32 = new CRC32();
        crc32.update(c1867a.f22054b);
        c1867a.f22055c = crc32.getValue();
        return AbstractC1743d.d(c1867a);
    }

    public final void a(k3.d dVar) {
        this.f18000h = dVar.f22078c;
        HashSet hashSet = this.f17996b;
        hashSet.clear();
        k3.e[] eVarArr = dVar.f22080f;
        if (eVarArr != null) {
            for (k3.e eVar : eVarArr) {
                hashSet.add(m(eVar));
            }
        }
        this.f18008p = dVar.g;
    }

    public final void b(BackupDataOutput backupDataOutput) {
        Cursor query = this.f17995a.getContentResolver().query(AbstractC1677z2.f19645a, f17993r, j(), null, null);
        try {
            query.moveToPosition(-1);
            while (query.moveToNext()) {
                long j6 = query.getLong(0);
                long j7 = query.getLong(1);
                k3.e eVar = new k3.e();
                eVar.f22083b = 1;
                eVar.f22085d = j6;
                eVar.e = g(eVar);
                this.f17997c.add(eVar);
                if (this.f17996b.contains(Base64.encodeToString(AbstractC1743d.d(eVar), 2)) && j7 < this.f18000h && this.f18008p >= 4) {
                }
                w(Base64.encodeToString(AbstractC1743d.d(eVar), 2), n(query), backupDataOutput);
            }
            query.close();
        } catch (Throwable th) {
            query.close();
            throw th;
        }
    }

    public final void c(BackupDataOutput backupDataOutput) {
        k3.e eVar;
        String str;
        boolean z5;
        LauncherBackupAgentHelper launcherBackupAgentHelper = this.f17995a;
        ContentResolver contentResolver = launcherBackupAgentHelper.getContentResolver();
        int i6 = launcherBackupAgentHelper.getResources().getDisplayMetrics().densityDpi;
        com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
        Cursor query = contentResolver.query(AbstractC1677z2.f19645a, f17993r, "(itemType=0 OR itemType=1) AND " + j(), null, null);
        try {
            query.moveToPosition(-1);
            int i7 = 0;
            while (query.moveToNext()) {
                query.getLong(0);
                try {
                    Intent parseUri = Intent.parseUri(query.getString(2), 0);
                    ComponentName component = parseUri.getComponent();
                    if (component != null) {
                        String flattenToShortString = component.flattenToShortString();
                        eVar = new k3.e();
                        eVar.f22083b = 3;
                        eVar.f22084c = flattenToShortString;
                        eVar.e = g(eVar);
                        str = Base64.encodeToString(AbstractC1743d.d(eVar), 2);
                    } else {
                        eVar = null;
                        str = null;
                    }
                    boolean contains = this.f17996b.contains(str);
                    ArrayList arrayList = this.f17997c;
                    if (contains) {
                        arrayList.add(eVar);
                    } else if (str != null) {
                        if (i7 < 10) {
                            Bitmap t5 = this.f18002j.t(parseUri, b2);
                            if (t5 != null) {
                                if (this.f18002j.g.get(b2) == t5) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (!z5) {
                                    w(m(eVar), o(t5, i6), backupDataOutput);
                                    arrayList.add(eVar);
                                    i7++;
                                }
                            }
                        } else {
                            h();
                        }
                    }
                } catch (IOException | URISyntaxException unused) {
                }
            }
            query.close();
        } catch (Throwable th) {
            query.close();
            throw th;
        }
    }

    public final void e(BackupDataOutput backupDataOutput) {
        Cursor query = this.f17995a.getContentResolver().query(B2.f16490a, f17994s, null, null, null);
        try {
            query.moveToPosition(-1);
            while (query.moveToNext()) {
                long j6 = query.getLong(0);
                long j7 = query.getLong(1);
                k3.e eVar = new k3.e();
                eVar.f22083b = 2;
                eVar.f22085d = j6;
                eVar.e = g(eVar);
                this.f17997c.add(eVar);
                if (this.f17996b.contains(Base64.encodeToString(AbstractC1743d.d(eVar), 2)) && j7 < this.f18000h) {
                }
                k3.g gVar = new k3.g();
                gVar.f22088b = query.getLong(0);
                gVar.f22089c = query.getInt(2);
                w(Base64.encodeToString(AbstractC1743d.d(eVar), 2), gVar, backupDataOutput);
            }
            query.close();
        } catch (Throwable th) {
            query.close();
            throw th;
        }
    }

    public final void f(BackupDataOutput backupDataOutput) {
        k3.e eVar;
        String str;
        LauncherBackupAgentHelper launcherBackupAgentHelper = this.f17995a;
        ContentResolver contentResolver = launcherBackupAgentHelper.getContentResolver();
        int i6 = launcherBackupAgentHelper.getResources().getDisplayMetrics().densityDpi;
        Cursor query = contentResolver.query(AbstractC1677z2.f19645a, f17993r, "itemType=4 AND " + j(), null, null);
        com.luutinhit.launcher6.compat.c f6 = com.luutinhit.launcher6.compat.c.f(launcherBackupAgentHelper);
        if (query != null) {
            try {
                query.moveToPosition(-1);
                int i7 = 0;
                while (query.moveToNext()) {
                    query.getLong(0);
                    String string = query.getString(3);
                    if (ComponentName.unflattenFromString(string) != null) {
                        eVar = new k3.e();
                        eVar.f22083b = 4;
                        eVar.f22084c = string;
                        eVar.e = g(eVar);
                        str = Base64.encodeToString(AbstractC1743d.d(eVar), 2);
                    } else {
                        eVar = null;
                        str = null;
                    }
                    boolean contains = this.f17996b.contains(str);
                    ArrayList arrayList = this.f17997c;
                    if (contains && this.f18008p >= 3) {
                        arrayList.add(eVar);
                    } else if (str != null) {
                        if (i7 < 5) {
                            C1561c2 g = f6.g(query.getInt(4));
                            if (g != null) {
                                w(m(eVar), p(i6, g), backupDataOutput);
                                arrayList.add(eVar);
                                i7++;
                            }
                        } else {
                            h();
                        }
                    }
                }
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        if (query != null) {
            query.close();
        }
    }

    public final void h() {
        if (this.f17999f == null) {
            this.f17999f = new BackupManager(this.f17995a);
        }
        this.f17999f.dataChanged();
    }

    public final k3.d i() {
        k3.d dVar = new k3.d();
        dVar.f22078c = this.f18000h;
        int i6 = 0;
        dVar.f22080f = (k3.e[]) this.f17997c.toArray(new k3.e[0]);
        LauncherBackupAgentHelper launcherBackupAgentHelper = this.f17995a;
        try {
            i6 = launcherBackupAgentHelper.getPackageManager().getPackageInfo(launcherBackupAgentHelper.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        dVar.f22077b = i6;
        dVar.g = 4;
        dVar.f22081h = this.f18003k;
        return dVar;
    }

    public final String j() {
        return "profileId=" + com.luutinhit.launcher6.compat.r.e(this.f17995a).f(com.luutinhit.launcher6.compat.q.b());
    }

    public final boolean l(k3.d dVar) {
        boolean z5;
        C1868b c1868b = this.f18003k;
        C1868b c1868b2 = dVar.f22081h;
        if (c1868b2 != null) {
            float f6 = c1868b2.f22057c;
            if (f6 != 0.0f) {
                int i6 = c1868b.e;
                float f7 = i6;
                float f8 = c1868b2.f22058d;
                if (f7 >= f8) {
                    this.f18009q = 0;
                    z5 = true;
                } else {
                    z5 = false;
                }
                int i7 = c1868b2.e;
                if (i6 >= i7 && c1868b.f22058d - f7 >= f8 - i7) {
                    this.f18009q = i6 - i7;
                    z5 = true;
                }
                if (z5) {
                    if (c1868b.f22057c < f6 || c1868b.f22056b < c1868b2.f22056b) {
                        if (C2116e.f24041q) {
                            C1868b k5 = k(this.f18004l);
                            this.f18005m = k5;
                            k5.f22057c = c1868b2.f22057c;
                            k5.f22056b = c1868b2.f22056b;
                            k5.f22058d = c1868b2.f22058d;
                            k5.e = c1868b2.e;
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1869c n(Cursor cursor) {
        Intent parseUri;
        int i6;
        int i7;
        PackageManager packageManager;
        C1869c c1869c = new C1869c();
        c1869c.f22059b = cursor.getLong(0);
        c1869c.f22062f = cursor.getInt(13);
        c1869c.e = cursor.getInt(7);
        c1869c.g = cursor.getInt(5);
        c1869c.f22063h = cursor.getInt(6);
        c1869c.f22064i = cursor.getInt(14);
        c1869c.f22065j = cursor.getInt(15);
        c1869c.f22071p = cursor.getInt(11);
        c1869c.f22076u = cursor.getInt(18);
        String string = cursor.getString(16);
        if (!TextUtils.isEmpty(string)) {
            c1869c.f22061d = string;
        }
        String string2 = cursor.getString(2);
        ActivityInfo activityInfo = null;
        if (!TextUtils.isEmpty(string2)) {
            try {
                parseUri = Intent.parseUri(string2, 0);
                try {
                    parseUri.removeExtra("profile");
                    c1869c.f22069n = parseUri.toUri(0);
                } catch (URISyntaxException unused) {
                }
            } catch (URISyntaxException unused2) {
            }
            i6 = cursor.getInt(12);
            c1869c.f22060c = i6;
            if (i6 != 4) {
                c1869c.f22067l = cursor.getInt(4);
                String string3 = cursor.getString(3);
                if (!TextUtils.isEmpty(string3)) {
                    c1869c.f22068m = string3;
                }
            } else if (i6 == 1) {
                if (c1869c.f22071p == 0) {
                    String string4 = cursor.getString(9);
                    if (!TextUtils.isEmpty(string4)) {
                        c1869c.f22072q = string4;
                    }
                    String string5 = cursor.getString(10);
                    if (!TextUtils.isEmpty(string5)) {
                        c1869c.f22073r = string5;
                    }
                }
                byte[] blob = cursor.getBlob(8);
                if (blob != null && blob.length > 0) {
                    c1869c.f22074s = blob;
                }
            }
            if (c1869c.e == -101 && c1869c.f22069n != null && (((i7 = c1869c.f22060c) == 0 || i7 == 1) && parseUri != null && parseUri.getComponent() != null)) {
                packageManager = this.f17995a.getPackageManager();
                try {
                    activityInfo = packageManager.getActivityInfo(parseUri.getComponent(), 0);
                } catch (PackageManager.NameNotFoundException unused3) {
                }
                if (activityInfo != null) {
                    int i8 = 0;
                    loop0: while (true) {
                        J0[] j0Arr = this.f17998d;
                        if (i8 >= j0Arr.length) {
                            break;
                        }
                        if (j0Arr[i8] == null) {
                            j0Arr[i8] = new J0(this, CommonAppTypeParser.getResourceForItemType(i8));
                        }
                        ArrayList arrayList = (ArrayList) j0Arr[i8].f17070l;
                        int size = arrayList.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayList.get(i9);
                            i9++;
                            Intent intent = (Intent) obj;
                            intent.setPackage(activityInfo.packageName);
                            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
                            if (resolveActivity == null || (!resolveActivity.activityInfo.name.equals(activityInfo.name) && !resolveActivity.activityInfo.name.equals(activityInfo.targetActivity))) {
                            }
                        }
                        i8++;
                    }
                    c1869c.f22075t = i8;
                }
            }
            return c1869c;
        }
        parseUri = null;
        i6 = cursor.getInt(12);
        c1869c.f22060c = i6;
        if (i6 != 4) {
        }
        if (c1869c.e == -101) {
            packageManager = this.f17995a.getPackageManager();
            activityInfo = packageManager.getActivityInfo(parseUri.getComponent(), 0);
            if (activityInfo != null) {
            }
        }
        return c1869c;
    }

    public final k3.h p(int i6, C1561c2 c1561c2) {
        boolean z5;
        int i7;
        k3.h hVar = new k3.h();
        hVar.f22090b = ((AppWidgetProviderInfo) c1561c2).provider.flattenToShortString();
        hVar.f22091c = ((AppWidgetProviderInfo) c1561c2).label;
        if (((AppWidgetProviderInfo) c1561c2).configure != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        hVar.f22092d = z5;
        if (((AppWidgetProviderInfo) c1561c2).icon != 0) {
            hVar.e = new k3.f();
            Bitmap i8 = f3.i(this.f18002j.r(((AppWidgetProviderInfo) c1561c2).icon, ((AppWidgetProviderInfo) c1561c2).provider.getPackageName()), this.f17995a);
            hVar.e.f22087c = f3.s(i8);
            hVar.e.f22086b = i6;
        }
        int i9 = ((AppWidgetProviderInfo) c1561c2).resizeMode;
        int i10 = -1;
        if ((i9 & 1) != 0) {
            i7 = c1561c2.f17852n;
        } else {
            i7 = -1;
        }
        if ((i9 & 2) != 0) {
            i10 = c1561c2.f17853o;
        }
        Point point = new Point(i7, i10);
        hVar.g = point.x;
        hVar.f22094h = point.y;
        return hVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:10|11|(7:13|14|15|17|18|19|20)|23|14|15|17|18|19|20) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0039, code lost:
    
        r0.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00fc, code lost:
    
        if (r10 == r0) goto L51;
     */
    @Override // android.app.backup.BackupHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void performBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) {
        int i6;
        int read;
        k3.d dVar = new k3.d();
        boolean z5 = false;
        if (parcelFileDescriptor != null) {
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
            try {
                int available = fileInputStream.available();
                if (available < 1000000) {
                    byte[] bArr = new byte[available];
                    int i7 = 0;
                    while (available > 0) {
                        try {
                            read = fileInputStream.read(bArr, i7, 1);
                        } catch (IOException unused) {
                            bArr = null;
                        }
                        if (read > 0) {
                            available -= read;
                            i7 += read;
                            byte[] q5 = q(i7, bArr);
                            AbstractC1743d.c(dVar, q5, q5.length);
                            available = 0;
                        }
                        available = 0;
                        byte[] q52 = q(i7, bArr);
                        AbstractC1743d.c(dVar, q52, q52.length);
                        available = 0;
                    }
                }
            } catch (IOException unused2) {
            }
        }
        Cursor query = this.f17995a.getContentResolver().query(AbstractC1677z2.f19645a, f17993r, null, null, null);
        if (query != null) {
            query.close();
            if (T1.f17364j != null) {
                if (this.f18003k == null) {
                    T1 b2 = T1.b();
                    C1576g1 c1576g1 = b2.e;
                    this.f18004l = c1576g1;
                    this.f18003k = k(c1576g1);
                    this.f18002j = b2.f17366b;
                }
                this.f17997c.clear();
                a(dVar);
                long currentTimeMillis = System.currentTimeMillis();
                this.f18001i = false;
                try {
                    b(backupDataOutput);
                    e(backupDataOutput);
                    c(backupDataOutput);
                    f(backupDataOutput);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = this.f17997c;
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList.get(i8);
                        i8++;
                        hashSet.add(m((k3.e) obj));
                    }
                    this.f17996b.removeAll(hashSet);
                    Iterator it = this.f17996b.iterator();
                    while (it.hasNext()) {
                        backupDataOutput.writeEntityHeader((String) it.next(), -1);
                        this.f18001i = true;
                    }
                    this.f17996b.clear();
                    if (!this.f18001i) {
                        C1868b c1868b = dVar.f22081h;
                        if (c1868b != null && Arrays.equals(AbstractC1743d.d(c1868b), AbstractC1743d.d(this.f18003k)) && dVar.g == 4) {
                            int i9 = dVar.f22077b;
                            LauncherBackupAgentHelper launcherBackupAgentHelper = this.f17995a;
                            try {
                                i6 = launcherBackupAgentHelper.getPackageManager().getPackageInfo(launcherBackupAgentHelper.getPackageName(), 0).versionCode;
                            } catch (PackageManager.NameNotFoundException unused3) {
                                i6 = 0;
                            }
                        }
                        z5 = true;
                        this.f18001i = z5;
                    }
                    if (this.f18001i) {
                        this.f18000h = currentTimeMillis;
                        w("#", i(), backupDataOutput);
                    }
                } catch (IOException unused4) {
                }
                writeNewStateDescription(parcelFileDescriptor2);
                return;
            }
        }
        h();
        try {
            new FileOutputStream(parcelFileDescriptor2.getFileDescriptor()).write(v(dVar));
        } catch (IOException unused5) {
        }
    }

    public final void r(int i6, byte[] bArr) {
        int i7;
        LauncherBackupAgentHelper launcherBackupAgentHelper = this.f17995a;
        ContentResolver contentResolver = launcherBackupAgentHelper.getContentResolver();
        C1869c c1869c = new C1869c();
        byte[] q5 = q(i6, bArr);
        AbstractC1743d.c(c1869c, q5, q5.length);
        if (c1869c.e == -101) {
            c1869c.f22062f += this.f18009q;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Long.valueOf(c1869c.f22059b));
        contentValues.put("screen", Integer.valueOf(c1869c.f22062f));
        contentValues.put("container", Integer.valueOf(c1869c.e));
        contentValues.put("cellX", Integer.valueOf(c1869c.g));
        contentValues.put("cellY", Integer.valueOf(c1869c.f22063h));
        contentValues.put("spanX", Integer.valueOf(c1869c.f22064i));
        contentValues.put("spanY", Integer.valueOf(c1869c.f22065j));
        contentValues.put("rank", Integer.valueOf(c1869c.f22076u));
        if (c1869c.f22060c == 1) {
            contentValues.put("iconType", Integer.valueOf(c1869c.f22071p));
            if (c1869c.f22071p == 0) {
                contentValues.put("iconPackage", c1869c.f22072q);
                contentValues.put("iconResource", c1869c.f22073r);
            }
            contentValues.put("icon", c1869c.f22074s);
        }
        if (!TextUtils.isEmpty(c1869c.f22061d)) {
            contentValues.put("title", c1869c.f22061d);
        } else {
            contentValues.put("title", "");
        }
        if (!TextUtils.isEmpty(c1869c.f22069n)) {
            contentValues.put("intent", c1869c.f22069n);
        }
        contentValues.put("itemType", Integer.valueOf(c1869c.f22060c));
        contentValues.put("profileId", Long.valueOf(com.luutinhit.launcher6.compat.r.e(launcherBackupAgentHelper).f(com.luutinhit.launcher6.compat.q.b())));
        C1868b c1868b = this.f18005m;
        if (c1868b == null) {
            c1868b = this.f18003k;
        }
        int i8 = c1869c.f22060c;
        if (i8 == 4) {
            if (!TextUtils.isEmpty(c1869c.f22068m)) {
                contentValues.put("appWidgetProvider", c1869c.f22068m);
            }
            contentValues.put("appWidgetId", Integer.valueOf(c1869c.f22067l));
            contentValues.put("restored", (Integer) 7);
            if (c1869c.g + c1869c.f22064i > c1868b.f22057c || c1869c.f22063h + c1869c.f22065j > c1868b.f22056b) {
                this.f18007o = false;
                throw new IOException("Widget not in screen bounds, aborting restore");
            }
        } else {
            if (c1869c.e == -101 && c1869c.f22069n != null && ((i8 == 0 || i8 == 1) && (i7 = c1869c.f22075t) != 0 && i7 < 7)) {
                contentValues.put("restored", Integer.valueOf(CommonAppTypeParser.encodeItemTypeToFlag(i7) | 1));
            } else {
                contentValues.put("restored", (Integer) 1);
            }
            if (c1869c.e == -101) {
                int i9 = c1869c.f22062f;
                if (i9 >= c1868b.f22058d || i9 == c1868b.e) {
                    this.f18007o = false;
                    throw new IOException("Item not in hotseat bounds, aborting restore");
                }
            } else if (c1869c.g >= c1868b.f22057c || c1869c.f22063h >= c1868b.f22056b) {
                this.f18007o = false;
                throw new IOException("Item not in desktop bounds, aborting restore");
            }
        }
        contentResolver.insert(AbstractC1677z2.f19645a, contentValues);
    }

    @Override // android.app.backup.BackupHelper
    public final void restoreEntity(BackupDataInputStream backupDataInputStream) {
        if (this.f18007o) {
            if (this.f18003k == null) {
                LauncherBackupAgentHelper launcherBackupAgentHelper = this.f17995a;
                C1576g1 c1576g1 = new C1576g1(launcherBackupAgentHelper);
                this.f18004l = c1576g1;
                this.f18003k = k(c1576g1);
                this.f18002j = new X0(launcherBackupAgentHelper, this.f18004l);
            }
            int size = backupDataInputStream.size();
            if (this.g.length < size) {
                this.g = new byte[size];
            }
            try {
                backupDataInputStream.read(this.g, 0, size);
                String key = backupDataInputStream.getKey();
                boolean equals = "#".equals(key);
                ArrayList arrayList = this.f17997c;
                if (equals) {
                    if (!arrayList.isEmpty()) {
                        m((k3.e) arrayList.get(0));
                        this.f18007o = false;
                        return;
                    }
                    k3.d dVar = new k3.d();
                    byte[] q5 = q(size, this.g);
                    AbstractC1743d.c(dVar, q5, q5.length);
                    a(dVar);
                    this.f18007o = l(dVar);
                    return;
                }
                HashSet hashSet = this.f17996b;
                if (hashSet.isEmpty() || hashSet.contains(key)) {
                    k3.e d6 = d(key);
                    arrayList.add(d6);
                    int i6 = d6.f22083b;
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 != 4) {
                                    arrayList.remove(d6);
                                    return;
                                } else {
                                    u(d6, this.g, size);
                                    return;
                                }
                            }
                            s(d6, this.g, size);
                            return;
                        }
                        t(size, this.g);
                        return;
                    }
                    r(size, this.g);
                }
            } catch (IOException unused) {
            }
        }
    }

    public final void s(k3.e eVar, byte[] bArr, int i6) {
        k3.f fVar = new k3.f();
        byte[] q5 = q(i6, bArr);
        AbstractC1743d.c(fVar, q5, q5.length);
        byte[] bArr2 = fVar.f22087c;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
        if (decodeByteArray == null) {
            return;
        }
        this.f18002j.K(ComponentName.unflattenFromString(eVar.f22084c), decodeByteArray, "", this.e, this.f18004l);
    }

    public final void t(int i6, byte[] bArr) {
        ContentResolver contentResolver = this.f17995a.getContentResolver();
        k3.g gVar = new k3.g();
        byte[] q5 = q(i6, bArr);
        AbstractC1743d.c(gVar, q5, q5.length);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Long.valueOf(gVar.f22088b));
        contentValues.put("screenRank", Integer.valueOf(gVar.f22089c));
        contentResolver.insert(B2.f16490a, contentValues);
    }

    public final void u(k3.e eVar, byte[] bArr, int i6) {
        Bitmap decodeByteArray;
        k3.h hVar = new k3.h();
        byte[] q5 = q(i6, bArr);
        AbstractC1743d.c(hVar, q5, q5.length);
        byte[] bArr2 = hVar.e.f22087c;
        if (bArr2 != null && (decodeByteArray = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length)) != null) {
            X0 x02 = this.f18002j;
            ComponentName unflattenFromString = ComponentName.unflattenFromString(hVar.f22090b);
            int i7 = hVar.e.f22086b;
            x02.K(unflattenFromString, decodeByteArray, hVar.f22091c, this.e, this.f18004l);
        }
        this.f18006n.add(hVar.f22090b + "#" + hVar.g + "," + hVar.f22094h);
    }

    public final void w(String str, AbstractC1743d abstractC1743d, BackupDataOutput backupDataOutput) {
        byte[] v5 = v(abstractC1743d);
        backupDataOutput.writeEntityHeader(str, v5.length);
        backupDataOutput.writeEntityData(v5, v5.length);
        this.f18001i = true;
    }

    @Override // android.app.backup.BackupHelper
    public final void writeNewStateDescription(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            new FileOutputStream(parcelFileDescriptor.getFileDescriptor()).write(v(i()));
        } catch (IOException unused) {
        }
    }
}
