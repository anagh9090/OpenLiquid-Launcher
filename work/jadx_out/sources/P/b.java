package P;

import O.S;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final R0.f f2368a;

    public b(R0.f fVar) {
        this.f2368a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f2368a.equals(((b) obj).f2368a);
    }

    public final int hashCode() {
        return this.f2368a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z5) {
        int i6;
        T2.p pVar = (T2.p) this.f2368a.f2873l;
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) pVar.f3255a.getEditText();
        if (autoCompleteTextView == null || autoCompleteTextView.getKeyListener() != null) {
            return;
        }
        if (z5) {
            i6 = 2;
        } else {
            i6 = 1;
        }
        WeakHashMap weakHashMap = S.f2213a;
        pVar.f3257c.setImportantForAccessibility(i6);
    }
}
