package m;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.renderscript.R;
import java.lang.reflect.Field;

/* renamed from: m.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1909d0 extends ListView {

    /* renamed from: k, reason: collision with root package name */
    public final Rect f22494k;

    /* renamed from: l, reason: collision with root package name */
    public int f22495l;

    /* renamed from: m, reason: collision with root package name */
    public int f22496m;

    /* renamed from: n, reason: collision with root package name */
    public int f22497n;

    /* renamed from: o, reason: collision with root package name */
    public int f22498o;

    /* renamed from: p, reason: collision with root package name */
    public int f22499p;

    /* renamed from: q, reason: collision with root package name */
    public final Field f22500q;

    /* renamed from: r, reason: collision with root package name */
    public C1907c0 f22501r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f22502s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f22503t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f22504u;

    /* renamed from: v, reason: collision with root package name */
    public R.e f22505v;

    /* renamed from: w, reason: collision with root package name */
    public com.google.android.gms.ads.internal.util.G f22506w;

    public C1909d0(Context context, boolean z5) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f22494k = new Rect();
        this.f22495l = 0;
        this.f22496m = 0;
        this.f22497n = 0;
        this.f22498o = 0;
        this.f22503t = z5;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f22500q = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    public final int a(int i6, int i7) {
        int makeMeasureSpec;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i8 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i9 = 0;
        for (int i10 = 0; i10 < count; i10++) {
            int itemViewType = adapter.getItemViewType(i10);
            if (itemViewType != i9) {
                view = null;
                i9 = itemViewType;
            }
            view = adapter.getView(i10, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i11 = layoutParams.height;
            if (i11 > 0) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i6, makeMeasureSpec);
            view.forceLayout();
            if (i10 > 0) {
                i8 += dividerHeight;
            }
            i8 += view.getMeasuredHeight();
            if (i8 >= i7) {
                return i7;
            }
        }
        return i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0129 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(MotionEvent motionEvent, int i6) {
        boolean z5;
        boolean z6;
        boolean z7;
        View childAt;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z8 = false;
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z5 = true;
                    if (z5 || z8) {
                        this.f22504u = false;
                        setPressed(false);
                        drawableStateChanged();
                        childAt2 = getChildAt(this.f22499p - getFirstVisiblePosition());
                        if (childAt2 != null) {
                            childAt2.setPressed(false);
                        }
                    }
                    if (!z5) {
                        if (this.f22505v == null) {
                            this.f22505v = new R.e(this);
                        }
                        R.e eVar = this.f22505v;
                        boolean z9 = eVar.f2852z;
                        eVar.f2852z = true;
                        eVar.onTouch(this, motionEvent);
                    } else {
                        R.e eVar2 = this.f22505v;
                        if (eVar2 != null) {
                            if (eVar2.f2852z) {
                                eVar2.f();
                            }
                            eVar2.f2852z = false;
                        }
                    }
                    return z5;
                }
                z5 = false;
                if (z5) {
                }
                this.f22504u = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f22499p - getFirstVisiblePosition());
                if (childAt2 != null) {
                }
                if (!z5) {
                }
                return z5;
            }
            z5 = true;
        } else {
            z5 = false;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i6);
        if (findPointerIndex >= 0) {
            int x2 = (int) motionEvent.getX(findPointerIndex);
            int y5 = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x2, y5);
            if (pointToPosition == -1) {
                z8 = true;
            } else {
                View childAt3 = getChildAt(pointToPosition - getFirstVisiblePosition());
                float f6 = x2;
                float f7 = y5;
                this.f22504u = true;
                drawableHotspotChanged(f6, f7);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i7 = this.f22499p;
                if (i7 != -1 && (childAt = getChildAt(i7 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f22499p = pointToPosition;
                childAt3.drawableHotspotChanged(f6 - childAt3.getLeft(), f7 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                if (selector != null && pointToPosition != -1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    selector.setVisible(false, false);
                }
                Field field = this.f22500q;
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f22494k;
                rect.set(left, top, right, bottom);
                rect.left -= this.f22495l;
                rect.top -= this.f22496m;
                rect.right += this.f22497n;
                rect.bottom += this.f22498o;
                try {
                    boolean z10 = field.getBoolean(this);
                    if (childAt3.isEnabled() != z10) {
                        field.set(this, Boolean.valueOf(!z10));
                        if (pointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
                if (z6) {
                    float exactCenterX = rect.exactCenterX();
                    float exactCenterY = rect.exactCenterY();
                    if (getVisibility() == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    selector.setVisible(z7, false);
                    selector.setHotspot(exactCenterX, exactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && pointToPosition != -1) {
                    selector2.setHotspot(f6, f7);
                }
                C1907c0 c1907c0 = this.f22501r;
                if (c1907c0 != null) {
                    c1907c0.f22493l = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, pointToPosition, getItemIdAtPosition(pointToPosition));
                }
                z5 = true;
                z8 = false;
            }
            if (z5) {
            }
            this.f22504u = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f22499p - getFirstVisiblePosition());
            if (childAt2 != null) {
            }
            if (!z5) {
            }
            return z5;
        }
        z5 = false;
        if (z5) {
        }
        this.f22504u = false;
        setPressed(false);
        drawableStateChanged();
        childAt2 = getChildAt(this.f22499p - getFirstVisiblePosition());
        if (childAt2 != null) {
        }
        if (!z5) {
        }
        return z5;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f22494k;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f22506w == null) {
            super.drawableStateChanged();
            C1907c0 c1907c0 = this.f22501r;
            if (c1907c0 != null) {
                c1907c0.f22493l = true;
            }
            Drawable selector = getSelector();
            if (selector != null && this.f22504u && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        if (!this.f22503t && !super.hasFocus()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        if (!this.f22503t && !super.hasWindowFocus()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean isFocused() {
        if (!this.f22503t && !super.isFocused()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        if ((this.f22503t && this.f22502s) || super.isInTouchMode()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f22506w = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f22506w == null) {
            com.google.android.gms.ads.internal.util.G g = new com.google.android.gms.ads.internal.util.G(8, this);
            this.f22506w = g;
            post(g);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return onHoverEvent;
        }
        int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
            }
            Drawable selector = getSelector();
            if (selector != null && this.f22504u && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f22499p = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        com.google.android.gms.ads.internal.util.G g = this.f22506w;
        if (g != null) {
            C1909d0 c1909d0 = (C1909d0) g.f6965l;
            c1909d0.f22506w = null;
            c1909d0.removeCallbacks(g);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z5) {
        this.f22502s = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.graphics.drawable.Drawable$Callback, m.c0, android.graphics.drawable.Drawable] */
    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C1907c0 c1907c0 = null;
        if (drawable != 0) {
            ?? drawable2 = new Drawable();
            Drawable drawable3 = drawable2.f22492k;
            if (drawable3 != null) {
                drawable3.setCallback(null);
            }
            drawable2.f22492k = drawable;
            drawable.setCallback(drawable2);
            drawable2.f22493l = true;
            c1907c0 = drawable2;
        }
        this.f22501r = c1907c0;
        super.setSelector(c1907c0);
        Rect rect = new Rect();
        if (drawable != 0) {
            drawable.getPadding(rect);
        }
        this.f22495l = rect.left;
        this.f22496m = rect.top;
        this.f22497n = rect.right;
        this.f22498o = rect.bottom;
    }
}
