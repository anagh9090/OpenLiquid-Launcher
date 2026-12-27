package m;

import O.AbstractC0070c;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import java.util.ArrayList;

/* renamed from: m.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1939t implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1941u f22626k;

    public ViewOnClickListenerC1939t(C1941u c1941u) {
        this.f22626k = c1941u;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C1941u c1941u = this.f22626k;
        if (view == c1941u.f22633q) {
            c1941u.a();
            this.f22626k.f22627k.f22614k.f();
            C1932p c1932p = this.f22626k.f22627k.f22614k;
            synchronized (c1932p.f22597a) {
                c1932p.b();
                ArrayList arrayList = c1932p.f22598b;
                if (arrayList.size() > 0) {
                    if (arrayList.get(0) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            }
            this.f22626k.f22627k.f22614k.a();
            return;
        }
        if (view == c1941u.f22631o) {
            c1941u.f22640x = false;
            c1941u.c(c1941u.f22641y);
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C1941u c1941u = this.f22626k;
        PopupWindow.OnDismissListener onDismissListener = c1941u.f22639w;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        AbstractC0070c abstractC0070c = c1941u.f22635s;
        if (abstractC0070c != null) {
            abstractC0070c.i(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        int itemViewType = ((C1937s) adapterView.getAdapter()).getItemViewType(i6);
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                this.f22626k.c(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException();
        }
        this.f22626k.a();
        C1941u c1941u = this.f22626k;
        if (c1941u.f22640x) {
            if (i6 <= 0) {
                return;
            }
            C1932p c1932p = c1941u.f22627k.f22614k;
            synchronized (c1932p.f22597a) {
                try {
                    c1932p.b();
                    if (c1932p.f22598b.get(i6) == null) {
                        if (c1932p.f22598b.get(0) == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                    throw new ClassCastException();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C1937s c1937s = c1941u.f22627k;
        boolean z5 = c1937s.f22616m;
        c1937s.f22614k.a();
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        C1941u c1941u = this.f22626k;
        if (view == c1941u.f22633q) {
            if (c1941u.f22627k.getCount() > 0) {
                c1941u.f22640x = true;
                c1941u.c(c1941u.f22641y);
            }
            return true;
        }
        throw new IllegalArgumentException();
    }
}
