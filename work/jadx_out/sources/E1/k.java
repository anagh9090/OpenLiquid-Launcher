package E1;

import W1.w;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.C1189rs;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.Jt;
import com.google.android.gms.internal.ads.Kt;
import java.lang.reflect.Array;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final Cl f1076a = new Cl(19, new C1189rs(4));

    public static boolean a(Bundle bundle, Bundle bundle2) {
        if (bundle != null && bundle2 != null) {
            if (bundle.size() != bundle2.size()) {
                return false;
            }
            for (String str : bundle.keySet()) {
                if (!bundle2.containsKey(str)) {
                    return false;
                }
                Object obj = bundle.get(str);
                Object obj2 = bundle2.get(str);
                if (obj != null && obj2 != null) {
                    if (obj instanceof Bundle) {
                        if (!(obj2 instanceof Bundle) || !a((Bundle) obj, (Bundle) obj2)) {
                            return false;
                        }
                    } else if (obj.getClass().isArray()) {
                        int length = Array.getLength(obj);
                        if (!obj2.getClass().isArray() || length != Array.getLength(obj2)) {
                            return false;
                        }
                        for (int i6 = 0; i6 < length; i6++) {
                            if (!w.g(Array.get(obj, i6), Array.get(obj2, i6))) {
                                return false;
                            }
                        }
                    } else if (!obj.equals(obj2)) {
                        return false;
                    }
                } else {
                    bundle2 = obj2;
                    bundle = obj;
                }
            }
            return true;
        }
        if (bundle == null && bundle2 == null) {
            return true;
        }
        return false;
    }

    public static e2.d b(Context context) {
        try {
            return e2.d.c(context, e2.d.f21279b, ModuleDescriptor.MODULE_ID);
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    public static String c(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length >= 4) {
            return str + " @" + stackTrace[3].getLineNumber();
        }
        return str;
    }

    public static void d(String str) {
        if (j(3) && str != null && str.length() > 4000) {
            Cl cl = f1076a;
            Iterator m5 = ((Kt) cl.f7545l).m(cl, str);
            while (true) {
                Jt jt = (Jt) m5;
                if (jt.hasNext()) {
                } else {
                    return;
                }
            }
        }
    }

    public static void e(String str) {
        if (j(6) && str != null && str.length() > 4000) {
            Cl cl = f1076a;
            Iterator m5 = ((Kt) cl.f7545l).m(cl, str);
            while (true) {
                Jt jt = (Jt) m5;
                if (jt.hasNext()) {
                } else {
                    return;
                }
            }
        }
    }

    public static void f() {
        j(6);
    }

    public static void g(String str) {
        if (j(4) && str != null && str.length() > 4000) {
            Cl cl = f1076a;
            Iterator m5 = ((Kt) cl.f7545l).m(cl, str);
            while (true) {
                Jt jt = (Jt) m5;
                if (jt.hasNext()) {
                } else {
                    return;
                }
            }
        }
    }

    public static void h(String str) {
        if (j(5) && str != null && str.length() > 4000) {
            Cl cl = f1076a;
            Iterator m5 = ((Kt) cl.f7545l).m(cl, str);
            while (true) {
                Jt jt = (Jt) m5;
                if (jt.hasNext()) {
                } else {
                    return;
                }
            }
        }
    }

    public static void i(String str, Exception exc) {
        if (j(5)) {
            if (exc != null) {
                c(str);
                j(5);
            } else {
                h(c(str));
            }
        }
    }

    public static boolean j(int i6) {
        if (i6 < 5 && !Log.isLoggable("Ads", i6)) {
            return false;
        }
        return true;
    }
}
