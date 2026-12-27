package y1;

import T1.f;
import T1.g;
import W1.w;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import f2.AbstractC1739a;
import f2.d;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: y1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2250b {

    /* renamed from: a, reason: collision with root package name */
    public T1.a f25117a;

    /* renamed from: b, reason: collision with root package name */
    public d f25118b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f25119c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f25120d = new Object();
    public C2251c e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f25121f;
    public final long g;

    public C2250b(Context context, long j6, boolean z5) {
        Context applicationContext;
        w.e(context);
        if (z5 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f25121f = context;
        this.f25119c = false;
        this.g = j6;
    }

    public static C2249a a(Context context) {
        C2250b c2250b = new C2250b(context, -1L, true);
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c2250b.d(false);
            C2249a f6 = c2250b.f();
            e(f6, SystemClock.elapsedRealtime() - elapsedRealtime, null);
            return f6;
        } finally {
        }
    }

    public static boolean b(Context context) {
        boolean z5 = false;
        C2250b c2250b = new C2250b(context, -1L, false);
        try {
            c2250b.d(false);
            w.d("Calling this from your main thread can lead to deadlock");
            synchronized (c2250b) {
                try {
                    if (!c2250b.f25119c) {
                        synchronized (c2250b.f25120d) {
                            C2251c c2251c = c2250b.e;
                            if (c2251c == null || !c2251c.f25125n) {
                                throw new IOException("AdvertisingIdClient is not connected.");
                            }
                        }
                        try {
                            c2250b.d(false);
                            if (!c2250b.f25119c) {
                                throw new IOException("AdvertisingIdClient cannot reconnect.");
                            }
                        } catch (Exception e) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                        }
                    }
                    w.e(c2250b.f25117a);
                    w.e(c2250b.f25118b);
                    try {
                        f2.b bVar = (f2.b) c2250b.f25118b;
                        bVar.getClass();
                        Parcel obtain = Parcel.obtain();
                        obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        Parcel O5 = bVar.O(obtain, 6);
                        int i6 = AbstractC1739a.f21358a;
                        if (O5.readInt() != 0) {
                            z5 = true;
                        }
                        O5.recycle();
                    } catch (RemoteException unused) {
                        throw new IOException("Remote exception");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c2250b.g();
            return z5;
        } finally {
            c2250b.c();
        }
    }

    public static void e(C2249a c2249a, long j6, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap hashMap = new HashMap();
            String str = "1";
            hashMap.put("app_context", "1");
            if (c2249a != null) {
                if (true != c2249a.f25116b) {
                    str = "0";
                }
                hashMap.put("limit_ad_tracking", str);
                String str2 = c2249a.f25115a;
                if (str2 != null) {
                    hashMap.put("ad_id_size", Integer.toString(str2.length()));
                }
            }
            if (th != null) {
                hashMap.put("error", th.getClass().getName());
            }
            hashMap.put("tag", "AdvertisingIdClient");
            hashMap.put("time_spent", Long.toString(j6));
            new E1.d(1, hashMap).start();
        }
    }

    public final void c() {
        w.d("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f25121f != null && this.f25117a != null) {
                    try {
                        if (this.f25119c) {
                            Z1.a.a().b(this.f25121f, this.f25117a);
                        }
                    } catch (Throwable unused) {
                    }
                    this.f25119c = false;
                    this.f25118b = null;
                    this.f25117a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(boolean z5) {
        d bVar;
        w.d("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f25119c) {
                    c();
                }
                Context context = this.f25121f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int c6 = f.f3189b.c(context, 12451000);
                    if (c6 != 0 && c6 != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    T1.a aVar = new T1.a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (Z1.a.a().c(context, context.getClass().getName(), intent, aVar, 1, null)) {
                            this.f25117a = aVar;
                            try {
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                IBinder a6 = aVar.a();
                                int i6 = f2.c.f21360k;
                                IInterface queryLocalInterface = a6.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                                if (queryLocalInterface instanceof d) {
                                    bVar = (d) queryLocalInterface;
                                } else {
                                    bVar = new f2.b(a6);
                                }
                                this.f25118b = bVar;
                                this.f25119c = true;
                                if (z5) {
                                    g();
                                }
                            } catch (InterruptedException unused) {
                                throw new IOException("Interrupted exception");
                            } catch (Throwable th) {
                                throw new IOException(th);
                            }
                        } else {
                            throw new IOException("Connection failure");
                        }
                    } finally {
                        IOException iOException = new IOException(th);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new g(9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final C2249a f() {
        C2249a c2249a;
        w.d("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                boolean z5 = false;
                if (!this.f25119c) {
                    synchronized (this.f25120d) {
                        C2251c c2251c = this.e;
                        if (c2251c == null || !c2251c.f25125n) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.f25119c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                    }
                }
                w.e(this.f25117a);
                w.e(this.f25118b);
                try {
                    f2.b bVar = (f2.b) this.f25118b;
                    bVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    Parcel O5 = bVar.O(obtain, 1);
                    String readString = O5.readString();
                    O5.recycle();
                    f2.b bVar2 = (f2.b) this.f25118b;
                    bVar2.getClass();
                    Parcel obtain2 = Parcel.obtain();
                    obtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i6 = AbstractC1739a.f21358a;
                    obtain2.writeInt(1);
                    Parcel O6 = bVar2.O(obtain2, 2);
                    if (O6.readInt() != 0) {
                        z5 = true;
                    }
                    O6.recycle();
                    c2249a = new C2249a(readString, z5);
                } catch (RemoteException unused) {
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
        return c2249a;
    }

    public final void finalize() {
        c();
        super.finalize();
    }

    public final void g() {
        synchronized (this.f25120d) {
            C2251c c2251c = this.e;
            if (c2251c != null) {
                c2251c.f25124m.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j6 = this.g;
            if (j6 > 0) {
                this.e = new C2251c(this, j6);
            }
        }
    }
}
