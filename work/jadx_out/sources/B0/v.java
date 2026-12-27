package B0;

import android.view.View;
import com.google.android.gms.internal.ads.Up;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: b, reason: collision with root package name */
    public final View f282b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f281a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f283c = new ArrayList();

    public v(View view) {
        this.f282b = view;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f282b == vVar.f282b && this.f281a.equals(vVar.f281a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f281a.hashCode() + (this.f282b.hashCode() * 31);
    }

    public final String toString() {
        String n2 = Up.n(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f282b + "\n", "    values:");
        HashMap hashMap = this.f281a;
        for (String str : hashMap.keySet()) {
            n2 = n2 + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return n2;
    }
}
