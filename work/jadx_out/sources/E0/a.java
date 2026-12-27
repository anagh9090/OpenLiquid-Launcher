package E0;

import android.database.DataSetObservable;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final DataSetObservable f1033a = new DataSetObservable();

    public abstract void a(ViewPager viewPager, Object obj);

    public abstract int c();

    public int d() {
        return -1;
    }

    public abstract Object e(ViewPager viewPager, int i6);

    public abstract boolean f(View view, Object obj);

    public final void h() {
        synchronized (this) {
        }
    }

    public void b() {
    }

    public void g(Object obj) {
    }

    public void i(ViewPager viewPager) {
    }
}
