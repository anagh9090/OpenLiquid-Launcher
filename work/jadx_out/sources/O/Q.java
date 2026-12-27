package O;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.renderscript.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f2209d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f2210a;

    /* renamed from: b, reason: collision with root package name */
    public SparseArray f2211b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f2212c;

    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f2210a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View a6 = a(viewGroup.getChildAt(childCount));
                    if (a6 != null) {
                        return a6;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                throw AbstractC1854a.l(size, arrayList);
            }
            return null;
        }
        return null;
    }
}
