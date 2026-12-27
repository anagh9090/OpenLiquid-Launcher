package O;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.google.android.renderscript.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* renamed from: O.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0069b {

    /* renamed from: m, reason: collision with root package name */
    public static final View.AccessibilityDelegate f2238m = new View.AccessibilityDelegate();

    /* renamed from: k, reason: collision with root package name */
    public final View.AccessibilityDelegate f2239k;

    /* renamed from: l, reason: collision with root package name */
    public final C0068a f2240l;

    public C0069b() {
        this(f2238m);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f2239k.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public f5.h b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f2239k.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new f5.h(14, accessibilityNodeProvider);
        }
        return null;
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f2239k.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void f(View view, P.g gVar) {
        this.f2239k.onInitializeAccessibilityNodeInfo(view, gVar.f2382a);
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f2239k.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean j(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f2239k.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[ExcHandler: Exception -> 0x003c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean q(View view, int i6, Bundle bundle) {
        ClickableSpan[] clickableSpanArr;
        boolean z5;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        boolean z6 = false;
        int i7 = 0;
        while (true) {
            clickableSpanArr = null;
            if (i7 >= list.size()) {
                break;
            }
            P.e eVar = (P.e) list.get(i7);
            if (eVar.a() == i6) {
                P.q qVar = eVar.f2380d;
                if (qVar != null) {
                    Class cls = eVar.f2379c;
                    if (cls != null) {
                        try {
                            if (cls.getDeclaredConstructor(null).newInstance(null) == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        } catch (Exception unused) {
                        }
                    } else {
                        z5 = qVar.g(view);
                    }
                }
            } else {
                i7++;
            }
        }
        z5 = false;
        if (!z5) {
            z5 = this.f2239k.performAccessibilityAction(view, i6, bundle);
        }
        if (!z5 && i6 == R.id.accessibility_action_clickable_span && bundle != null) {
            int i8 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
            SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
            if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i8)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
                CharSequence text = view.createAccessibilityNodeInfo().getText();
                if (text instanceof Spanned) {
                    clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                }
                int i9 = 0;
                while (true) {
                    if (clickableSpanArr == null || i9 >= clickableSpanArr.length) {
                        break;
                    }
                    if (clickableSpan.equals(clickableSpanArr[i9])) {
                        clickableSpan.onClick(view);
                        z6 = true;
                        break;
                    }
                    i9++;
                }
            }
            return z6;
        }
        return z5;
    }

    public void r(View view, int i6) {
        this.f2239k.sendAccessibilityEvent(view, i6);
    }

    public void s(View view, AccessibilityEvent accessibilityEvent) {
        this.f2239k.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0069b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f2239k = accessibilityDelegate;
        this.f2240l = new C0068a(this);
    }
}
