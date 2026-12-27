package androidx.appcompat.app;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.EnumC0209l;
import com.google.android.gms.ads.internal.util.D;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import v0.InterfaceC2165c;

/* loaded from: classes.dex */
public final class i implements InterfaceC2165c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4916a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4917b;

    public /* synthetic */ i(FragmentActivity fragmentActivity, int i6) {
        this.f4916a = i6;
        this.f4917b = fragmentActivity;
    }

    @Override // v0.InterfaceC2165c
    public final Bundle a() {
        FragmentActivity fragmentActivity;
        switch (this.f4916a) {
            case 0:
                Bundle bundle = new Bundle();
                ((AppCompatActivity) this.f4917b).D().getClass();
                return bundle;
            case 1:
                Bundle bundle2 = new Bundle();
                do {
                    fragmentActivity = (FragmentActivity) this.f4917b;
                } while (FragmentActivity.C(fragmentActivity.B()));
                fragmentActivity.f6050B.d(EnumC0209l.ON_STOP);
                androidx.fragment.app.C L5 = ((androidx.fragment.app.p) fragmentActivity.f6049A.f21401l).f6216n.L();
                if (L5 != null) {
                    bundle2.putParcelable("android:support:fragments", L5);
                }
                return bundle2;
            default:
                Bundle bundle3 = new Bundle();
                bundle3.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f4917b));
                return bundle3;
        }
    }

    public i(D d6) {
        this.f4916a = 2;
        I4.d.e(d6, "registry");
        this.f4917b = new LinkedHashSet();
        d6.e("androidx.savedstate.Restarter", this);
    }
}
