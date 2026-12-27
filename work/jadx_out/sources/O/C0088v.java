package O;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* renamed from: O.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0088v {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0087u f2291a;

    public C0088v(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f2291a = new C0086t(nestedScrollView);
        } else {
            this.f2291a = new T1.j(9);
        }
    }
}
