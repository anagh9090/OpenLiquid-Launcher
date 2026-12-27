package E0;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import m.C1923k0;
import m.D0;

/* loaded from: classes.dex */
public final class g extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1045a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1046b;

    public /* synthetic */ g(int i6, Object obj) {
        this.f1045a = i6;
        this.f1046b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f1045a) {
            case 0:
                ((ViewPager) this.f1046b).e();
                return;
            case 1:
                D0 d02 = (D0) this.f1046b;
                d02.f3010k = true;
                d02.notifyDataSetChanged();
                return;
            case 2:
                ((TabLayout) this.f1046b).i();
                return;
            default:
                C1923k0 c1923k0 = (C1923k0) this.f1046b;
                if (c1923k0.f22564I.isShowing()) {
                    c1923k0.c();
                    return;
                }
                return;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f1045a) {
            case 0:
                ((ViewPager) this.f1046b).e();
                return;
            case 1:
                D0 d02 = (D0) this.f1046b;
                d02.f3010k = false;
                d02.notifyDataSetInvalidated();
                return;
            case 2:
                ((TabLayout) this.f1046b).i();
                return;
            default:
                ((C1923k0) this.f1046b).dismiss();
                return;
        }
    }
}
