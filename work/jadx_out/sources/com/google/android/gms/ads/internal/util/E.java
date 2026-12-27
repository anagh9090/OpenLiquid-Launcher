package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.Jt;
import com.google.android.gms.internal.ads.Kt;
import com.google.android.gms.internal.ads.X7;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class E extends E1.k {
    public static void k(String str) {
        if (l() && str != null && str.length() > 4000) {
            Cl cl = E1.k.f1076a;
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

    public static boolean l() {
        if (E1.k.j(2) && ((Boolean) X7.f10914a.t()).booleanValue()) {
            return true;
        }
        return false;
    }
}
