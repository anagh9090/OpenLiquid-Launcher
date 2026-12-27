package T2;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
import m.C1923k0;
import m.J;
import m.M;

/* loaded from: classes.dex */
public final class u implements AdapterView.OnItemClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3284k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3285l;

    public /* synthetic */ u(int i6, Object obj) {
        this.f3284k = i6;
        this.f3285l = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        Object item;
        switch (this.f3284k) {
            case 0:
                View view2 = null;
                v vVar = (v) this.f3285l;
                if (i6 < 0) {
                    C1923k0 c1923k0 = vVar.f3286o;
                    if (!c1923k0.f22564I.isShowing()) {
                        item = null;
                    } else {
                        item = c1923k0.f22567m.getSelectedItem();
                    }
                } else {
                    item = vVar.getAdapter().getItem(i6);
                }
                v.a(vVar, item);
                AdapterView.OnItemClickListener onItemClickListener = vVar.getOnItemClickListener();
                C1923k0 c1923k02 = vVar.f3286o;
                if (onItemClickListener != null) {
                    if (view == null || i6 < 0) {
                        if (c1923k02.f22564I.isShowing()) {
                            view2 = c1923k02.f22567m.getSelectedView();
                        }
                        view = view2;
                        if (!c1923k02.f22564I.isShowing()) {
                            i6 = -1;
                        } else {
                            i6 = c1923k02.f22567m.getSelectedItemPosition();
                        }
                        if (!c1923k02.f22564I.isShowing()) {
                            j6 = Long.MIN_VALUE;
                        } else {
                            j6 = c1923k02.f22567m.getSelectedItemId();
                        }
                    }
                    onItemClickListener.onItemClick(c1923k02.f22567m, view, i6, j6);
                }
                c1923k02.dismiss();
                return;
            case 1:
                J j7 = (J) this.f3285l;
                j7.f22395Q.setSelection(i6);
                M m5 = j7.f22395Q;
                if (m5.getOnItemClickListener() != null) {
                    m5.performItemClick(view, i6, j7.f22392N.getItemId(i6));
                }
                j7.dismiss();
                return;
            default:
                ((SearchView) this.f3285l).p(i6);
                return;
        }
    }
}
