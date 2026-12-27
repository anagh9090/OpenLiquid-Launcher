package A3;

import android.view.View;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;
import r0.AbstractC2057L;
import r0.e0;

/* loaded from: classes.dex */
public final class a {
    public static int a(View view, boolean z5) {
        int y5;
        int bottom;
        int i6;
        int A5;
        int C2;
        if (view != null) {
            if (view instanceof ScrollView) {
                if (z5) {
                    return view.getScrollY();
                }
                ScrollView scrollView = (ScrollView) view;
                y5 = scrollView.getChildAt(0).getBottom();
                bottom = scrollView.getScrollY() + scrollView.getHeight();
            } else {
                if (view instanceof ListView) {
                    ListView listView = (ListView) view;
                    if (listView.getChildCount() > 0) {
                        if (listView.getAdapter() != null) {
                            if (z5) {
                                View childAt = listView.getChildAt(0);
                                A5 = childAt.getHeight() * listView.getFirstVisiblePosition();
                                C2 = childAt.getTop();
                                return A5 - C2;
                            }
                            View childAt2 = listView.getChildAt(listView.getChildCount() - 1);
                            return (childAt2.getBottom() + (childAt2.getHeight() * ((listView.getAdapter().getCount() - listView.getLastVisiblePosition()) - 1))) - listView.getBottom();
                        }
                    }
                }
                if (view instanceof RecyclerView) {
                    RecyclerView recyclerView = (RecyclerView) view;
                    if (recyclerView.getChildCount() > 0) {
                        AbstractC2057L layoutManager = recyclerView.getLayoutManager();
                        if (recyclerView.getAdapter() != null) {
                            if (z5) {
                                View childAt3 = recyclerView.getChildAt(0);
                                e0 S5 = RecyclerView.S(childAt3);
                                if (S5 != null) {
                                    i6 = S5.j();
                                } else {
                                    i6 = -1;
                                }
                                layoutManager.getClass();
                                A5 = AbstractC2057L.A(childAt3) * i6;
                                C2 = AbstractC2057L.C(childAt3);
                                return A5 - C2;
                            }
                            View childAt4 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                            int c6 = recyclerView.getAdapter().c() - 1;
                            layoutManager.getClass();
                            y5 = AbstractC2057L.y(childAt4) + (AbstractC2057L.A(childAt4) * c6);
                            bottom = recyclerView.getBottom();
                        }
                    }
                }
            }
            return y5 - bottom;
        }
        return 0;
    }
}
