package com.luutinhit.launcher6.appslibrary;

import O.C0078k;
import O.S;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class s extends FrameLayout {
    private final String TAG;
    private View mAppsLibrary;
    private View mBlurLayout;
    private final V.e mDragHelperAppsLibrary;
    private final V.d mDragHelperCallBackAppsLibrary;
    private final V.d mDragHelperCallbackLeft;
    private final V.e mDragHelperLeftPage;
    private View mDragLayer;
    private final C0078k mGestureDetector;
    private int mHeight;
    private int mLeftOfAppsLibrary;
    private int mLeftOfLeftPage;
    private View mLeftPage;
    private p mPanelSlideListener;
    private int mRange;
    private q mStatusAppsLibrary;
    private q mStatusLeftPage;
    private int mWidth;

    public s(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.TAG = "DragLayoutLeftRight";
        q qVar = q.f17754m;
        this.mStatusAppsLibrary = qVar;
        this.mStatusLeftPage = qVar;
        o oVar = new o(0, this);
        this.mDragHelperCallBackAppsLibrary = oVar;
        o oVar2 = new o(1, this);
        this.mDragHelperCallbackLeft = oVar2;
        setWillNotDraw(false);
        this.mGestureDetector = new C0078k(context, new GestureDetector.SimpleOnGestureListener());
        this.mDragHelperAppsLibrary = V.e.h(this, 0.5f, oVar);
        this.mDragHelperLeftPage = V.e.h(this, 0.5f, oVar2);
    }

    public void closeAppsLibrary() {
        closeAppsLibrary(true);
    }

    public void closeLeftPage() {
        closeLeftPage(true);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mDragHelperAppsLibrary.g()) {
            WeakHashMap weakHashMap = S.f2213a;
            postInvalidateOnAnimation();
        }
        if (this.mDragHelperLeftPage.g()) {
            WeakHashMap weakHashMap2 = S.f2213a;
            postInvalidateOnAnimation();
        }
    }

    public q getStatus() {
        int i6 = this.mLeftOfAppsLibrary;
        if (i6 == 0) {
            this.mStatusAppsLibrary = q.f17754m;
        } else if (i6 == this.mRange) {
            this.mStatusAppsLibrary = q.f17753l;
        } else {
            this.mStatusAppsLibrary = q.f17752k;
        }
        return this.mStatusAppsLibrary;
    }

    public q getStatusLeft() {
        int i6 = this.mLeftOfLeftPage;
        if (i6 == 0) {
            this.mStatusLeftPage = q.f17753l;
        } else if (i6 == (-this.mRange)) {
            this.mStatusLeftPage = q.f17754m;
        } else {
            this.mStatusLeftPage = q.f17752k;
        }
        return this.mStatusLeftPage;
    }

    public boolean isAppsLibraryClosed() {
        View view = this.mAppsLibrary;
        if (view != null && this.mWidth - Math.abs(view.getLeft()) == 0) {
            return true;
        }
        return false;
    }

    public boolean isAppsLibraryOpening(int i6) {
        this.mAppsLibrary.getLeft();
        View view = this.mAppsLibrary;
        if (view != null && Math.abs(view.getLeft()) < i6) {
            return true;
        }
        return false;
    }

    public boolean isLayoutRtlSupport() {
        WeakHashMap weakHashMap = S.f2213a;
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public boolean isLeftPageClosed() {
        Math.abs(this.mLeftPage.getLeft());
        View view = this.mLeftPage;
        if (view != null && this.mWidth - Math.abs(view.getLeft()) == 0) {
            return true;
        }
        return false;
    }

    public boolean isLeftPageOpened() {
        this.mLeftPage.getLeft();
        View view = this.mLeftPage;
        if (view != null && Math.abs(view.getLeft()) == 0) {
            return true;
        }
        return false;
    }

    public boolean isLeftPageOpening(int i6) {
        this.mLeftPage.getLeft();
        View view = this.mLeftPage;
        if (view != null && Math.abs(view.getLeft()) < i6) {
            return true;
        }
        return false;
    }

    public void moveToX(int i6, boolean z5) {
        int i7;
        int i8;
        if (z5) {
            if (isLayoutRtlSupport()) {
                i8 = this.mWidth - i6;
            } else {
                i8 = -(this.mWidth + i6);
            }
            this.mLeftPage.layout(i8, 0, this.mWidth + i8, this.mHeight);
            this.mLeftPage.getLeft();
            this.mLeftPage.getAlpha();
            return;
        }
        if (isLayoutRtlSupport()) {
            i7 = -(this.mWidth + i6);
        } else {
            i7 = this.mWidth - i6;
        }
        this.mAppsLibrary.layout(i7, 0, this.mWidth + i7, this.mHeight);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mDragLayer = getChildAt(0);
        this.mBlurLayout = getChildAt(1);
        this.mAppsLibrary = getChildAt(2);
        this.mLeftPage = getChildAt(3);
        this.mDragLayer.setClickable(true);
        this.mAppsLibrary.setClickable(true);
        this.mLeftPage.setClickable(true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 3 && actionMasked != 1) {
            if ((!this.mDragHelperAppsLibrary.r(motionEvent) && !this.mDragHelperLeftPage.r(motionEvent)) || !this.mGestureDetector.f2272a.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        this.mDragHelperAppsLibrary.a();
        this.mDragHelperLeftPage.a();
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        this.mDragLayer.layout(0, 0, this.mWidth, this.mHeight);
        this.mBlurLayout.layout(0, 0, this.mWidth, this.mHeight);
        View view = this.mAppsLibrary;
        view.layout(view.getLeft(), 0, this.mAppsLibrary.getLeft() + this.mWidth, this.mHeight);
        View view2 = this.mLeftPage;
        view2.layout(view2.getLeft(), 0, this.mLeftPage.getLeft() + this.mWidth, this.mHeight);
    }

    @Override // android.view.View
    public void onSizeChanged(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        super.onSizeChanged(i6, i7, i8, i9);
        this.mWidth = this.mDragLayer.getMeasuredWidth();
        this.mHeight = this.mDragLayer.getMeasuredHeight();
        this.mRange = this.mWidth;
        if (isLayoutRtlSupport()) {
            i10 = -this.mWidth;
        } else {
            i10 = this.mWidth;
        }
        this.mLeftOfAppsLibrary = i10;
        if (isLayoutRtlSupport()) {
            i11 = this.mWidth;
        } else {
            i11 = -this.mWidth;
        }
        this.mLeftOfLeftPage = i11;
        this.mDragLayer.layout(0, 0, this.mWidth, this.mHeight);
        this.mBlurLayout.layout(0, 0, this.mWidth, this.mHeight);
        View view = this.mAppsLibrary;
        int i12 = this.mLeftOfAppsLibrary;
        view.layout(i12, 0, this.mWidth + i12, this.mHeight);
        View view2 = this.mLeftPage;
        int i13 = this.mLeftOfLeftPage;
        view2.layout(i13, 0, this.mWidth + i13, this.mHeight);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            this.mDragHelperAppsLibrary.k(motionEvent);
            this.mDragHelperLeftPage.k(motionEvent);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public void openAppsLibrary() {
        openAppsLibrary(true);
    }

    public void openLeftPage() {
        openLeftPage(true);
    }

    public void setPanelSlideListener(p pVar) {
    }

    public void closeAppsLibrary(boolean z5) {
        boolean isLayoutRtlSupport = isLayoutRtlSupport();
        if (z5) {
            if (this.mDragHelperAppsLibrary.s(this.mAppsLibrary, isLayoutRtlSupport ? -this.mRange : this.mRange, 0)) {
                WeakHashMap weakHashMap = S.f2213a;
                postInvalidateOnAnimation();
                return;
            }
            return;
        }
        View view = this.mAppsLibrary;
        int i6 = this.mRange;
        if (isLayoutRtlSupport) {
            i6 = -i6;
        }
        view.layout(i6, 0, isLayoutRtlSupport ? 0 : this.mRange * 2, this.mHeight);
    }

    public void closeLeftPage(boolean z5) {
        boolean isLayoutRtlSupport = isLayoutRtlSupport();
        if (z5) {
            if (this.mDragHelperLeftPage.s(this.mLeftPage, isLayoutRtlSupport ? this.mRange : -this.mRange, 0)) {
                this.mLeftPage.getLeft();
                WeakHashMap weakHashMap = S.f2213a;
                postInvalidateOnAnimation();
                return;
            }
            return;
        }
        View view = this.mLeftPage;
        int i6 = this.mRange;
        if (!isLayoutRtlSupport) {
            i6 = -i6;
        }
        view.layout(i6, 0, isLayoutRtlSupport ? this.mRange * 2 : 0, this.mHeight);
    }

    public void openAppsLibrary(boolean z5) {
        if (z5) {
            if (this.mDragHelperAppsLibrary.s(this.mAppsLibrary, 0, 0)) {
                WeakHashMap weakHashMap = S.f2213a;
                postInvalidateOnAnimation();
                return;
            }
            return;
        }
        this.mAppsLibrary.layout(0, 0, this.mWidth, this.mHeight);
        isLayoutRtlSupport();
    }

    public void openLeftPage(boolean z5) {
        if (z5) {
            if (this.mDragHelperLeftPage.s(this.mLeftPage, 0, 0)) {
                WeakHashMap weakHashMap = S.f2213a;
                postInvalidateOnAnimation();
                return;
            }
            return;
        }
        this.mLeftPage.layout(0, 0, this.mWidth, this.mHeight);
        isLayoutRtlSupport();
    }
}
