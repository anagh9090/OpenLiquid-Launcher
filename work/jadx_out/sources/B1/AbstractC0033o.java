package B1;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.AbstractC0593e8;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.Q7;

/* renamed from: B1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0033o {

    /* renamed from: a, reason: collision with root package name */
    public static final Q f434a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.android.gms.internal.ads.w5] */
    static {
        Q q5;
        Q q6 = null;
        try {
            Object newInstance = C0031n.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(null).newInstance(null);
            if (!(newInstance instanceof IBinder)) {
                E1.k.h("ClientApi class is not an instance of IBinder.");
            } else {
                IBinder iBinder = (IBinder) newInstance;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                    if (queryLocalInterface instanceof Q) {
                        q5 = (Q) queryLocalInterface;
                    } else {
                        q5 = new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.client.IClientApi", 0);
                    }
                    q6 = q5;
                }
            }
        } catch (Exception unused) {
            E1.k.h("Failed to instantiate ClientApi class.");
        }
        f434a = q6;
    }

    public abstract Object a();

    public abstract Object b(Q q5);

    public abstract Object c();

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, boolean z5) {
        boolean z6;
        boolean z7;
        Object obj;
        Object obj2;
        if (!z5) {
            E1.f fVar = C0035p.f435f.f436a;
            if (T1.f.f3189b.c(context, 12451000) != 0) {
                E1.k.d("Google Play Services is not available.");
                z5 = true;
            }
        }
        boolean z8 = false;
        if (e2.d.a(context, ModuleDescriptor.MODULE_ID) > e2.d.d(context, ModuleDescriptor.MODULE_ID, false)) {
            z6 = false;
        } else {
            z6 = true;
        }
        boolean z9 = !z6;
        AbstractC1293u7.a(context);
        if (!((Boolean) Q7.f9826a.t()).booleanValue()) {
            if (((Boolean) Q7.f9827b.t()).booleanValue()) {
                z7 = true;
                z8 = true;
                Q q5 = f434a;
                Object obj3 = null;
                if (!z8) {
                    if (q5 != null) {
                        try {
                            obj2 = b(q5);
                        } catch (RemoteException unused) {
                            E1.k.j(5);
                        }
                        if (obj2 == null && !z7) {
                            try {
                                obj3 = c();
                            } catch (RemoteException unused2) {
                                E1.k.j(5);
                            }
                            obj2 = obj3;
                        }
                    } else {
                        E1.k.h("ClientApi class cannot be loaded.");
                    }
                    obj2 = null;
                    if (obj2 == null) {
                        obj3 = c();
                        obj2 = obj3;
                    }
                } else {
                    try {
                        obj = c();
                    } catch (RemoteException unused3) {
                        E1.k.j(5);
                        obj = null;
                    }
                    if (obj == null) {
                        int intValue = ((Long) AbstractC0593e8.f11987a.t()).intValue();
                        C0035p c0035p = C0035p.f435f;
                        if (c0035p.e.nextInt(intValue) == 0) {
                            Bundle bundle = new Bundle();
                            bundle.putString("action", "dynamite_load");
                            bundle.putInt("is_missing", 1);
                            String str = c0035p.f439d.f1050k;
                            E1.f fVar2 = c0035p.f436a;
                            fVar2.getClass();
                            E1.f.m(context, str, bundle, new P2.e(5, fVar2));
                        }
                    }
                    if (obj == null) {
                        if (q5 != null) {
                            try {
                                obj3 = b(q5);
                            } catch (RemoteException unused4) {
                                E1.k.j(5);
                            }
                        } else {
                            E1.k.h("ClientApi class cannot be loaded.");
                        }
                        obj2 = obj3;
                    } else {
                        obj2 = obj;
                    }
                }
                if (obj2 != null) {
                    return a();
                }
                return obj2;
            }
            z8 = z5 | z9;
        }
        z7 = false;
        Q q52 = f434a;
        Object obj32 = null;
        if (!z8) {
        }
        if (obj2 != null) {
        }
    }
}
