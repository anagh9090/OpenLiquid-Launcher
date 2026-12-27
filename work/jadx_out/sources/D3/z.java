package D3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z extends E0.a {

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1028b;

    public z(ArrayList arrayList) {
        this.f1028b = arrayList;
    }

    @Override // E0.a
    public final void a(ViewPager viewPager, Object obj) {
        if (obj instanceof B3.f) {
            ((B3.f) obj).a();
        }
        viewPager.removeView((View) obj);
    }

    @Override // E0.a
    public final int c() {
        return this.f1028b.size();
    }

    @Override // E0.a
    public final int d() {
        return -2;
    }

    @Override // E0.a
    public final Object e(ViewPager viewPager, int i6) {
        B3.f fVar = (B3.f) this.f1028b.get(i6);
        ViewParent parent = fVar.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(fVar);
        }
        fVar.b();
        viewPager.addView(fVar);
        return fVar;
    }

    @Override // E0.a
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
