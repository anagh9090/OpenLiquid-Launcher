package e2;

import I2.F;
import J0.n;
import W1.w;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import d2.InterfaceC1722a;
import dalvik.system.PathClassLoader;
import i2.AbstractC1825b;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class d {
    public static Boolean e = null;

    /* renamed from: f, reason: collision with root package name */
    public static String f21282f = null;
    public static boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public static int f21283h = -1;

    /* renamed from: i, reason: collision with root package name */
    public static Boolean f21284i;

    /* renamed from: m, reason: collision with root package name */
    public static h f21288m;

    /* renamed from: n, reason: collision with root package name */
    public static i f21289n;

    /* renamed from: a, reason: collision with root package name */
    public final Context f21290a;

    /* renamed from: j, reason: collision with root package name */
    public static final ThreadLocal f21285j = new ThreadLocal();

    /* renamed from: k, reason: collision with root package name */
    public static final J4.b f21286k = new J4.b(14);

    /* renamed from: l, reason: collision with root package name */
    public static final com.bumptech.glide.manager.d f21287l = new com.bumptech.glide.manager.d(7);

    /* renamed from: b, reason: collision with root package name */
    public static final com.bumptech.glide.manager.e f21279b = new com.bumptech.glide.manager.e(7);

    /* renamed from: c, reason: collision with root package name */
    public static final com.bumptech.glide.manager.d f21280c = new com.bumptech.glide.manager.d(8);

    /* renamed from: d, reason: collision with root package name */
    public static final com.bumptech.glide.manager.e f21281d = new com.bumptech.glide.manager.e(8);

    public d(Context context) {
        this.f21290a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> loadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (!w.g(declaredField.get(null), str)) {
                String.valueOf(declaredField.get(null));
                return 0;
            }
            return declaredField2.getInt(null);
        } catch (ClassNotFoundException unused) {
            return 0;
        } catch (Exception e4) {
            "Failed to load module descriptor class: ".concat(String.valueOf(e4.getMessage()));
            return 0;
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [e2.g, java.lang.Object] */
    public static d c(Context context, c cVar, String str) {
        long j6;
        long j7;
        F d6;
        int i6;
        int i7;
        int i8;
        d dVar;
        long j8;
        InterfaceC1722a d32;
        d dVar2;
        i iVar;
        boolean z5;
        InterfaceC1722a d33;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            ThreadLocal threadLocal = f21285j;
            g gVar = (g) threadLocal.get();
            ?? obj = new Object();
            threadLocal.set(obj);
            J4.b bVar = f21286k;
            Long l2 = (Long) bVar.get();
            long longValue = l2.longValue();
            try {
                bVar.set(Long.valueOf(SystemClock.elapsedRealtime()));
                d6 = cVar.d(context, str, f21287l);
                i6 = d6.f1553a;
                j7 = 0;
                try {
                    i7 = d6.f1554b;
                    i8 = d6.f1555c;
                } catch (Throwable th) {
                    th = th;
                    j6 = longValue;
                }
            } catch (Throwable th2) {
                th = th2;
                j6 = longValue;
                j7 = 0;
            }
            try {
                if (i8 != 0) {
                    if (i8 == -1) {
                        if (i6 != 0) {
                            i8 = -1;
                        }
                    }
                    if (i8 != 1 || i7 != 0) {
                        if (i8 == -1) {
                            "Selected local version of ".concat(str);
                            dVar = new d(applicationContext);
                            j8 = longValue;
                        } else {
                            try {
                                if (i8 == 1) {
                                    try {
                                        try {
                                            try {
                                                synchronized (d.class) {
                                                    try {
                                                        if (g(context)) {
                                                            Boolean bool = e;
                                                            if (bool != null) {
                                                                if (bool.booleanValue()) {
                                                                    synchronized (d.class) {
                                                                        try {
                                                                            iVar = f21289n;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            while (true) {
                                                                                try {
                                                                                    break;
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                }
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    if (iVar != null) {
                                                                        g gVar2 = (g) threadLocal.get();
                                                                        if (gVar2 != null && gVar2.f21297a != null) {
                                                                            Context applicationContext2 = context.getApplicationContext();
                                                                            Cursor cursor = gVar2.f21297a;
                                                                            new d2.b(null);
                                                                            try {
                                                                                synchronized (d.class) {
                                                                                    try {
                                                                                        j8 = longValue;
                                                                                        if (f21283h >= 2) {
                                                                                            z5 = true;
                                                                                        } else {
                                                                                            z5 = false;
                                                                                        }
                                                                                        if (z5) {
                                                                                            d33 = iVar.w3(new d2.b(applicationContext2), str, i7, new d2.b(cursor));
                                                                                        } else {
                                                                                            d33 = iVar.d3(new d2.b(applicationContext2), str, i7, new d2.b(cursor));
                                                                                        }
                                                                                        Context context2 = (Context) d2.b.U2(d33);
                                                                                        if (context2 != null) {
                                                                                            dVar2 = new d(context2);
                                                                                        } else {
                                                                                            throw new Exception("Failed to get module context");
                                                                                        }
                                                                                    } catch (Throwable th5) {
                                                                                        th = th5;
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                            }
                                                                        } else {
                                                                            throw new Exception("No result cursor");
                                                                        }
                                                                    } else {
                                                                        throw new Exception("DynamiteLoaderV2 was not cached.");
                                                                    }
                                                                } else {
                                                                    j8 = longValue;
                                                                    h h6 = h(context);
                                                                    if (h6 != null) {
                                                                        Parcel O5 = h6.O(h6.Q(), 6);
                                                                        int readInt = O5.readInt();
                                                                        O5.recycle();
                                                                        if (readInt >= 3) {
                                                                            g gVar3 = (g) threadLocal.get();
                                                                            if (gVar3 != null) {
                                                                                d32 = h6.w3(new d2.b(context), str, i7, new d2.b(gVar3.f21297a));
                                                                            } else {
                                                                                throw new Exception("No cached result cursor holder");
                                                                            }
                                                                        } else if (readInt == 2) {
                                                                            d32 = h6.F3(new d2.b(context), str, i7);
                                                                        } else {
                                                                            d32 = h6.d3(new d2.b(context), str, i7);
                                                                        }
                                                                        Object U22 = d2.b.U2(d32);
                                                                        if (U22 != null) {
                                                                            dVar2 = new d((Context) U22);
                                                                        } else {
                                                                            throw new Exception("Failed to load remote module.");
                                                                        }
                                                                    } else {
                                                                        throw new Exception("Failed to create IDynamiteLoader.");
                                                                    }
                                                                }
                                                                dVar = dVar2;
                                                            } else {
                                                                throw new Exception("Failed to determine which loading route to use.");
                                                            }
                                                        } else {
                                                            throw new Exception("Remote loading disabled");
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                            }
                                        } catch (RemoteException e4) {
                                            e = e4;
                                            throw new Exception("Failed to load remote module.", e);
                                        } catch (C1731a e6) {
                                            throw e6;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            throw new Exception("Failed to load remote module.", th);
                                        }
                                    } catch (RemoteException e7) {
                                        e = e7;
                                        throw new Exception("Failed to load remote module.", e);
                                    } catch (C1731a e8) {
                                        throw e8;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        throw new Exception("Failed to load remote module.", th);
                                    }
                                } else {
                                    throw new Exception("VersionPolicy returned invalid code:" + i8);
                                }
                            } catch (C1731a e9) {
                                e9.getMessage();
                                int i9 = d6.f1553a;
                                if (i9 != 0 && cVar.d(context, str, new n(i9, 10)).f1555c == -1) {
                                    "Selected local version of ".concat(str);
                                    dVar = new d(applicationContext);
                                } else {
                                    throw new Exception("Remote load failed. No local fallback found.", e9);
                                }
                            }
                        }
                        if (j8 == 0) {
                            f21286k.remove();
                        } else {
                            f21286k.set(l2);
                        }
                        Cursor cursor2 = obj.f21297a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        f21285j.set(gVar);
                        return dVar;
                    }
                }
                throw new Exception("No acceptable module " + str + " found. Local version is " + d6.f1553a + " and remote version is " + d6.f1554b + ".");
            } catch (Throwable th11) {
                th = th11;
                if (j6 == j7) {
                    f21286k.remove();
                } else {
                    f21286k.set(l2);
                }
                Cursor cursor3 = obj.f21297a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                f21285j.set(gVar);
                throw th;
            }
        }
        throw new Exception("null application Context");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0160, code lost:
    
        if (r2 != false) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c8 A[Catch: all -> 0x00d4, TryCatch #10 {all -> 0x00d4, blocks: (B:3:0x0002, B:9:0x00c9, B:77:0x00cf, B:11:0x00dc, B:42:0x0166, B:26:0x0175, B:60:0x01c8, B:61:0x01cb, B:54:0x01c1, B:81:0x00d8, B:139:0x01cd, B:5:0x0003, B:84:0x000a, B:85:0x0026, B:92:0x00c6, B:97:0x004a, B:114:0x00a0, B:122:0x00a3, B:133:0x00bb, B:8:0x00c8, B:136:0x00c1), top: B:2:0x0002, inners: #7, #14 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(Context context, String str, boolean z5) {
        Field declaredField;
        Throwable th;
        RemoteException e4;
        int readInt;
        Cursor cursor;
        try {
            synchronized (d.class) {
                Boolean bool = e;
                boolean z6 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e6) {
                        e6.toString();
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                f(classLoader);
                            } catch (C1731a unused) {
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!g(context)) {
                                return 0;
                            }
                            if (!g) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int e7 = e(context, str, z5, true);
                                        String str2 = f21282f;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader P5 = e.P();
                                            if (P5 == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    D1.i.c();
                                                    String str3 = f21282f;
                                                    w.e(str3);
                                                    P5 = D1.i.b(ClassLoader.getSystemClassLoader(), str3);
                                                } else {
                                                    String str4 = f21282f;
                                                    w.e(str4);
                                                    P5 = new PathClassLoader(str4, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            f(P5);
                                            declaredField.set(null, P5);
                                            e = bool2;
                                            return e7;
                                        }
                                        return e7;
                                    } catch (C1731a unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        }
                        e = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return e(context, str, z5, false);
                    } catch (C1731a e8) {
                        e8.getMessage();
                        return 0;
                    }
                }
                h h6 = h(context);
                if (h6 == null) {
                    return 0;
                }
                try {
                    Parcel O5 = h6.O(h6.Q(), 6);
                    int readInt2 = O5.readInt();
                    O5.recycle();
                    if (readInt2 >= 3) {
                        ThreadLocal threadLocal = f21285j;
                        g gVar = (g) threadLocal.get();
                        if (gVar != null && (cursor = gVar.f21297a) != null) {
                            return cursor.getInt(0);
                        }
                        d2.b bVar = new d2.b(context);
                        long longValue = ((Long) f21286k.get()).longValue();
                        Parcel Q5 = h6.Q();
                        AbstractC1825b.c(Q5, bVar);
                        Q5.writeString(str);
                        Q5.writeInt(z5 ? 1 : 0);
                        Q5.writeLong(longValue);
                        Cursor cursor3 = (Cursor) d2.b.U2(AbstractC1854a.k(h6.O(Q5, 7)));
                        if (cursor3 != null) {
                            try {
                                if (cursor3.moveToFirst()) {
                                    readInt = cursor3.getInt(0);
                                    if (readInt > 0) {
                                        g gVar2 = (g) threadLocal.get();
                                        if (gVar2 != null && gVar2.f21297a == null) {
                                            gVar2.f21297a = cursor3;
                                        } else {
                                            z6 = false;
                                        }
                                    }
                                    cursor2 = cursor3;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                }
                            } catch (RemoteException e9) {
                                e4 = e9;
                                cursor2 = cursor3;
                                try {
                                    e4.getMessage();
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                }
                                throw th;
                            }
                        }
                        if (cursor3 == null) {
                            return 0;
                        }
                        cursor3.close();
                        return 0;
                    }
                    if (readInt2 == 2) {
                        d2.b bVar2 = new d2.b(context);
                        Parcel Q6 = h6.Q();
                        AbstractC1825b.c(Q6, bVar2);
                        Q6.writeString(str);
                        Q6.writeInt(z5 ? 1 : 0);
                        Parcel O6 = h6.O(Q6, 5);
                        readInt = O6.readInt();
                        O6.recycle();
                    } else {
                        d2.b bVar3 = new d2.b(context);
                        Parcel Q7 = h6.Q();
                        AbstractC1825b.c(Q7, bVar3);
                        Q7.writeString(str);
                        Q7.writeInt(z5 ? 1 : 0);
                        Parcel O7 = h6.O(Q7, 3);
                        readInt = O7.readInt();
                        O7.recycle();
                    }
                    return readInt;
                } catch (RemoteException e10) {
                    e4 = e10;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            try {
                w.e(context);
            } catch (Exception unused3) {
            }
            throw th5;
        }
    }

    public static int e(Context context, String str, boolean z5, boolean z6) {
        Throwable th;
        Exception exc;
        boolean z7;
        Cursor cursor = null;
        try {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                long longValue = ((Long) f21286k.get()).longValue();
                String str2 = "api_force_staging";
                boolean z8 = true;
                if (true != z5) {
                    str2 = "api";
                }
                Cursor query = contentResolver.query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(str2).appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(longValue)).build(), null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            boolean z9 = false;
                            int i6 = query.getInt(0);
                            if (i6 > 0) {
                                synchronized (d.class) {
                                    try {
                                        f21282f = query.getString(2);
                                        int columnIndex = query.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f21283h = query.getInt(columnIndex);
                                        }
                                        int columnIndex2 = query.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (query.getInt(columnIndex2) != 0) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            g = z7;
                                        } else {
                                            z7 = false;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                g gVar = (g) f21285j.get();
                                if (gVar != null && gVar.f21297a == null) {
                                    gVar.f21297a = query;
                                } else {
                                    z8 = false;
                                }
                                if (!z8) {
                                    cursor = query;
                                }
                                z9 = z7;
                            } else {
                                cursor = query;
                            }
                            if (z6 && z9) {
                                throw new Exception("forcing fallback to container DynamiteLoader impl");
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i6;
                        }
                    } catch (Exception e4) {
                        exc = e4;
                        if (exc instanceof C1731a) {
                            throw exc;
                        }
                        throw new Exception("V2 version check failed: " + exc.getMessage(), exc);
                    } catch (Throwable th3) {
                        cursor = query;
                        th = th3;
                        if (cursor != null) {
                            cursor.close();
                            throw th;
                        }
                        throw th;
                    }
                }
                throw new Exception("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e6) {
                exc = e6;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.gms.internal.ads.w5] */
    public static void f(ClassLoader classLoader) {
        try {
            i iVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof i) {
                    iVar = (i) queryLocalInterface;
                } else {
                    try {
                        iVar = new AbstractC1379w5(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 2);
                    } catch (IllegalAccessException e4) {
                        e = e4;
                        throw new Exception("Failed to instantiate dynamite loader", e);
                    } catch (InstantiationException e6) {
                        e = e6;
                        throw new Exception("Failed to instantiate dynamite loader", e);
                    } catch (NoSuchMethodException e7) {
                        e = e7;
                        throw new Exception("Failed to instantiate dynamite loader", e);
                    } catch (InvocationTargetException e8) {
                        e = e8;
                        throw new Exception("Failed to instantiate dynamite loader", e);
                    }
                }
            }
            f21289n = iVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e9) {
            e = e9;
        }
    }

    public static boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f21284i)) {
            return true;
        }
        boolean z5 = false;
        if (f21284i == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (T1.f.f3189b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z5 = true;
            }
            f21284i = Boolean.valueOf(z5);
            if (z5 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                g = true;
            }
        }
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h h(Context context) {
        h hVar;
        synchronized (d.class) {
            h hVar2 = f21288m;
            if (hVar2 != null) {
                return hVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    hVar = 0;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    if (queryLocalInterface instanceof h) {
                        hVar = (h) queryLocalInterface;
                    } else {
                        hVar = new AbstractC1379w5(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 2);
                    }
                }
                if (hVar != 0) {
                    f21288m = hVar;
                    return hVar;
                }
            } catch (Exception e4) {
                e4.getMessage();
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.f21290a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e4) {
            throw new Exception("Failed to instantiate module class: ".concat(str), e4);
        }
    }
}
