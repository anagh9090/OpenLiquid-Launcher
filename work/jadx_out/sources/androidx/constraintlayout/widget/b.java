package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;
import w.C2173a;

/* loaded from: classes.dex */
public abstract class b extends View {

    /* renamed from: k, reason: collision with root package name */
    public int[] f5609k;

    /* renamed from: l, reason: collision with root package name */
    public int f5610l;

    /* renamed from: m, reason: collision with root package name */
    public Context f5611m;

    /* renamed from: n, reason: collision with root package name */
    public C2173a f5612n;

    /* renamed from: o, reason: collision with root package name */
    public String f5613o;

    /* renamed from: p, reason: collision with root package name */
    public String f5614p;

    /* renamed from: q, reason: collision with root package name */
    public HashMap f5615q;

    public final void a(String str) {
        String trim;
        int e;
        if (str != null && str.length() != 0 && this.f5611m != null && (e = e((trim = str.trim()))) != 0) {
            this.f5615q.put(Integer.valueOf(e), trim);
            b(e);
        }
    }

    public final void b(int i6) {
        if (i6 == getId()) {
            return;
        }
        int i7 = this.f5610l + 1;
        int[] iArr = this.f5609k;
        if (i7 > iArr.length) {
            this.f5609k = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f5609k;
        int i8 = this.f5610l;
        iArr2[i8] = i6;
        this.f5610l = i8 + 1;
    }

    public final void c(String str) {
        ConstraintLayout constraintLayout;
        if (str != null && str.length() != 0 && this.f5611m != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) getParent();
            } else {
                constraintLayout = null;
            }
            if (constraintLayout == null) {
                return;
            }
            int childCount = constraintLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = constraintLayout.getChildAt(i6);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof d) && trim.equals(((d) layoutParams).f5641Y) && childAt.getId() != -1) {
                    b(childAt.getId());
                }
            }
        }
    }

    public final int d(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str != null && (resources = this.f5611m.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = constraintLayout.getChildAt(i6);
                if (childAt.getId() != -1) {
                    try {
                        str2 = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        str2 = null;
                    }
                    if (str.equals(str2)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    public final int e(String str) {
        ConstraintLayout constraintLayout;
        if (getParent() instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) getParent();
        } else {
            constraintLayout = null;
        }
        int i6 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                i6 = ((Integer) designInformation).intValue();
            }
        }
        if (i6 == 0 && constraintLayout != null) {
            i6 = d(constraintLayout, str);
        }
        if (i6 == 0) {
            try {
                i6 = s.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (i6 == 0) {
            Context context = this.f5611m;
            return context.getResources().getIdentifier(str, "id", context.getPackageName());
        }
        return i6;
    }

    public final void f() {
        if (this.f5612n != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof d) {
                ((d) layoutParams).f5671p0 = this.f5612n;
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f5609k, this.f5610l);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f5613o;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f5614p;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f5613o = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f5610l = 0;
        while (true) {
            int indexOf = str.indexOf(44, i6);
            if (indexOf == -1) {
                a(str.substring(i6));
                return;
            } else {
                a(str.substring(i6, indexOf));
                i6 = indexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f5614p = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f5610l = 0;
        while (true) {
            int indexOf = str.indexOf(44, i6);
            if (indexOf == -1) {
                c(str.substring(i6));
                return;
            } else {
                c(str.substring(i6, indexOf));
                i6 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f5613o = null;
        this.f5610l = 0;
        for (int i6 : iArr) {
            b(i6);
        }
    }

    @Override // android.view.View
    public final void setTag(int i6, Object obj) {
        super.setTag(i6, obj);
        if (obj == null && this.f5613o == null) {
            b(i6);
        }
    }
}
