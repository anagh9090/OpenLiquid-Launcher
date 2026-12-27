package androidx.drawerlayout.widget;

import O.C0069b;
import O.I;
import O.S;
import O.p0;
import P.q;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.luutinhit.launcher6.Launcher;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.drawerlayout.widget.DrawerLayout";
    private static final boolean ALLOW_EDGE_LOCK = false;
    static final boolean CAN_HIDE_DESCENDANTS;
    private static final boolean CHILDREN_DISALLOW_INTERCEPT = true;
    private static final int DEFAULT_SCRIM_COLOR = -1728053248;
    public static final int LOCK_MODE_LOCKED_CLOSED = 1;
    public static final int LOCK_MODE_LOCKED_OPEN = 2;
    public static final int LOCK_MODE_UNDEFINED = 3;
    public static final int LOCK_MODE_UNLOCKED = 0;
    private static final int MIN_DRAWER_MARGIN = 64;
    private static final int MIN_FLING_VELOCITY = 400;
    private static final int PEEK_DELAY = 160;
    private static final boolean SET_DRAWER_SHADOW_FROM_ELEVATION;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "DrawerLayout";
    private static final float TOUCH_SLOP_SENSITIVITY = 1.0f;
    private static boolean sEdgeSizeUsingSystemGestureInsets;
    private final q mActionDismiss;
    private final c mChildAccessibilityDelegate;
    private Rect mChildHitRect;
    private Matrix mChildInvertedMatrix;
    private boolean mChildrenCanceledTouch;
    private boolean mDrawStatusBarBackground;
    private float mDrawerElevation;
    private int mDrawerState;
    private boolean mFirstLayout;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private Object mLastInsets;
    private final g mLeftCallback;
    private final V.e mLeftDragger;
    private d mListener;
    private List<d> mListeners;
    private int mLockModeEnd;
    private int mLockModeLeft;
    private int mLockModeRight;
    private int mLockModeStart;
    private int mMinDrawerMargin;
    private final ArrayList<View> mNonDrawerViews;
    private final g mRightCallback;
    private final V.e mRightDragger;
    private int mScrimColor;
    private float mScrimOpacity;
    private Paint mScrimPaint;
    private Drawable mShadowEnd;
    private Drawable mShadowLeft;
    private Drawable mShadowLeftResolved;
    private Drawable mShadowRight;
    private Drawable mShadowRightResolved;
    private Drawable mShadowStart;
    private Drawable mStatusBarBackground;
    private CharSequence mTitleLeft;
    private CharSequence mTitleRight;
    private static final int[] THEME_ATTRS = {R.attr.colorPrimaryDark};
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};

    static {
        int i6 = Build.VERSION.SDK_INT;
        boolean z5 = CHILDREN_DISALLOW_INTERCEPT;
        CAN_HIDE_DESCENDANTS = CHILDREN_DISALLOW_INTERCEPT;
        SET_DRAWER_SHADOW_FROM_ELEVATION = CHILDREN_DISALLOW_INTERCEPT;
        if (i6 < 29) {
            z5 = false;
        }
        sEdgeSizeUsingSystemGestureInsets = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [O.b, androidx.drawerlayout.widget.c] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, android.view.View$OnApplyWindowInsetsListener] */
    public DrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.google.android.renderscript.R.attr.drawerLayoutStyle);
        this.mChildAccessibilityDelegate = new C0069b();
        this.mScrimColor = DEFAULT_SCRIM_COLOR;
        this.mScrimPaint = new Paint();
        this.mFirstLayout = CHILDREN_DISALLOW_INTERCEPT;
        this.mLockModeLeft = 3;
        this.mLockModeRight = 3;
        this.mLockModeStart = 3;
        this.mLockModeEnd = 3;
        this.mShadowStart = null;
        this.mShadowEnd = null;
        this.mShadowLeft = null;
        this.mShadowRight = null;
        this.mActionDismiss = new R0.f(26, this);
        setDescendantFocusability(262144);
        float f6 = getResources().getDisplayMetrics().density;
        this.mMinDrawerMargin = (int) ((64.0f * f6) + 0.5f);
        float f7 = f6 * 400.0f;
        g gVar = new g(this, 3);
        this.mLeftCallback = gVar;
        g gVar2 = new g(this, 5);
        this.mRightCallback = gVar2;
        V.e h6 = V.e.h(this, TOUCH_SLOP_SENSITIVITY, gVar);
        this.mLeftDragger = h6;
        h6.f3628q = 1;
        h6.f3625n = f7;
        gVar.f5948b = h6;
        V.e h7 = V.e.h(this, TOUCH_SLOP_SENSITIVITY, gVar2);
        this.mRightDragger = h7;
        h7.f3628q = 2;
        h7.f3625n = f7;
        gVar2.f5948b = h7;
        setFocusableInTouchMode(CHILDREN_DISALLOW_INTERCEPT);
        WeakHashMap weakHashMap = S.f2213a;
        setImportantForAccessibility(1);
        S.p(this, new b(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new Object());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(THEME_ATTRS);
            try {
                this.mStatusBarBackground = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, W.a.f3774a, com.google.android.renderscript.R.attr.drawerLayoutStyle, 0);
        try {
            if (obtainStyledAttributes2.hasValue(0)) {
                this.mDrawerElevation = obtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.mDrawerElevation = getResources().getDimension(com.google.android.renderscript.R.dimen.def_drawer_elevation);
            }
            obtainStyledAttributes2.recycle();
            this.mNonDrawerViews = new ArrayList<>();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public static String gravityToString(int i6) {
        if ((i6 & 3) == 3) {
            return "LEFT";
        }
        if ((i6 & 5) == 5) {
            return "RIGHT";
        }
        return Integer.toHexString(i6);
    }

    public static boolean includeChildForAccessibility(View view) {
        WeakHashMap weakHashMap = S.f2213a;
        if (view.getImportantForAccessibility() != 4 && view.getImportantForAccessibility() != 2) {
            return CHILDREN_DISALLOW_INTERCEPT;
        }
        return false;
    }

    public final void a() {
        Drawable drawable;
        Drawable drawable2;
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return;
        }
        WeakHashMap weakHashMap = S.f2213a;
        int layoutDirection = getLayoutDirection();
        if (layoutDirection == 0) {
            Drawable drawable3 = this.mShadowStart;
            if (drawable3 != null) {
                if (drawable3.isAutoMirrored()) {
                    i.J(drawable3, layoutDirection);
                }
                drawable = this.mShadowStart;
            }
            drawable = this.mShadowLeft;
        } else {
            Drawable drawable4 = this.mShadowEnd;
            if (drawable4 != null) {
                if (drawable4.isAutoMirrored()) {
                    i.J(drawable4, layoutDirection);
                }
                drawable = this.mShadowEnd;
            }
            drawable = this.mShadowLeft;
        }
        this.mShadowLeftResolved = drawable;
        int layoutDirection2 = getLayoutDirection();
        if (layoutDirection2 == 0) {
            Drawable drawable5 = this.mShadowEnd;
            if (drawable5 != null) {
                if (drawable5.isAutoMirrored()) {
                    i.J(drawable5, layoutDirection2);
                }
                drawable2 = this.mShadowEnd;
            }
            drawable2 = this.mShadowRight;
        } else {
            Drawable drawable6 = this.mShadowStart;
            if (drawable6 != null) {
                if (drawable6.isAutoMirrored()) {
                    i.J(drawable6, layoutDirection2);
                }
                drawable2 = this.mShadowStart;
            }
            drawable2 = this.mShadowRight;
        }
        this.mShadowRightResolved = drawable2;
    }

    public void addDrawerListener(d dVar) {
        if (dVar == null) {
            return;
        }
        if (this.mListeners == null) {
            this.mListeners = new ArrayList();
        }
        this.mListeners.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i6, int i7) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (isDrawerView(childAt)) {
                if (isDrawerOpen(childAt)) {
                    childAt.addFocusables(arrayList, i6, i7);
                    z5 = CHILDREN_DISALLOW_INTERCEPT;
                }
            } else {
                this.mNonDrawerViews.add(childAt);
            }
        }
        if (!z5) {
            int size = this.mNonDrawerViews.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view = this.mNonDrawerViews.get(i9);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i6, i7);
                }
            }
        }
        this.mNonDrawerViews.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (findOpenDrawer() == null && !isDrawerView(view)) {
            WeakHashMap weakHashMap = S.f2213a;
            view.setImportantForAccessibility(1);
        } else {
            WeakHashMap weakHashMap2 = S.f2213a;
            view.setImportantForAccessibility(4);
        }
        if (!CAN_HIDE_DESCENDANTS) {
            S.p(view, this.mChildAccessibilityDelegate);
        }
    }

    public final void b(View view) {
        P.e eVar = P.e.f2374l;
        S.m(eVar.a(), view);
        S.h(0, view);
        if (isDrawerOpen(view) && getDrawerLockMode(view) != 2) {
            S.n(view, eVar, this.mActionDismiss);
        }
    }

    public final void c(View view, boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((!z5 && !isDrawerView(childAt)) || (z5 && childAt == view)) {
                WeakHashMap weakHashMap = S.f2213a;
                childAt.setImportantForAccessibility(1);
            } else {
                WeakHashMap weakHashMap2 = S.f2213a;
                childAt.setImportantForAccessibility(4);
            }
        }
    }

    public void cancelChildViewTouch() {
        if (!this.mChildrenCanceledTouch) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                getChildAt(i6).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.mChildrenCanceledTouch = CHILDREN_DISALLOW_INTERCEPT;
        }
    }

    public boolean checkDrawerViewAbsoluteGravity(View view, int i6) {
        if ((getDrawerViewAbsoluteGravity(view) & i6) == i6) {
            return CHILDREN_DISALLOW_INTERCEPT;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof e) && super.checkLayoutParams(layoutParams)) {
            return CHILDREN_DISALLOW_INTERCEPT;
        }
        return false;
    }

    public void close() {
        closeDrawer(8388611);
    }

    public void closeDrawer(View view) {
        closeDrawer(view, CHILDREN_DISALLOW_INTERCEPT);
    }

    public void closeDrawers() {
        closeDrawers(false);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f6 = 0.0f;
        for (int i6 = 0; i6 < childCount; i6++) {
            f6 = Math.max(f6, ((e) getChildAt(i6).getLayoutParams()).f5939b);
        }
        this.mScrimOpacity = f6;
        boolean g = this.mLeftDragger.g();
        boolean g5 = this.mRightDragger.g();
        if (!g && !g5) {
            return;
        }
        WeakHashMap weakHashMap = S.f2213a;
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean dispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() != 10 && this.mScrimOpacity > 0.0f) {
            int childCount = getChildCount();
            if (childCount != 0) {
                float x2 = motionEvent.getX();
                float y5 = motionEvent.getY();
                for (int i6 = childCount - 1; i6 >= 0; i6--) {
                    View childAt = getChildAt(i6);
                    if (this.mChildHitRect == null) {
                        this.mChildHitRect = new Rect();
                    }
                    childAt.getHitRect(this.mChildHitRect);
                    if (this.mChildHitRect.contains((int) x2, (int) y5) && !isContentView(childAt)) {
                        if (!childAt.getMatrix().isIdentity()) {
                            float scrollX = getScrollX() - childAt.getLeft();
                            float scrollY = getScrollY() - childAt.getTop();
                            MotionEvent obtain = MotionEvent.obtain(motionEvent);
                            obtain.offsetLocation(scrollX, scrollY);
                            Matrix matrix = childAt.getMatrix();
                            if (!matrix.isIdentity()) {
                                if (this.mChildInvertedMatrix == null) {
                                    this.mChildInvertedMatrix = new Matrix();
                                }
                                matrix.invert(this.mChildInvertedMatrix);
                                obtain.transform(this.mChildInvertedMatrix);
                            }
                            dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(obtain);
                            obtain.recycle();
                        } else {
                            float scrollX2 = getScrollX() - childAt.getLeft();
                            float scrollY2 = getScrollY() - childAt.getTop();
                            motionEvent.offsetLocation(scrollX2, scrollY2);
                            dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                            motionEvent.offsetLocation(-scrollX2, -scrollY2);
                        }
                        if (dispatchGenericMotionEvent) {
                            return CHILDREN_DISALLOW_INTERCEPT;
                        }
                    }
                }
                return false;
            }
            return false;
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    public void dispatchOnDrawerClosed(View view) {
        View rootView;
        int size;
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f5941d & 1) == 1) {
            eVar.f5941d = 0;
            List<d> list = this.mListeners;
            if (list != null && (size = list.size() - 1) >= 0) {
                this.mListeners.get(size).getClass();
                throw new ClassCastException();
            }
            c(view, false);
            b(view);
            if (hasWindowFocus() && (rootView = getRootView()) != null) {
                rootView.sendAccessibilityEvent(32);
            }
        }
    }

    public void dispatchOnDrawerOpened(View view) {
        int size;
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f5941d & 1) == 0) {
            eVar.f5941d = 1;
            List<d> list = this.mListeners;
            if (list != null && (size = list.size() - 1) >= 0) {
                this.mListeners.get(size).getClass();
                throw new ClassCastException();
            }
            c(view, CHILDREN_DISALLOW_INTERCEPT);
            b(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public void dispatchOnDrawerSlide(View view, float f6) {
        int size;
        if (this.mListeners != null && r1.size() - 1 >= 0) {
            this.mListeners.get(size).getClass();
            throw new ClassCastException();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j6) {
        Drawable background;
        int height = getHeight();
        boolean isContentView = isContentView(view);
        int width = getWidth();
        int save = canvas.save();
        int i6 = 0;
        if (isContentView) {
            int childCount = getChildCount();
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && isDrawerView(childAt) && childAt.getHeight() >= height) {
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i7) {
                            i7 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i7, 0, width, getHeight());
            i6 = i7;
        }
        boolean drawChild = super.drawChild(canvas, view, j6);
        canvas.restoreToCount(save);
        float f6 = this.mScrimOpacity;
        if (f6 > 0.0f && isContentView) {
            this.mScrimPaint.setColor((this.mScrimColor & 16777215) | (((int) ((((-16777216) & r0) >>> 24) * f6)) << 24));
            canvas.drawRect(i6, 0.0f, width, getHeight(), this.mScrimPaint);
            return drawChild;
        }
        if (this.mShadowLeftResolved != null && checkDrawerViewAbsoluteGravity(view, 3)) {
            int intrinsicWidth = this.mShadowLeftResolved.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.mLeftDragger.f3626o, TOUCH_SLOP_SENSITIVITY));
            this.mShadowLeftResolved.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.mShadowLeftResolved.setAlpha((int) (max * 255.0f));
            this.mShadowLeftResolved.draw(canvas);
            return drawChild;
        }
        if (this.mShadowRightResolved != null && checkDrawerViewAbsoluteGravity(view, 5)) {
            int intrinsicWidth2 = this.mShadowRightResolved.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.mRightDragger.f3626o, TOUCH_SLOP_SENSITIVITY));
            this.mShadowRightResolved.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.mShadowRightResolved.setAlpha((int) (max2 * 255.0f));
            this.mShadowRightResolved.draw(canvas);
        }
        return drawChild;
    }

    public View findDrawerWithGravity(int i6) {
        WeakHashMap weakHashMap = S.f2213a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if ((getDrawerViewAbsoluteGravity(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public View findOpenDrawer() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((((e) childAt.getLayoutParams()).f5941d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View findVisibleDrawer() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (isDrawerView(childAt) && isDrawerVisible(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.drawerlayout.widget.e, android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.drawerlayout.widget.e, android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams] */
    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            e eVar = (e) layoutParams;
            ?? marginLayoutParams = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) eVar);
            marginLayoutParams.f5938a = 0;
            marginLayoutParams.f5938a = eVar.f5938a;
            return marginLayoutParams;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ?? marginLayoutParams2 = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            marginLayoutParams2.f5938a = 0;
            return marginLayoutParams2;
        }
        return new e(layoutParams);
    }

    public float getDrawerElevation() {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return this.mDrawerElevation;
        }
        return 0.0f;
    }

    public int getDrawerLockMode(int i6) {
        WeakHashMap weakHashMap = S.f2213a;
        int layoutDirection = getLayoutDirection();
        if (i6 == 3) {
            int i7 = this.mLockModeLeft;
            if (i7 != 3) {
                return i7;
            }
            int i8 = layoutDirection == 0 ? this.mLockModeStart : this.mLockModeEnd;
            if (i8 != 3) {
                return i8;
            }
            return 0;
        }
        if (i6 == 5) {
            int i9 = this.mLockModeRight;
            if (i9 != 3) {
                return i9;
            }
            int i10 = layoutDirection == 0 ? this.mLockModeEnd : this.mLockModeStart;
            if (i10 != 3) {
                return i10;
            }
            return 0;
        }
        if (i6 == 8388611) {
            int i11 = this.mLockModeStart;
            if (i11 != 3) {
                return i11;
            }
            int i12 = layoutDirection == 0 ? this.mLockModeLeft : this.mLockModeRight;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i6 != 8388613) {
            return 0;
        }
        int i13 = this.mLockModeEnd;
        if (i13 != 3) {
            return i13;
        }
        int i14 = layoutDirection == 0 ? this.mLockModeRight : this.mLockModeLeft;
        if (i14 != 3) {
            return i14;
        }
        return 0;
    }

    public CharSequence getDrawerTitle(int i6) {
        WeakHashMap weakHashMap = S.f2213a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, getLayoutDirection());
        if (absoluteGravity == 3) {
            return this.mTitleLeft;
        }
        if (absoluteGravity == 5) {
            return this.mTitleRight;
        }
        return null;
    }

    public int getDrawerViewAbsoluteGravity(View view) {
        int i6 = ((e) view.getLayoutParams()).f5938a;
        WeakHashMap weakHashMap = S.f2213a;
        return Gravity.getAbsoluteGravity(i6, getLayoutDirection());
    }

    public float getDrawerViewOffset(View view) {
        return ((e) view.getLayoutParams()).f5939b;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.mStatusBarBackground;
    }

    public boolean isContentView(View view) {
        if (((e) view.getLayoutParams()).f5938a == 0) {
            return CHILDREN_DISALLOW_INTERCEPT;
        }
        return false;
    }

    public boolean isDrawerOpen(View view) {
        if (isDrawerView(view)) {
            if ((((e) view.getLayoutParams()).f5941d & 1) == 1) {
                return CHILDREN_DISALLOW_INTERCEPT;
            }
            return false;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean isDrawerView(View view) {
        int i6 = ((e) view.getLayoutParams()).f5938a;
        WeakHashMap weakHashMap = S.f2213a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, view.getLayoutDirection());
        if ((absoluteGravity & 3) != 0 || (absoluteGravity & 5) != 0) {
            return CHILDREN_DISALLOW_INTERCEPT;
        }
        return false;
    }

    public boolean isDrawerVisible(View view) {
        if (isDrawerView(view)) {
            if (((e) view.getLayoutParams()).f5939b > 0.0f) {
                return CHILDREN_DISALLOW_INTERCEPT;
            }
            return false;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean isOpen() {
        return isDrawerOpen(8388611);
    }

    public void moveDrawerToOffset(View view, float f6) {
        float drawerViewOffset = getDrawerViewOffset(view);
        float width = view.getWidth();
        int i6 = ((int) (width * f6)) - ((int) (drawerViewOffset * width));
        if (!checkDrawerViewAbsoluteGravity(view, 3)) {
            i6 = -i6;
        }
        view.offsetLeftAndRight(i6);
        setDrawerViewOffset(view, f6);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = CHILDREN_DISALLOW_INTERCEPT;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = CHILDREN_DISALLOW_INTERCEPT;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i6;
        super.onDraw(canvas);
        if (this.mDrawStatusBarBackground && this.mStatusBarBackground != null) {
            Object obj = this.mLastInsets;
            if (obj != null) {
                i6 = ((WindowInsets) obj).getSystemWindowInsetTop();
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                this.mStatusBarBackground.setBounds(0, 0, getWidth(), i6);
                this.mStatusBarBackground.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0 != 3) goto L19;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        View i6;
        int actionMasked = motionEvent.getActionMasked();
        boolean r5 = this.mLeftDragger.r(motionEvent) | this.mRightDragger.r(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    V.e eVar = this.mLeftDragger;
                    int length = eVar.f3617d.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length) {
                            break;
                        }
                        if ((eVar.f3622k & (1 << i7)) != 0) {
                            float f6 = eVar.f3618f[i7] - eVar.f3617d[i7];
                            float f7 = eVar.g[i7] - eVar.e[i7];
                            float f8 = (f7 * f7) + (f6 * f6);
                            int i8 = eVar.f3615b;
                            if (f8 > i8 * i8) {
                                g gVar = this.mLeftCallback;
                                gVar.f5950d.removeCallbacks(gVar.f5949c);
                                g gVar2 = this.mRightCallback;
                                gVar2.f5950d.removeCallbacks(gVar2.f5949c);
                                break;
                            }
                        }
                        i7++;
                    }
                }
                z5 = false;
            }
            closeDrawers(CHILDREN_DISALLOW_INTERCEPT);
            this.mChildrenCanceledTouch = false;
            z5 = false;
        } else {
            float x2 = motionEvent.getX();
            float y5 = motionEvent.getY();
            this.mInitialMotionX = x2;
            this.mInitialMotionY = y5;
            if (this.mScrimOpacity > 0.0f && (i6 = this.mLeftDragger.i((int) x2, (int) y5)) != null && isContentView(i6)) {
                z5 = CHILDREN_DISALLOW_INTERCEPT;
            } else {
                z5 = false;
            }
            this.mChildrenCanceledTouch = false;
        }
        if (!r5 && !z5) {
            int childCount = getChildCount();
            int i9 = 0;
            while (true) {
                if (i9 < childCount) {
                    if (((e) getChildAt(i9).getLayoutParams()).f5940c) {
                        break;
                    }
                    i9++;
                } else {
                    if (this.mChildrenCanceledTouch) {
                        break;
                    }
                    return false;
                }
            }
        }
        return CHILDREN_DISALLOW_INTERCEPT;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (i6 == 4 && findVisibleDrawer() != null) {
            keyEvent.startTracking();
            return CHILDREN_DISALLOW_INTERCEPT;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            View findVisibleDrawer = findVisibleDrawer();
            if (findVisibleDrawer != null && getDrawerLockMode(findVisibleDrawer) == 0) {
                closeDrawers();
            }
            if (findVisibleDrawer != null) {
                return CHILDREN_DISALLOW_INTERCEPT;
            }
            return false;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d2, code lost:
    
        r1 = getRootWindowInsets();
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        WindowInsets rootWindowInsets;
        float f6;
        int i10;
        boolean z6;
        int i11;
        this.mInLayout = CHILDREN_DISALLOW_INTERCEPT;
        int i12 = i8 - i6;
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (isContentView(childAt)) {
                    int i14 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                    childAt.layout(i14, ((ViewGroup.MarginLayoutParams) eVar).topMargin, childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        float f7 = measuredWidth;
                        i10 = (-measuredWidth) + ((int) (eVar.f5939b * f7));
                        f6 = (measuredWidth + i10) / f7;
                    } else {
                        float f8 = measuredWidth;
                        f6 = (i12 - r11) / f8;
                        i10 = i12 - ((int) (eVar.f5939b * f8));
                    }
                    if (f6 != eVar.f5939b) {
                        z6 = CHILDREN_DISALLOW_INTERCEPT;
                    } else {
                        z6 = false;
                    }
                    int i15 = eVar.f5938a & 112;
                    if (i15 != 16) {
                        if (i15 != 80) {
                            int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                            childAt.layout(i10, i16, measuredWidth + i10, measuredHeight + i16);
                        } else {
                            int i17 = i9 - i7;
                            childAt.layout(i10, (i17 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i10, i17 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        }
                    } else {
                        int i18 = i9 - i7;
                        int i19 = (i18 - measuredHeight) / 2;
                        int i20 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        if (i19 < i20) {
                            i19 = i20;
                        } else {
                            int i21 = i19 + measuredHeight;
                            int i22 = i18 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                            if (i21 > i22) {
                                i19 = i22 - measuredHeight;
                            }
                        }
                        childAt.layout(i10, i19, measuredWidth + i10, measuredHeight + i19);
                    }
                    if (z6) {
                        setDrawerViewOffset(childAt, f6);
                    }
                    if (eVar.f5939b > 0.0f) {
                        i11 = 0;
                    } else {
                        i11 = 4;
                    }
                    if (childAt.getVisibility() != i11) {
                        childAt.setVisibility(i11);
                    }
                }
            }
        }
        if (sEdgeSizeUsingSystemGestureInsets && rootWindowInsets != null) {
            H.b i23 = p0.h(rootWindowInsets, null).f2283a.i();
            V.e eVar2 = this.mLeftDragger;
            eVar2.f3626o = Math.max(eVar2.f3627p, i23.f1411a);
            V.e eVar3 = this.mRightDragger;
            eVar3.f3626o = Math.max(eVar3.f3627p, i23.f1413c);
        }
        this.mInLayout = false;
        this.mFirstLayout = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i6, int i7) {
        boolean z5;
        int childCount;
        int i8;
        boolean z6;
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (isInEditMode()) {
                if (mode == 0) {
                    size = Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT;
                }
                if (mode2 == 0) {
                    size2 = Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        int i9 = 0;
        if (this.mLastInsets != null) {
            WeakHashMap weakHashMap = S.f2213a;
            if (getFitsSystemWindows()) {
                z5 = CHILDREN_DISALLOW_INTERCEPT;
                WeakHashMap weakHashMap2 = S.f2213a;
                int layoutDirection = getLayoutDirection();
                childCount = getChildCount();
                i8 = 0;
                boolean z7 = false;
                boolean z8 = false;
                while (i8 < childCount) {
                    View childAt = getChildAt(i8);
                    if (childAt.getVisibility() != 8) {
                        e eVar = (e) childAt.getLayoutParams();
                        if (z5) {
                            int absoluteGravity = Gravity.getAbsoluteGravity(eVar.f5938a, layoutDirection);
                            if (childAt.getFitsSystemWindows()) {
                                WindowInsets windowInsets = (WindowInsets) this.mLastInsets;
                                if (absoluteGravity == 3) {
                                    windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), i9, windowInsets.getSystemWindowInsetBottom());
                                } else if (absoluteGravity == 5) {
                                    windowInsets = windowInsets.replaceSystemWindowInsets(i9, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                                }
                                childAt.dispatchApplyWindowInsets(windowInsets);
                            } else {
                                WindowInsets windowInsets2 = (WindowInsets) this.mLastInsets;
                                if (absoluteGravity == 3) {
                                    windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), i9, windowInsets2.getSystemWindowInsetBottom());
                                } else if (absoluteGravity == 5) {
                                    windowInsets2 = windowInsets2.replaceSystemWindowInsets(i9, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                                }
                                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                                ((ViewGroup.MarginLayoutParams) eVar).topMargin = windowInsets2.getSystemWindowInsetTop();
                                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = windowInsets2.getSystemWindowInsetRight();
                                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                            }
                        }
                        if (isContentView(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) eVar).leftMargin) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) eVar).topMargin) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, 1073741824));
                        } else if (isDrawerView(childAt)) {
                            if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
                                float e = I.e(childAt);
                                float f6 = this.mDrawerElevation;
                                if (e != f6) {
                                    I.l(childAt, f6);
                                }
                            }
                            int drawerViewAbsoluteGravity = getDrawerViewAbsoluteGravity(childAt) & 7;
                            if (drawerViewAbsoluteGravity == 3) {
                                z6 = CHILDREN_DISALLOW_INTERCEPT;
                            } else {
                                z6 = false;
                            }
                            if ((z6 && z7) || (!z6 && z8)) {
                                throw new IllegalStateException("Child drawer has absolute gravity " + gravityToString(drawerViewAbsoluteGravity) + " but this DrawerLayout already has a drawer view along that edge");
                            }
                            if (z6) {
                                z7 = CHILDREN_DISALLOW_INTERCEPT;
                            } else {
                                z8 = CHILDREN_DISALLOW_INTERCEPT;
                            }
                            childAt.measure(ViewGroup.getChildMeasureSpec(i6, this.mMinDrawerMargin + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((ViewGroup.MarginLayoutParams) eVar).width), ViewGroup.getChildMeasureSpec(i7, ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, ((ViewGroup.MarginLayoutParams) eVar).height));
                            i8++;
                            i9 = 0;
                        } else {
                            throw new IllegalStateException("Child " + childAt + " at index " + i8 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                        }
                    }
                    i8++;
                    i9 = 0;
                }
            }
        }
        z5 = false;
        WeakHashMap weakHashMap22 = S.f2213a;
        int layoutDirection2 = getLayoutDirection();
        childCount = getChildCount();
        i8 = 0;
        boolean z72 = false;
        boolean z82 = false;
        while (i8 < childCount) {
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View findDrawerWithGravity;
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.f3533k);
        int i6 = fVar.f5942m;
        if (i6 != 0 && (findDrawerWithGravity = findDrawerWithGravity(i6)) != null) {
            openDrawer(findDrawerWithGravity);
        }
        int i7 = fVar.f5943n;
        if (i7 != 3) {
            setDrawerLockMode(i7, 3);
        }
        int i8 = fVar.f5944o;
        if (i8 != 3) {
            setDrawerLockMode(i8, 5);
        }
        int i9 = fVar.f5945p;
        if (i9 != 3) {
            setDrawerLockMode(i9, 8388611);
        }
        int i10 = fVar.f5946q;
        if (i10 != 3) {
            setDrawerLockMode(i10, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        a();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.drawerlayout.widget.f, android.os.Parcelable, U.b] */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        boolean z5;
        ?? bVar = new U.b(super.onSaveInstanceState());
        bVar.f5942m = 0;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            e eVar = (e) getChildAt(i6).getLayoutParams();
            int i7 = eVar.f5941d;
            boolean z6 = CHILDREN_DISALLOW_INTERCEPT;
            if (i7 == 1) {
                z5 = CHILDREN_DISALLOW_INTERCEPT;
            } else {
                z5 = false;
            }
            if (i7 != 2) {
                z6 = false;
            }
            if (z5 || z6) {
                bVar.f5942m = eVar.f5938a;
                break;
            }
        }
        bVar.f5943n = this.mLockModeLeft;
        bVar.f5944o = this.mLockModeRight;
        bVar.f5945p = this.mLockModeStart;
        bVar.f5946q = this.mLockModeEnd;
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (getDrawerLockMode(r7) != 2) goto L20;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.mLeftDragger.k(motionEvent);
        this.mRightDragger.k(motionEvent);
        int action = motionEvent.getAction() & 255;
        boolean z5 = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    closeDrawers(CHILDREN_DISALLOW_INTERCEPT);
                    this.mChildrenCanceledTouch = false;
                }
            } else {
                float x2 = motionEvent.getX();
                float y5 = motionEvent.getY();
                View i6 = this.mLeftDragger.i((int) x2, (int) y5);
                if (i6 != null && isContentView(i6)) {
                    float f6 = x2 - this.mInitialMotionX;
                    float f7 = y5 - this.mInitialMotionY;
                    int i7 = this.mLeftDragger.f3615b;
                    if ((f7 * f7) + (f6 * f6) < i7 * i7) {
                        View findOpenDrawer = findOpenDrawer();
                        if (findOpenDrawer != null) {
                        }
                    }
                }
                z5 = CHILDREN_DISALLOW_INTERCEPT;
                closeDrawers(z5);
            }
        } else {
            float x5 = motionEvent.getX();
            float y6 = motionEvent.getY();
            this.mInitialMotionX = x5;
            this.mInitialMotionY = y6;
            this.mChildrenCanceledTouch = false;
        }
        return CHILDREN_DISALLOW_INTERCEPT;
    }

    public void open() {
        openDrawer(8388611);
    }

    public void openDrawer(View view) {
        openDrawer(view, CHILDREN_DISALLOW_INTERCEPT);
    }

    public void removeDrawerListener(d dVar) {
        List<d> list;
        if (dVar == null || (list = this.mListeners) == null) {
            return;
        }
        list.remove(dVar);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        super.requestDisallowInterceptTouchEvent(z5);
        if (z5) {
            closeDrawers(CHILDREN_DISALLOW_INTERCEPT);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.mInLayout) {
            super.requestLayout();
        }
    }

    public void setChildInsets(Object obj, boolean z5) {
        boolean z6;
        this.mLastInsets = obj;
        this.mDrawStatusBarBackground = z5;
        if (!z5 && getBackground() == null) {
            z6 = CHILDREN_DISALLOW_INTERCEPT;
        } else {
            z6 = false;
        }
        setWillNotDraw(z6);
        requestLayout();
    }

    public void setDrawerElevation(float f6) {
        this.mDrawerElevation = f6;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (isDrawerView(childAt)) {
                float f7 = this.mDrawerElevation;
                WeakHashMap weakHashMap = S.f2213a;
                I.l(childAt, f7);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        if (dVar != null) {
            addDrawerListener(dVar);
        }
    }

    public void setDrawerLockMode(int i6) {
        setDrawerLockMode(i6, 3);
        setDrawerLockMode(i6, 5);
    }

    public void setDrawerShadow(Drawable drawable, int i6) {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return;
        }
        if ((i6 & 8388611) == 8388611) {
            this.mShadowStart = drawable;
        } else if ((i6 & 8388613) == 8388613) {
            this.mShadowEnd = drawable;
        } else if ((i6 & 3) == 3) {
            this.mShadowLeft = drawable;
        } else if ((i6 & 5) != 5) {
            return;
        } else {
            this.mShadowRight = drawable;
        }
        a();
        invalidate();
    }

    public void setDrawerTitle(int i6, CharSequence charSequence) {
        WeakHashMap weakHashMap = S.f2213a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, getLayoutDirection());
        if (absoluteGravity == 3) {
            this.mTitleLeft = charSequence;
        } else if (absoluteGravity == 5) {
            this.mTitleRight = charSequence;
        }
    }

    public void setDrawerViewOffset(View view, float f6) {
        e eVar = (e) view.getLayoutParams();
        if (f6 == eVar.f5939b) {
            return;
        }
        eVar.f5939b = f6;
        dispatchOnDrawerSlide(view, f6);
    }

    public void setScrimColor(int i6) {
        this.mScrimColor = i6;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.mStatusBarBackground = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i6) {
        this.mStatusBarBackground = new ColorDrawable(i6);
        invalidate();
    }

    public void updateDrawerState(int i6, View view) {
        int i7;
        int size;
        int i8 = this.mLeftDragger.f3614a;
        int i9 = this.mRightDragger.f3614a;
        if (i8 != 1 && i9 != 1) {
            i7 = 2;
            if (i8 != 2 && i9 != 2) {
                i7 = 0;
            }
        } else {
            i7 = 1;
        }
        if (view != null && i6 == 0) {
            float f6 = ((e) view.getLayoutParams()).f5939b;
            if (f6 == 0.0f) {
                dispatchOnDrawerClosed(view);
            } else if (f6 == TOUCH_SLOP_SENSITIVITY) {
                dispatchOnDrawerOpened(view);
            }
        }
        if (i7 != this.mDrawerState) {
            this.mDrawerState = i7;
            List<d> list = this.mListeners;
            if (list != null && (size = list.size() - 1) >= 0) {
                this.mListeners.get(size).getClass();
                throw new ClassCastException();
            }
        }
    }

    public void closeDrawer(View view, boolean z5) {
        if (isDrawerView(view)) {
            e eVar = (e) view.getLayoutParams();
            if (this.mFirstLayout) {
                eVar.f5939b = 0.0f;
                eVar.f5941d = 0;
            } else if (z5) {
                eVar.f5941d |= 4;
                if (checkDrawerViewAbsoluteGravity(view, 3)) {
                    this.mLeftDragger.s(view, -view.getWidth(), view.getTop());
                } else {
                    this.mRightDragger.s(view, getWidth(), view.getTop());
                }
            } else {
                moveDrawerToOffset(view, 0.0f);
                updateDrawerState(0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public void closeDrawers(boolean z5) {
        boolean s4;
        int childCount = getChildCount();
        boolean z6 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            e eVar = (e) childAt.getLayoutParams();
            if (isDrawerView(childAt) && (!z5 || eVar.f5940c)) {
                int width = childAt.getWidth();
                if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                    s4 = this.mLeftDragger.s(childAt, -width, childAt.getTop());
                } else {
                    s4 = this.mRightDragger.s(childAt, getWidth(), childAt.getTop());
                }
                z6 |= s4;
                eVar.f5940c = false;
            }
        }
        g gVar = this.mLeftCallback;
        gVar.f5950d.removeCallbacks(gVar.f5949c);
        g gVar2 = this.mRightCallback;
        gVar2.f5950d.removeCallbacks(gVar2.f5949c);
        if (z6) {
            invalidate();
        }
    }

    public void openDrawer(View view, boolean z5) {
        if (isDrawerView(view)) {
            e eVar = (e) view.getLayoutParams();
            if (this.mFirstLayout) {
                eVar.f5939b = TOUCH_SLOP_SENSITIVITY;
                eVar.f5941d = 1;
                c(view, CHILDREN_DISALLOW_INTERCEPT);
                b(view);
            } else if (z5) {
                eVar.f5941d |= 2;
                if (checkDrawerViewAbsoluteGravity(view, 3)) {
                    this.mLeftDragger.s(view, 0, view.getTop());
                } else {
                    this.mRightDragger.s(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                moveDrawerToOffset(view, TOUCH_SLOP_SENSITIVITY);
                updateDrawerState(0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public void setDrawerLockMode(int i6, int i7) {
        View findDrawerWithGravity;
        WeakHashMap weakHashMap = S.f2213a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, getLayoutDirection());
        if (i7 == 3) {
            this.mLockModeLeft = i6;
        } else if (i7 == 5) {
            this.mLockModeRight = i6;
        } else if (i7 == 8388611) {
            this.mLockModeStart = i6;
        } else if (i7 == 8388613) {
            this.mLockModeEnd = i6;
        }
        if (i6 != 0) {
            (absoluteGravity == 3 ? this.mLeftDragger : this.mRightDragger).a();
        }
        if (i6 != 1) {
            if (i6 == 2 && (findDrawerWithGravity = findDrawerWithGravity(absoluteGravity)) != null) {
                openDrawer(findDrawerWithGravity);
                return;
            }
            return;
        }
        View findDrawerWithGravity2 = findDrawerWithGravity(absoluteGravity);
        if (findDrawerWithGravity2 != null) {
            closeDrawer(findDrawerWithGravity2);
        }
    }

    public void setStatusBarBackground(int i6) {
        this.mStatusBarBackground = i6 != 0 ? getContext().getDrawable(i6) : null;
        invalidate();
    }

    public boolean isDrawerVisible(int i6) {
        View findDrawerWithGravity = findDrawerWithGravity(i6);
        if (findDrawerWithGravity != null) {
            return isDrawerVisible(findDrawerWithGravity);
        }
        return false;
    }

    public boolean isDrawerOpen(int i6) {
        View findDrawerWithGravity = findDrawerWithGravity(i6);
        if (findDrawerWithGravity != null) {
            return isDrawerOpen(findDrawerWithGravity);
        }
        return false;
    }

    public void setDrawerShadow(int i6, int i7) {
        setDrawerShadow(getContext().getDrawable(i6), i7);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public int getDrawerLockMode(View view) {
        if (isDrawerView(view)) {
            return getDrawerLockMode(((e) view.getLayoutParams()).f5938a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void setDrawerLockMode(int i6, View view) {
        if (isDrawerView(view)) {
            setDrawerLockMode(i6, ((e) view.getLayoutParams()).f5938a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void closeDrawer(int i6) {
        closeDrawer(i6, CHILDREN_DISALLOW_INTERCEPT);
    }

    public void closeDrawer(int i6, boolean z5) {
        View findDrawerWithGravity = findDrawerWithGravity(i6);
        if (findDrawerWithGravity != null) {
            closeDrawer(findDrawerWithGravity, z5);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i6));
        }
    }

    public void openDrawer(int i6) {
        openDrawer(i6, CHILDREN_DISALLOW_INTERCEPT);
    }

    public void openDrawer(int i6, boolean z5) {
        View findDrawerWithGravity = findDrawerWithGravity(i6);
        if (findDrawerWithGravity != null) {
            openDrawer(findDrawerWithGravity, z5);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i6));
        }
    }
}
