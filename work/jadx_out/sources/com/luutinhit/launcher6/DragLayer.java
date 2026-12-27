package com.luutinhit.launcher6;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Keep;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import g3.C1771d;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import l3.C1893f;
import m3.InterfaceC1961i;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;

@Keep
/* loaded from: classes.dex */
public class DragLayer extends InsertAbleFrameLayout {
    public static final int ANIMATION_END_DISAPPEAR = 0;
    public static final int ANIMATION_END_REMAIN_VISIBLE = 2;
    private static final int SCRIM_COLOR = 0;
    private static final String TAG = "DragLayer";
    View mAnchorView;
    int mAnchorViewInitialScrollX;
    private float mBackgroundAlpha;
    private int mChildCountOnLastUpdate;
    private final TimeInterpolator mCubicEaseOutInterpolator;
    private ViewOnKeyListenerC1570f mCurrentResizeFrame;
    C1563d0 mDragController;
    private boolean mDrawExcludedIconOnTop;
    private ValueAnimator mDropAnim;
    C1632o0 mDropView;
    private View mExcludedFolderIcon;
    private boolean mFolderBackdropCaptureEnabled;
    private boolean mFolderBackdropFrozen;
    private final C1583i0 mFolderBackdropHolder;
    private InterfaceC1587j0 mFolderBackdropListener;
    private View mFolderBackdropTarget;
    private float mFolderScreenBlurProgress;
    private final Rect mHitRect;
    private boolean mHoverPointClosesFolder;
    private boolean mInScrollArea;
    private boolean mIsRecordingBackdrop;
    private boolean mIsRecordingOverlayFolder;
    private final boolean mIsRtl;
    private Launcher mLauncher;
    private final Drawable mLeftHoverDrawable;
    private final Drawable mLeftHoverDrawableActive;
    private float mOverlayFolderBlurProgress;
    private View mOverlayUnderlyingFolder;
    private View mOverlayView;
    private boolean mRealWarmupBlur;
    private boolean mRealWarmupLiveGlass;
    private int mRealWarmupStep;
    private final ArrayList<ViewOnKeyListenerC1570f> mResizeFrames;
    private final Drawable mRightHoverDrawable;
    private final Drawable mRightHoverDrawableActive;
    private final Rect mScrollChildPosition;
    private final Runnable mShaderWarmupNextStepRunnable;
    private final Runnable mShaderWarmupReleaseRunnable;
    private boolean mShowPageHints;
    private final int[] mTmpXY;
    private int mTopViewIndex;
    private InterfaceC1591k0 mTouchCompleteListener;
    private int mXDown;
    private int mYDown;

    /* loaded from: classes.dex */
    public static class LayoutParams extends C1552a1 {

        /* renamed from: b, reason: collision with root package name */
        public int f16728b;

        /* renamed from: c, reason: collision with root package name */
        public int f16729c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f16730d;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f16730d = false;
        }

        @Keep
        public int getHeight() {
            return ((FrameLayout.LayoutParams) this).height;
        }

        @Keep
        public int getWidth() {
            return ((FrameLayout.LayoutParams) this).width;
        }

        @Keep
        public int getX() {
            return this.f16728b;
        }

        @Keep
        public int getY() {
            return this.f16729c;
        }

        @Keep
        public void setHeight(int i6) {
            ((FrameLayout.LayoutParams) this).height = i6;
        }

        @Keep
        public void setWidth(int i6) {
            ((FrameLayout.LayoutParams) this).width = i6;
        }

        @Keep
        public void setX(int i6) {
            this.f16728b = i6;
        }

        @Keep
        public void setY(int i6) {
            this.f16729c = i6;
        }
    }

    public DragLayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTmpXY = new int[2];
        this.mResizeFrames = new ArrayList<>();
        this.mDropAnim = null;
        this.mCubicEaseOutInterpolator = new DecelerateInterpolator(1.5f);
        this.mDropView = null;
        this.mAnchorViewInitialScrollX = 0;
        this.mAnchorView = null;
        this.mHoverPointClosesFolder = false;
        this.mHitRect = new Rect();
        this.mChildCountOnLastUpdate = -1;
        this.mBackgroundAlpha = 0.0f;
        this.mScrollChildPosition = new Rect();
        this.mFolderBackdropCaptureEnabled = false;
        this.mFolderBackdropTarget = null;
        this.mOverlayUnderlyingFolder = null;
        this.mExcludedFolderIcon = null;
        this.mFolderBackdropListener = null;
        this.mFolderScreenBlurProgress = 0.0f;
        this.mOverlayFolderBlurProgress = 0.0f;
        this.mFolderBackdropFrozen = false;
        this.mDrawExcludedIconOnTop = true;
        this.mIsRecordingBackdrop = false;
        this.mRealWarmupStep = -1;
        this.mRealWarmupBlur = false;
        this.mRealWarmupLiveGlass = false;
        final int i6 = 0;
        this.mShaderWarmupNextStepRunnable = new Runnable(this) { // from class: com.luutinhit.launcher6.e0

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ DragLayer f18015l;

            {
                this.f18015l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i6) {
                    case 0:
                        this.f18015l.lambda$new$0();
                        return;
                    default:
                        this.f18015l.lambda$new$1();
                        return;
                }
            }
        };
        final int i7 = 1;
        this.mShaderWarmupReleaseRunnable = new Runnable(this) { // from class: com.luutinhit.launcher6.e0

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ DragLayer f18015l;

            {
                this.f18015l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i7) {
                    case 0:
                        this.f18015l.lambda$new$0();
                        return;
                    default:
                        this.f18015l.lambda$new$1();
                        return;
                }
            }
        };
        this.mIsRecordingOverlayFolder = false;
        setMotionEventSplittingEnabled(false);
        setChildrenDrawingOrderEnabled(true);
        this.mFolderBackdropHolder = Build.VERSION.SDK_INT >= 31 ? new C1583i0() : null;
        Resources resources = getResources();
        this.mLeftHoverDrawable = context.getDrawable(R.drawable.page_hover_left);
        this.mRightHoverDrawable = context.getDrawable(R.drawable.page_hover_right);
        this.mLeftHoverDrawableActive = context.getDrawable(R.drawable.page_hover_left_active);
        this.mRightHoverDrawableActive = context.getDrawable(R.drawable.page_hover_right_active);
        this.mIsRtl = f3.z(resources);
    }

    private void drawPageHints(Canvas canvas) {
        int i6;
        int i7;
        Drawable drawable;
        Drawable drawable2;
        if (this.mShowPageHints) {
            Workspace workspace = this.mLauncher.getWorkspace();
            int measuredWidth = getMeasuredWidth();
            int nextPage = workspace.getNextPage();
            if (this.mIsRtl) {
                i6 = nextPage + 1;
            } else {
                i6 = nextPage - 1;
            }
            CellLayout cellLayout = (CellLayout) workspace.getChildAt(i6);
            if (this.mIsRtl) {
                i7 = nextPage - 1;
            } else {
                i7 = nextPage + 1;
            }
            CellLayout cellLayout2 = (CellLayout) workspace.getChildAt(i7);
            if (cellLayout != null && cellLayout.f16660s) {
                if (this.mInScrollArea && cellLayout.getIsDragOverlapping()) {
                    drawable2 = this.mLeftHoverDrawableActive;
                } else {
                    drawable2 = this.mLeftHoverDrawable;
                }
                drawable2.setBounds(0, this.mScrollChildPosition.top, drawable2.getIntrinsicWidth(), this.mScrollChildPosition.bottom);
                drawable2.draw(canvas);
            }
            if (cellLayout2 != null && cellLayout2.f16660s) {
                if (this.mInScrollArea && cellLayout2.getIsDragOverlapping()) {
                    drawable = this.mRightHoverDrawableActive;
                } else {
                    drawable = this.mRightHoverDrawable;
                }
                int intrinsicWidth = measuredWidth - drawable.getIntrinsicWidth();
                Rect rect = this.mScrollChildPosition;
                drawable.setBounds(intrinsicWidth, rect.top, measuredWidth, rect.bottom);
                drawable.draw(canvas);
            }
        }
    }

    private void finishRealOverlayWarmup(boolean z5) {
        C1583i0 c1583i0;
        removeCallbacks(this.mShaderWarmupNextStepRunnable);
        removeCallbacks(this.mShaderWarmupReleaseRunnable);
        this.mRealWarmupStep = -1;
        if (Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null) {
            c1583i0.c();
            if (z5 && !this.mFolderBackdropCaptureEnabled) {
                this.mFolderBackdropHolder.a();
            }
        }
    }

    private boolean handleTouchDown(MotionEvent motionEvent, boolean z5) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        float f6;
        float f7;
        float f8;
        Rect rect = this.mHitRect;
        int x2 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        ArrayList<ViewOnKeyListenerC1570f> arrayList = this.mResizeFrames;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            ViewOnKeyListenerC1570f viewOnKeyListenerC1570f = arrayList.get(i6);
            i6++;
            ViewOnKeyListenerC1570f viewOnKeyListenerC1570f2 = viewOnKeyListenerC1570f;
            viewOnKeyListenerC1570f2.getHitRect(rect);
            if (rect.contains(x2, y5)) {
                int left = x2 - viewOnKeyListenerC1570f2.getLeft();
                int top = y5 - viewOnKeyListenerC1570f2.getTop();
                int i7 = viewOnKeyListenerC1570f2.f18205H;
                if ((i7 & 1) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((i7 & 2) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                int i8 = viewOnKeyListenerC1570f2.f18226u;
                if (left < i8 && z6) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                viewOnKeyListenerC1570f2.f18231z = z8;
                if (left > viewOnKeyListenerC1570f2.getWidth() - i8 && z6) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                viewOnKeyListenerC1570f2.f18198A = z9;
                if (top < viewOnKeyListenerC1570f2.f18214Q + i8 && z7) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                viewOnKeyListenerC1570f2.f18199B = z10;
                if (top > (viewOnKeyListenerC1570f2.getHeight() - i8) + viewOnKeyListenerC1570f2.f18215R && z7) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                viewOnKeyListenerC1570f2.f18200C = z11;
                if (!viewOnKeyListenerC1570f2.f18231z && !viewOnKeyListenerC1570f2.f18198A && !viewOnKeyListenerC1570f2.f18199B && !z11) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                viewOnKeyListenerC1570f2.f18201D = viewOnKeyListenerC1570f2.getMeasuredWidth();
                viewOnKeyListenerC1570f2.f18202E = viewOnKeyListenerC1570f2.getMeasuredHeight();
                viewOnKeyListenerC1570f2.f18203F = viewOnKeyListenerC1570f2.getLeft();
                viewOnKeyListenerC1570f2.f18204G = viewOnKeyListenerC1570f2.getTop();
                if (z12) {
                    ImageView imageView = viewOnKeyListenerC1570f2.f18220o;
                    float f9 = 0.0f;
                    if (viewOnKeyListenerC1570f2.f18231z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    imageView.setAlpha(f6);
                    ImageView imageView2 = viewOnKeyListenerC1570f2.f18221p;
                    if (viewOnKeyListenerC1570f2.f18198A) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    imageView2.setAlpha(f7);
                    ImageView imageView3 = viewOnKeyListenerC1570f2.f18222q;
                    if (viewOnKeyListenerC1570f2.f18199B) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.0f;
                    }
                    imageView3.setAlpha(f8);
                    ImageView imageView4 = viewOnKeyListenerC1570f2.f18223r;
                    if (viewOnKeyListenerC1570f2.f18200C) {
                        f9 = 1.0f;
                    }
                    imageView4.setAlpha(f9);
                }
                if (z12) {
                    this.mCurrentResizeFrame = viewOnKeyListenerC1570f2;
                    this.mXDown = x2;
                    this.mYDown = y5;
                    requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
        }
        Folder openFolder = this.mLauncher.getWorkspace().getOpenFolder();
        if (openFolder != null && z5) {
            if (openFolder.f16855a0 && !isEventOverFolderTextRegion(openFolder, motionEvent)) {
                openFolder.O();
                return true;
            }
            if (!isEventOverFolder(openFolder, motionEvent) && !isOpenFloatingMenu()) {
                if (isInAccessibleDrag()) {
                    return !isEventOverDropTargetBar(motionEvent);
                }
                this.mLauncher.closeFolder();
                return true;
            }
        }
        return false;
    }

    private boolean handleTouchDownEditMenu(MotionEvent motionEvent, boolean z5) {
        n3.j editMenu = this.mLauncher.getEditMenu();
        if (editMenu != null && isOpenEditMenu() && z5 && !isEventOverEditMenu(editMenu, motionEvent)) {
            this.mLauncher.closeEditMenu();
            return true;
        }
        return false;
    }

    private boolean handleTouchDownFloatingMenu(MotionEvent motionEvent, boolean z5) {
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e floatingMenu = this.mLauncher.getFloatingMenu();
        if (floatingMenu != null && isOpenFloatingMenu() && z5 && !isEventOverFloatingMenu(floatingMenu, motionEvent)) {
            this.mLauncher.closeFloatingMenu();
            return true;
        }
        return false;
    }

    private static void invalidateLiquidGlassSubtree(View view) {
        if (view != null) {
            if (view instanceof LiquidGlassView) {
                view.invalidate();
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    invalidateLiquidGlassSubtree(viewGroup.getChildAt(i6));
                }
            }
        }
    }

    private boolean isEventOverDropTargetBar(MotionEvent motionEvent) {
        return this.mHitRect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private boolean isEventOverEditMenu(n3.j jVar, MotionEvent motionEvent) {
        getDescendantRectRelativeToSelf(jVar, this.mHitRect);
        return this.mHitRect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private boolean isEventOverFloatingMenu(SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e, MotionEvent motionEvent) {
        getDescendantRectRelativeToSelf(sharedPreferencesOnSharedPreferenceChangeListenerC2135e, this.mHitRect);
        return this.mHitRect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private boolean isEventOverFolder(Folder folder, MotionEvent motionEvent) {
        getDescendantRectRelativeToSelf(folder, this.mHitRect);
        return this.mHitRect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private boolean isEventOverFolderTextRegion(Folder folder, MotionEvent motionEvent) {
        getDescendantRectRelativeToSelf(folder.getEditTextRegion(), this.mHitRect);
        return this.mHitRect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private boolean isInAccessibleDrag() {
        C1771d c1771d = T1.b().f17369f;
        if (c1771d != null && c1771d.f21515m != null) {
            return true;
        }
        return false;
    }

    private static boolean isViewOrDescendant(View view, View view2) {
        if (view != null && view2 != null) {
            while (view != null) {
                if (view == view2) {
                    return true;
                }
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (this.mRealWarmupStep >= 0 && !this.mFolderBackdropCaptureEnabled) {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        finishRealOverlayWarmup(true);
        invalidate();
    }

    private void sendTapOutsideFolderAccessibilityEvent(boolean z5) {
        int i6;
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            if (z5) {
                i6 = R.string.folder_tap_to_rename;
            } else {
                i6 = R.string.folder_tap_to_close;
            }
            AccessibilityEvent obtain = AccessibilityEvent.obtain(8);
            onInitializeAccessibilityEvent(obtain);
            obtain.getText().add(getContext().getString(i6));
            accessibilityManager.sendAccessibilityEvent(obtain);
        }
    }

    private void updateChildIndices() {
        this.mTopViewIndex = -1;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof C1632o0) {
                this.mTopViewIndex = i6;
            }
        }
        this.mChildCountOnLastUpdate = childCount;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList<View> arrayList) {
        if (this.mLauncher.isShaking()) {
            return;
        }
        Folder openFolder = this.mLauncher.getWorkspace().getOpenFolder();
        if (openFolder != null) {
            arrayList.add(openFolder);
        } else {
            super.addChildrenForAccessibility(arrayList);
        }
    }

    public void addResizeFrame(AbstractC1584i1 abstractC1584i1, C1553a2 c1553a2, CellLayout cellLayout) {
        ViewOnKeyListenerC1570f viewOnKeyListenerC1570f = new ViewOnKeyListenerC1570f(getContext(), c1553a2, cellLayout, this);
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.f16730d = true;
        addView(viewOnKeyListenerC1570f, layoutParams);
        this.mResizeFrames.add(viewOnKeyListenerC1570f);
        viewOnKeyListenerC1570f.c(false);
    }

    public void animateView(C1632o0 c1632o0, Rect rect, Rect rect2, float f6, float f7, float f8, float f9, float f10, int i6, Interpolator interpolator, Interpolator interpolator2, Runnable runnable, int i7, View view) {
        int i8;
        float hypot = (float) Math.hypot(rect2.left - rect.left, rect2.top - rect.top);
        Resources resources = getResources();
        float integer = resources.getInteger(R.integer.config_dropAnimMaxDist);
        if (i6 < 0) {
            int integer2 = resources.getInteger(R.integer.config_dropAnimMaxDuration);
            if (hypot < integer) {
                integer2 = (int) (this.mCubicEaseOutInterpolator.getInterpolation(hypot / integer) * integer2);
            }
            i8 = Math.max(integer2, resources.getInteger(R.integer.config_dropAnimMinDuration));
        } else {
            i8 = i6;
        }
        animateView(c1632o0, new C1571f0(this, c1632o0, interpolator2, interpolator, f7, c1632o0.getScaleX(), f8, f9, f10, f6, c1632o0.getAlpha(), rect, rect2), i8, (interpolator2 == null || interpolator == null) ? this.mCubicEaseOutInterpolator : null, runnable, i7, view);
    }

    public void animateViewIntoPosition(C1632o0 c1632o0, int[] iArr, float f6, float f7, float f8, int i6, Runnable runnable, int i7) {
        Rect rect = new Rect();
        getViewRectRelativeToSelf(c1632o0, rect);
        animateViewIntoPosition(c1632o0, rect.left, rect.top, iArr[0], iArr[1], f6, 1.0f, 1.0f, f7, f8, runnable, i6, i7, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View view) {
        super.bringChildToFront(view);
        View view2 = this.mOverlayView;
        if (view != view2 && view2 != null) {
            view2.bringToFront();
        }
        updateChildIndices();
    }

    @Override // com.luutinhit.launcher6.InsertAbleFrameLayout, android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void clearAllResizeFrames() {
        if (this.mResizeFrames.size() > 0) {
            ArrayList<ViewOnKeyListenerC1570f> arrayList = this.mResizeFrames;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                ViewOnKeyListenerC1570f viewOnKeyListenerC1570f = arrayList.get(i6);
                i6++;
                ViewOnKeyListenerC1570f viewOnKeyListenerC1570f2 = viewOnKeyListenerC1570f;
                viewOnKeyListenerC1570f2.b(true);
                viewOnKeyListenerC1570f2.requestLayout();
                removeView(viewOnKeyListenerC1570f2);
            }
            this.mResizeFrames.clear();
        }
    }

    public void clearAnimatedView() {
        ValueAnimator valueAnimator = this.mDropAnim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        C1632o0 c1632o0 = this.mDropView;
        if (c1632o0 != null) {
            C1563d0 c1563d0 = this.mDragController;
            c1563d0.getClass();
            c1632o0.b();
            if (c1632o0.getParent() != null) {
                c1632o0.f19038q.removeView(c1632o0);
            }
            if (c1563d0.f17977k.f19063l) {
                ArrayList arrayList = new ArrayList(c1563d0.f17979m);
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((InterfaceC1559c0) obj).C();
                }
            }
        }
        this.mDropView = null;
        invalidate();
    }

    public void dismissOverlayView() {
        removeView(this.mOverlayView);
    }

    /* JADX WARN: Code restructure failed: missing block: B:216:0x0759, code lost:
    
        if (r8 != 0) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x075d, code lost:
    
        r10 = r3.save();
        r2 = r8 - 1;
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0764, code lost:
    
        if (r4 < 0) goto L512;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0766, code lost:
    
        r5 = r9[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0768, code lost:
    
        if (r4 != r2) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x076a, code lost:
    
        r6 = r48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0770, code lost:
    
        r3.translate(r5.getLeft() - r6.getScrollX(), r5.getTop() - r6.getScrollY());
        r5 = r5.getMatrix();
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x078f, code lost:
    
        if (r5.isIdentity() != false) goto L513;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0791, code lost:
    
        r3.concat(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0798, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x076c, code lost:
    
        r6 = r9[r4 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0795, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0796, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x07e3, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x07e6, code lost:
    
        r9[r3] = null;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x07eb, code lost:
    
        r2.restoreToCount(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x07ee, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x079b, code lost:
    
        r7 = java.lang.Math.round(java.lang.Math.min(1.0f, r0) * 255.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x07a9, code lost:
    
        if (r7 >= 255) goto L393;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x07b4, code lost:
    
        r2 = r49;
        r0 = r28;
        r12 = r30;
        r11 = r35;
        r13 = r42;
        r14 = r44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x07c3, code lost:
    
        r2.saveLayerAlpha(0.0f, 0.0f, r35.getWidth(), r35.getHeight(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x07d4, code lost:
    
        r11.draw(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x07d7, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x07d8, code lost:
    
        if (r3 >= r8) goto L516;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x07da, code lost:
    
        r9[r3] = null;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x07df, code lost:
    
        r2.restoreToCount(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x07c7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x07c9, code lost:
    
        r2 = r3;
        r0 = r28;
        r12 = r30;
        r11 = r35;
        r13 = r42;
        r14 = r44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x07e6 A[LOOP:5: B:233:0x07e4->B:234:0x07e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06a9 A[Catch: all -> 0x06b8, TRY_ENTER, TryCatch #3 {all -> 0x06b8, blocks: (B:315:0x06a9, B:317:0x06d3, B:318:0x06d8, B:323:0x06bd, B:324:0x06cc), top: B:313:0x06a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06d3 A[Catch: all -> 0x06b8, TryCatch #3 {all -> 0x06b8, blocks: (B:315:0x06a9, B:317:0x06d3, B:318:0x06d8, B:323:0x06bd, B:324:0x06cc), top: B:313:0x06a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x02e6  */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r48v0, types: [com.luutinhit.launcher6.DragLayer, android.widget.FrameLayout, android.view.View, android.view.ViewGroup] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchDraw(Canvas canvas) {
        C1583i0 c1583i0;
        View view;
        View view2;
        boolean z5;
        InterfaceC1961i interfaceC1961i;
        RecordingCanvas beginRecording;
        int i6;
        long j6;
        int i7;
        int i8;
        long j7;
        View view3;
        int i9;
        long j8;
        int i10;
        View view4;
        int i11;
        int i12;
        float f6;
        boolean z6;
        int i13;
        float f7;
        boolean z7;
        int i14;
        int i15;
        int i16;
        boolean z8;
        boolean z9;
        int i17;
        boolean z10;
        boolean z11;
        boolean z12;
        View view5;
        View view6;
        long j9;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z13;
        boolean z14;
        float alpha;
        long j10;
        boolean z15;
        InterfaceC1961i interfaceC1961i2;
        RecordingCanvas beginRecording2;
        int i22;
        View view7;
        RenderNode renderNode;
        RenderNode renderNode2;
        long j11;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        int i23;
        RenderNode renderNode3;
        RecordingCanvas beginRecording3;
        boolean z20;
        boolean z21;
        Launcher launcher;
        C1893f blurWallpaperProvider;
        Bitmap bitmap;
        int i24;
        int i25;
        int i26;
        if (this.mFolderBackdropCaptureEnabled && (view = this.mFolderBackdropTarget) != null && view.getParent() == this && Build.VERSION.SDK_INT >= 31 && this.mFolderBackdropHolder != null && canvas.isHardwareAccelerated()) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                View view8 = this.mOverlayUnderlyingFolder;
                if (view8 != null && view8.getParent() == this && this.mOverlayUnderlyingFolder.isAttachedToWindow()) {
                    view2 = this.mOverlayUnderlyingFolder;
                } else {
                    view2 = null;
                }
                C1583i0 c1583i02 = this.mFolderBackdropHolder;
                View view9 = this.mFolderBackdropTarget;
                View view10 = this.mExcludedFolderIcon;
                boolean z22 = this.mDrawExcludedIconOnTop;
                float f8 = this.mBackgroundAlpha;
                c1583i02.getClass();
                int childCount = getChildCount();
                long drawingTime = getDrawingTime();
                int i27 = -1;
                int i28 = 0;
                while (true) {
                    if (i28 < childCount) {
                        View childAt = getChildAt(getChildDrawingOrder(childCount, i28));
                        if (childAt == view9) {
                            break;
                        }
                        if (view2 != null && childAt == view2) {
                            i27 = i28;
                        }
                        i28++;
                    } else {
                        i28 = childCount;
                        break;
                    }
                }
                if (view2 != null && i27 >= 0 && i27 < i28) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    i27 = i28;
                }
                boolean z23 = z5;
                int i29 = 0;
                int i30 = 0;
                while (i29 < i27) {
                    View childAt2 = getChildAt(getChildDrawingOrder(childCount, i29));
                    if (childAt2 != null && childAt2 != view9 && childAt2 != view2) {
                        i26 = i29;
                        if (!(childAt2 instanceof C1632o0) && childAt2 != this.mOverlayView && !(childAt2 instanceof BlurScreenLayout) && !(childAt2 instanceof BlurWallpaperBackground)) {
                            i30++;
                        }
                    } else {
                        i26 = i29;
                    }
                    i29 = i26 + 1;
                }
                float f9 = width;
                int i31 = i28;
                long j12 = drawingTime;
                int d6 = Up.d(2, f9, 0.5f);
                float f10 = height;
                int d7 = Up.d(2, f10, 0.5f);
                float f11 = d6;
                float f12 = f11 / f9;
                float f13 = d7;
                float f14 = f13 / f10;
                float f15 = f9 / f11;
                float f16 = f10 / f13;
                View view11 = view9;
                if (c1583i02.f18349t != width || c1583i02.f18350u != height) {
                    c1583i02.f18349t = width;
                    c1583i02.f18350u = height;
                    a5.a.l(c1583i02.f18332a, width, height);
                    c1583i02.f18332a.setClipToBounds(false);
                    a5.a.l(c1583i02.f18333b, d6, d7);
                    c1583i02.f18333b.setClipToBounds(false);
                    a5.a.l(c1583i02.f18334c, d6, d7);
                    c1583i02.f18334c.setClipToBounds(false);
                    c1583i02.f18313D = true;
                    c1583i02.f18352w = -1L;
                    c1583i02.f18353x = -1L;
                    c1583i02.f18322M = true;
                    c1583i02.f18319J = -1L;
                    c1583i02.f18320K = -1L;
                    c1583i02.f18328S = -1L;
                    c1583i02.f18330U = -1;
                    c1583i02.f18331V = -1;
                }
                if (c1583i02.f18355z != f8 || c1583i02.f18310A != i27 || c1583i02.f18311B != i30) {
                    c1583i02.f18355z = f8;
                    c1583i02.f18310A = i27;
                    c1583i02.f18311B = i30;
                    c1583i02.f18313D = true;
                }
                if (!c1583i02.f18313D && a5.a.q(c1583i02.f18332a)) {
                    i6 = d6;
                    j6 = j12;
                    view3 = view10;
                } else {
                    ?? r22 = view10;
                    if (!z23 && (r22 instanceof InterfaceC1961i)) {
                        interfaceC1961i = (InterfaceC1961i) r22;
                    } else {
                        interfaceC1961i = null;
                    }
                    if (interfaceC1961i != null) {
                        interfaceC1961i.setSuppressDrawForCapture(true);
                    }
                    this.mIsRecordingBackdrop = true;
                    beginRecording = c1583i02.f18332a.beginRecording(width, height);
                    if (f8 > 0.0f) {
                        try {
                            beginRecording.drawColor(((int) (f8 * 255.0f)) << 24);
                        } finally {
                            c1583i02.f18332a.endRecording();
                            this.mIsRecordingBackdrop = false;
                            if (interfaceC1961i != null) {
                                interfaceC1961i.setSuppressDrawForCapture(false);
                            }
                        }
                    }
                    int i32 = 0;
                    while (i32 < i27) {
                        View childAt3 = getChildAt(getChildDrawingOrder(childCount, i32));
                        int i33 = d6;
                        if (childAt3 != null) {
                            View view12 = view11;
                            if (childAt3 != view12 && childAt3 != view2) {
                                view11 = view12;
                                if (!(childAt3 instanceof C1632o0) && childAt3 != this.mOverlayView && !(childAt3 instanceof BlurScreenLayout) && !(childAt3 instanceof BlurWallpaperBackground) && (childAt3.getVisibility() == 0 || childAt3.getAnimation() != null)) {
                                    i7 = i32;
                                    i8 = i27;
                                    j7 = j12;
                                    drawChildForBackdrop(beginRecording, childAt3, j7);
                                    j12 = j7;
                                    i32 = i7 + 1;
                                    i27 = i8;
                                    d6 = i33;
                                }
                            } else {
                                view11 = view12;
                            }
                        }
                        i7 = i32;
                        i8 = i27;
                        j7 = j12;
                        j12 = j7;
                        i32 = i7 + 1;
                        i27 = i8;
                        d6 = i33;
                    }
                    i6 = d6;
                    j6 = j12;
                    c1583i02.f18332a.endRecording();
                    this.mIsRecordingBackdrop = false;
                    if (interfaceC1961i != null) {
                        interfaceC1961i.setSuppressDrawForCapture(false);
                    }
                    c1583i02.f18312C = true;
                    c1583i02.f18313D = false;
                    c1583i02.f18351v++;
                    view3 = r22;
                }
                int i34 = 0;
                boolean z24 = false;
                while (true) {
                    i9 = i31;
                    if (i34 >= i9) {
                        break;
                    }
                    View childAt4 = getChildAt(getChildDrawingOrder(childCount, i34));
                    int i35 = i34;
                    if ((childAt4 instanceof BlurWallpaperBackground) && ((childAt4.getVisibility() == 0 || childAt4.getAnimation() != null) && childAt4.getAlpha() > 0.005f)) {
                        drawChildForBackdrop(canvas, childAt4, j6);
                        z24 = true;
                    }
                    i31 = i9;
                    i34 = i35 + 1;
                }
                Canvas canvas2 = canvas;
                if (!z24 && c1583i02.f18354y > 0.01f && (launcher = this.mLauncher) != null && launcher.getBlurWallpaperProvider() != null && (bitmap = (blurWallpaperProvider = this.mLauncher.getBlurWallpaperProvider()).g) != null && !bitmap.isRecycled()) {
                    i10 = d7;
                    int round = Math.round(c1583i02.f18354y * 255.0f);
                    i11 = i9;
                    int width2 = bitmap.getWidth();
                    i12 = childCount;
                    int height2 = bitmap.getHeight();
                    if (width2 <= 0 || height2 <= 0) {
                        j8 = j6;
                        view4 = view2;
                    } else {
                        if (blurWallpaperProvider.m() > 0) {
                            j8 = j6;
                            i24 = blurWallpaperProvider.m();
                        } else {
                            j8 = j6;
                            i24 = width;
                        }
                        if (blurWallpaperProvider.l() > 0) {
                            i25 = blurWallpaperProvider.l();
                        } else {
                            i25 = height;
                        }
                        view4 = view2;
                        getLocationOnScreen(c1583i02.f18347r);
                        c1583i02.f18346q.reset();
                        c1583i02.f18346q.setScale(i24 / width2, i25 / height2);
                        c1583i02.f18346q.postTranslate(blurWallpaperProvider.f22320l - c1583i02.f18347r[0], blurWallpaperProvider.f22321m - c1583i02.f18347r[1]);
                        c1583i02.f18345p.setAlpha(Math.max(0, Math.min(255, round)));
                        canvas2.drawBitmap(bitmap, c1583i02.f18346q, c1583i02.f18345p);
                        f6 = c1583i02.f18354y;
                        if (f6 <= 0.01f) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z6) {
                            i13 = Math.round(0.25f * f6 * 255.0f);
                        } else {
                            i13 = 0;
                        }
                        if (z6) {
                            if (c1583i02.f18315F) {
                                c1583i02.f18333b.setUseCompositingLayer(false, null);
                                z21 = false;
                                c1583i02.f18315F = false;
                            } else {
                                z21 = false;
                            }
                            if (c1583i02.f18314E) {
                                c1583i02.f18333b.setRenderEffect(null);
                                c1583i02.f18314E = z21;
                            }
                            if (c1583i02.f18317H) {
                                c1583i02.f18334c.setUseCompositingLayer(false, null);
                                c1583i02.f18317H = z21;
                            }
                            if (c1583i02.f18316G) {
                                c1583i02.f18334c.setRenderEffect(null);
                                c1583i02.f18316G = z21;
                            }
                            a5.a.k(c1583i02.f18333b);
                            a5.a.k(c1583i02.f18334c);
                            a5.a.j(canvas2, c1583i02.f18332a);
                            f7 = f6;
                            z7 = z6;
                            i14 = i6;
                            i17 = i10;
                            z8 = z22;
                            i16 = i11;
                        } else {
                            if (f6 < 0.35f) {
                                a5.a.j(canvas2, c1583i02.f18332a);
                                RenderNode renderNode4 = c1583i02.f18333b;
                                RenderNode renderNode5 = c1583i02.f18332a;
                                z7 = z6;
                                f7 = f6;
                                i14 = i6;
                                if (c1583i02.f18352w != c1583i02.f18351v) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                i15 = i10;
                                i16 = i11;
                                c1583i02.d(renderNode4, renderNode5, i14, i15, f12, f14, z12, 6, false, false);
                                c1583i02.f18352w = c1583i02.f18351v;
                                c1583i02.f18333b.setAlpha(Math.min(1.0f, f7 / 0.35f));
                                canvas2.save();
                                canvas2.scale(f15, f16);
                                a5.a.j(canvas2, c1583i02.f18333b);
                                canvas2.restore();
                                z8 = z22;
                            } else {
                                f7 = f6;
                                z7 = z6;
                                i14 = i6;
                                i15 = i10;
                                i16 = i11;
                                if (f7 < 0.995f) {
                                    RenderNode renderNode6 = c1583i02.f18333b;
                                    RenderNode renderNode7 = c1583i02.f18332a;
                                    z8 = z22;
                                    if (c1583i02.f18352w != c1583i02.f18351v) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    c1583i02.d(renderNode6, renderNode7, i14, i15, f12, f14, z10, 6, false, false);
                                    c1583i02.f18352w = c1583i02.f18351v;
                                    a5.a.k(c1583i02.f18333b);
                                    canvas2.save();
                                    canvas2.scale(f15, f16);
                                    a5.a.j(canvas2, c1583i02.f18333b);
                                    canvas2.restore();
                                    RenderNode renderNode8 = c1583i02.f18334c;
                                    RenderNode renderNode9 = c1583i02.f18332a;
                                    if (c1583i02.f18353x != c1583i02.f18351v) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    c1583i02.d(renderNode8, renderNode9, i14, i15, f12, f14, z11, 24, false, true);
                                    c1583i02.f18353x = c1583i02.f18351v;
                                    c1583i02.f18334c.setAlpha(Math.min(1.0f, (f7 - 0.35f) / 0.65f));
                                    canvas2.save();
                                    canvas2.scale(f15, f16);
                                    a5.a.j(canvas2, c1583i02.f18334c);
                                    canvas2.restore();
                                } else {
                                    z8 = z22;
                                    RenderNode renderNode10 = c1583i02.f18334c;
                                    RenderNode renderNode11 = c1583i02.f18332a;
                                    if (c1583i02.f18353x != c1583i02.f18351v) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    c1583i02.d(renderNode10, renderNode11, i14, i15, f12, f14, z9, 24, false, true);
                                    i17 = i15;
                                    c1583i02.f18353x = c1583i02.f18351v;
                                    a5.a.k(c1583i02.f18334c);
                                    canvas2.save();
                                    canvas2.scale(f15, f16);
                                    a5.a.j(canvas2, c1583i02.f18334c);
                                    canvas2.restore();
                                }
                            }
                            i17 = i15;
                        }
                        if (i13 > 0) {
                            canvas2.drawColor(i13 << 24);
                        }
                        if (!z23) {
                            if (c1583i02.f18335d == null) {
                                RenderNode n2 = AbstractC1579h0.n();
                                c1583i02.f18335d = n2;
                                n2.setClipToBounds(false);
                                c1583i02.f18322M = true;
                            }
                            if (c1583i02.e == null) {
                                RenderNode x2 = AbstractC1579h0.x();
                                c1583i02.e = x2;
                                x2.setClipToBounds(false);
                                j10 = -1;
                                c1583i02.f18319J = -1L;
                                z15 = false;
                                c1583i02.f18323N = false;
                            } else {
                                j10 = -1;
                                z15 = false;
                            }
                            if (c1583i02.f18336f == null) {
                                RenderNode z25 = AbstractC1579h0.z();
                                c1583i02.f18336f = z25;
                                z25.setClipToBounds(false);
                                c1583i02.f18320K = j10;
                                c1583i02.f18325P = z15;
                            }
                            if (c1583i02.g == null) {
                                RenderNode B5 = AbstractC1579h0.B();
                                c1583i02.g = B5;
                                B5.setClipToBounds(false);
                                c1583i02.f18328S = j10;
                            }
                            a5.a.l(c1583i02.f18335d, width, height);
                            a5.a.l(c1583i02.e, i14, i17);
                            a5.a.l(c1583i02.f18336f, i14, i17);
                            a5.a.l(c1583i02.g, width, height);
                            RenderNode renderNode12 = c1583i02.f18335d;
                            RenderNode renderNode13 = c1583i02.e;
                            RenderNode renderNode14 = c1583i02.f18336f;
                            RenderNode renderNode15 = c1583i02.g;
                            if (renderNode12 != null && renderNode13 != null && renderNode14 != null && renderNode15 != null) {
                                if (!c1583i02.f18322M && a5.a.q(renderNode12)) {
                                    view5 = view3;
                                    i22 = i17;
                                    view7 = view4;
                                    renderNode = renderNode14;
                                    long j13 = j8;
                                    renderNode2 = renderNode15;
                                    j11 = j13;
                                } else {
                                    if (view3 instanceof InterfaceC1961i) {
                                        interfaceC1961i2 = (InterfaceC1961i) view3;
                                    } else {
                                        interfaceC1961i2 = null;
                                    }
                                    view5 = view3;
                                    if (interfaceC1961i2 != null) {
                                        interfaceC1961i2.setSuppressDrawForCapture(true);
                                    }
                                    this.mIsRecordingOverlayFolder = true;
                                    beginRecording2 = renderNode12.beginRecording(width, height);
                                    try {
                                        if (view4.getVisibility() == 0 || view4.getAnimation() != null) {
                                            i22 = i17;
                                            view7 = view4;
                                            renderNode = renderNode14;
                                            long j14 = j8;
                                            renderNode2 = renderNode15;
                                            j11 = j14;
                                            drawChildForBackdrop(beginRecording2, view7, j11);
                                        } else {
                                            i22 = i17;
                                            view7 = view4;
                                            renderNode = renderNode14;
                                            long j15 = j8;
                                            renderNode2 = renderNode15;
                                            j11 = j15;
                                        }
                                        renderNode12.endRecording();
                                        this.mIsRecordingOverlayFolder = false;
                                        if (interfaceC1961i2 != null) {
                                            interfaceC1961i2.setSuppressDrawForCapture(false);
                                        }
                                        c1583i02.f18322M = false;
                                        c1583i02.f18318I++;
                                    } finally {
                                        renderNode12.endRecording();
                                        this.mIsRecordingOverlayFolder = false;
                                        if (interfaceC1961i2 != null) {
                                            interfaceC1961i2.setSuppressDrawForCapture(false);
                                        }
                                    }
                                }
                                float f17 = c1583i02.f18321L;
                                if (f17 <= 0.01f) {
                                    if (c1583i02.f18324O) {
                                        renderNode13.setUseCompositingLayer(false, null);
                                        z20 = false;
                                        c1583i02.f18324O = false;
                                    } else {
                                        z20 = false;
                                    }
                                    if (c1583i02.f18323N) {
                                        renderNode13.setRenderEffect(null);
                                        c1583i02.f18323N = z20;
                                    }
                                    if (c1583i02.f18326Q) {
                                        renderNode.setUseCompositingLayer(false, null);
                                        c1583i02.f18326Q = z20;
                                    }
                                    if (c1583i02.f18325P) {
                                        renderNode.setRenderEffect(null);
                                        c1583i02.f18325P = z20;
                                    }
                                    a5.a.k(renderNode13);
                                    a5.a.k(renderNode);
                                    canvas2 = canvas;
                                    a5.a.j(canvas2, renderNode12);
                                    view6 = view7;
                                    j9 = j11;
                                } else {
                                    canvas2 = canvas;
                                    if (f17 < 0.35f) {
                                        a5.a.j(canvas2, renderNode12);
                                        view6 = view7;
                                        j9 = j11;
                                        if (c1583i02.f18319J != c1583i02.f18318I) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        c1583i02.d(renderNode13, renderNode12, i14, i22, f12, f14, z19, 6, true, false);
                                        c1583i02.f18319J = c1583i02.f18318I;
                                        renderNode13.setAlpha(Math.min(1.0f, f17 / 0.35f));
                                        canvas2.save();
                                        canvas2.scale(f15, f16);
                                        a5.a.j(canvas2, renderNode13);
                                        canvas2.restore();
                                    } else {
                                        view6 = view7;
                                        j9 = j11;
                                        int i36 = i22;
                                        if (f17 < 0.995f) {
                                            if (c1583i02.f18319J != c1583i02.f18318I) {
                                                z17 = true;
                                            } else {
                                                z17 = false;
                                            }
                                            c1583i02.d(renderNode13, renderNode12, i14, i36, f12, f14, z17, 6, true, false);
                                            c1583i02.f18319J = c1583i02.f18318I;
                                            a5.a.k(renderNode13);
                                            canvas2.save();
                                            canvas2.scale(f15, f16);
                                            a5.a.j(canvas2, renderNode13);
                                            canvas2.restore();
                                            if (c1583i02.f18320K != c1583i02.f18318I) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            RenderNode renderNode16 = renderNode;
                                            c1583i02.d(renderNode16, renderNode12, i14, i36, f12, f14, z18, 24, true, true);
                                            c1583i02.f18320K = c1583i02.f18318I;
                                            renderNode16.setAlpha(Math.min(1.0f, (f17 - 0.35f) / 0.65f));
                                            canvas2.save();
                                            canvas2.scale(f15, f16);
                                            a5.a.j(canvas2, renderNode16);
                                            canvas2.restore();
                                        } else {
                                            RenderNode renderNode17 = renderNode;
                                            if (c1583i02.f18320K != c1583i02.f18318I) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            c1583i02.d(renderNode17, renderNode12, i14, i36, f12, f14, z16, 24, true, true);
                                            c1583i02.f18320K = c1583i02.f18318I;
                                            a5.a.k(renderNode17);
                                            canvas2.save();
                                            canvas2.scale(f15, f16);
                                            a5.a.j(canvas2, renderNode17);
                                            canvas2.restore();
                                        }
                                    }
                                }
                                try {
                                    if (z7) {
                                        if (f7 >= 0.995f) {
                                            i23 = 2;
                                        } else if (f7 >= 0.35f) {
                                            i23 = 1;
                                        }
                                        if (c1583i02.f18328S == c1583i02.f18351v || c1583i02.f18329T != c1583i02.f18318I || c1583i02.f18330U != i23 || c1583i02.f18331V != i13 || !a5.a.q(renderNode2)) {
                                            renderNode3 = renderNode2;
                                            beginRecording3 = renderNode3.beginRecording(width, height);
                                            if (i23 != 2) {
                                                beginRecording3.save();
                                                beginRecording3.scale(f15, f16);
                                                beginRecording3.drawRenderNode(c1583i02.f18334c);
                                                beginRecording3.restore();
                                            } else if (i23 == 1) {
                                                beginRecording3.save();
                                                beginRecording3.scale(f15, f16);
                                                beginRecording3.drawRenderNode(c1583i02.f18333b);
                                                beginRecording3.restore();
                                            } else {
                                                beginRecording3.drawRenderNode(c1583i02.f18332a);
                                            }
                                            if (i13 > 0) {
                                                beginRecording3.drawColor(i13 << 24);
                                            }
                                            beginRecording3.drawRenderNode(renderNode12);
                                            renderNode3.endRecording();
                                            c1583i02.f18328S = c1583i02.f18351v;
                                            c1583i02.f18329T = c1583i02.f18318I;
                                            c1583i02.f18330U = i23;
                                            c1583i02.f18331V = i13;
                                            c1583i02.f18327R++;
                                        }
                                    }
                                    if (i23 != 2) {
                                    }
                                    if (i13 > 0) {
                                    }
                                    beginRecording3.drawRenderNode(renderNode12);
                                    renderNode3.endRecording();
                                    c1583i02.f18328S = c1583i02.f18351v;
                                    c1583i02.f18329T = c1583i02.f18318I;
                                    c1583i02.f18330U = i23;
                                    c1583i02.f18331V = i13;
                                    c1583i02.f18327R++;
                                } finally {
                                    renderNode3.endRecording();
                                }
                                i23 = 0;
                                if (c1583i02.f18328S == c1583i02.f18351v) {
                                }
                                renderNode3 = renderNode2;
                                beginRecording3 = renderNode3.beginRecording(width, height);
                            } else {
                                view5 = view3;
                                view6 = view4;
                                j9 = j8;
                            }
                        } else {
                            view5 = view3;
                            view6 = view4;
                            j9 = j8;
                            RenderNode renderNode18 = c1583i02.f18335d;
                            if (renderNode18 != null && a5.a.q(renderNode18)) {
                                c1583i02.b();
                            }
                        }
                        if (z8 && view5 != null && view5.isAttachedToWindow() && view5.getVisibility() == 0) {
                            alpha = view5.getAlpha();
                            if (alpha > 0.005f) {
                                View view13 = view5;
                                int i37 = 0;
                                while (true) {
                                    View[] viewArr = c1583i02.f18348s;
                                    if (view13 == null || view13 == this || i37 >= viewArr.length) {
                                        break;
                                    }
                                    int i38 = i37 + 1;
                                    viewArr[i37] = view13;
                                    Object parent = view13.getParent();
                                    if (parent instanceof View) {
                                        view13 = (View) parent;
                                    } else {
                                        view13 = null;
                                    }
                                    i37 = i38;
                                }
                            }
                        }
                        Canvas canvas3 = canvas2;
                        View view14 = view6;
                        i18 = i12;
                        i19 = i16;
                        long j16 = j9;
                        for (i20 = 0; i20 < i19; i20++) {
                            View childAt5 = getChildAt(getChildDrawingOrder(i18, i20));
                            if (!z23 || childAt5 != view14) {
                                if (childAt5 != this.mOverlayView && !(childAt5 instanceof C1632o0)) {
                                    z13 = false;
                                } else {
                                    z13 = true;
                                }
                                if (childAt5 instanceof BlurScreenLayout) {
                                    BlurScreenLayout blurScreenLayout = (BlurScreenLayout) childAt5;
                                    if (blurScreenLayout.getBackground() != null || blurScreenLayout.f16554u != null || (blurScreenLayout.f16549p && blurScreenLayout.f16550q > 0)) {
                                        z14 = true;
                                        if ((!z13 || z14) && (childAt5.getVisibility() == 0 || childAt5.getAnimation() != null)) {
                                            drawChildForBackdrop(canvas3, childAt5, j16);
                                        }
                                    }
                                }
                                z14 = false;
                                if (!z13) {
                                }
                                drawChildForBackdrop(canvas3, childAt5, j16);
                            }
                        }
                        for (i21 = i19; i21 < i18; i21++) {
                            View childAt6 = getChildAt(getChildDrawingOrder(i18, i21));
                            if (childAt6 != null && (childAt6.getVisibility() == 0 || childAt6.getAnimation() != null)) {
                                drawChildForBackdrop(canvas3, childAt6, j16);
                            }
                        }
                        return;
                    }
                } else {
                    j8 = j6;
                    i10 = d7;
                    view4 = view2;
                    i11 = i9;
                    i12 = childCount;
                }
                f6 = c1583i02.f18354y;
                if (f6 <= 0.01f) {
                }
                if (!z6) {
                }
                if (z6) {
                }
                if (i13 > 0) {
                }
                if (!z23) {
                }
                if (z8) {
                    alpha = view5.getAlpha();
                    if (alpha > 0.005f) {
                    }
                }
                Canvas canvas32 = canvas2;
                View view142 = view6;
                i18 = i12;
                i19 = i16;
                long j162 = j9;
                while (i20 < i19) {
                }
                while (i21 < i18) {
                }
                return;
            }
        }
        float f18 = this.mBackgroundAlpha;
        if (f18 > 0.0f) {
            canvas.drawColor(((int) (f18 * 255.0f)) << 24);
        }
        super.dispatchDraw(canvas);
        if (this.mRealWarmupStep >= 0 && !this.mFolderBackdropCaptureEnabled && Build.VERSION.SDK_INT >= 31 && this.mFolderBackdropHolder != null && canvas.isHardwareAccelerated()) {
            int width3 = getWidth();
            int height3 = getHeight();
            if (width3 > 0 && height3 > 0) {
                int i39 = this.mRealWarmupStep;
                if (this.mFolderBackdropHolder.f(this, canvas, width3, height3, i39, this.mRealWarmupBlur, this.mRealWarmupLiveGlass)) {
                    this.mRealWarmupStep = i39 + 1;
                    postOnAnimation(this.mShaderWarmupNextStepRunnable);
                } else {
                    this.mRealWarmupStep = -1;
                    removeCallbacks(this.mShaderWarmupReleaseRunnable);
                    postDelayed(this.mShaderWarmupReleaseRunnable, 120L);
                }
            }
        }
        if (!this.mFolderBackdropCaptureEnabled && Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null && c1583i0.f18312C && this.mRealWarmupStep < 0 && !c1583i0.f18344o) {
            c1583i0.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.mDragController.f17973f && !super.dispatchKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchUnhandledMove(View view, int i6) {
        View view2 = this.mDragController.f17982p;
        if (view2 != null && view2.dispatchUnhandledMove(view, i6)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j6) {
        boolean drawChild = super.drawChild(canvas, view, j6);
        if (view instanceof Workspace) {
            drawPageHints(canvas);
        }
        return drawChild;
    }

    public void drawChildForBackdrop(Canvas canvas, View view, long j6) {
        drawChild(canvas, view, j6);
    }

    public View getAnimatedView() {
        return this.mDropView;
    }

    public float getBackgroundAlpha() {
        return this.mBackgroundAlpha;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i6, int i7) {
        if (this.mChildCountOnLastUpdate != i6) {
            updateChildIndices();
        }
        int i8 = this.mTopViewIndex;
        if (i8 != -1) {
            if (i7 == i6 - 1) {
                return i8;
            }
            if (i7 >= i8) {
                return i7 + 1;
            }
        }
        return i7;
    }

    public float getDescendantCoordRelativeToSelf(View view, int[] iArr) {
        return getDescendantCoordRelativeToSelf(view, iArr, false);
    }

    public float getDescendantRectRelativeToSelf(View view, Rect rect) {
        int[] iArr = this.mTmpXY;
        iArr[0] = 0;
        iArr[1] = 0;
        float descendantCoordRelativeToSelf = getDescendantCoordRelativeToSelf(view, iArr);
        int[] iArr2 = this.mTmpXY;
        int i6 = iArr2[0];
        rect.set(i6, iArr2[1], (int) ((view.getMeasuredWidth() * descendantCoordRelativeToSelf) + i6), (int) ((view.getMeasuredHeight() * descendantCoordRelativeToSelf) + this.mTmpXY[1]));
        return descendantCoordRelativeToSelf;
    }

    public long getEffectiveBackdropGeneration() {
        C1583i0 c1583i0;
        RenderNode renderNode;
        if (Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null) {
            if (this.mOverlayUnderlyingFolder != null && (renderNode = c1583i0.g) != null && a5.a.q(renderNode)) {
                return this.mFolderBackdropHolder.f18327R;
            }
            return this.mFolderBackdropHolder.f18351v;
        }
        return 0L;
    }

    public RenderNode getEffectiveBackdropNode() {
        C1583i0 c1583i0;
        RenderNode renderNode;
        if (this.mFolderBackdropCaptureEnabled && !this.mIsRecordingBackdrop && !this.mIsRecordingOverlayFolder && (c1583i0 = this.mFolderBackdropHolder) != null) {
            if (this.mOverlayUnderlyingFolder != null && (renderNode = c1583i0.g) != null && a5.a.q(renderNode)) {
                return this.mFolderBackdropHolder.g;
            }
            if (this.mFolderBackdropHolder.e()) {
                return this.mFolderBackdropHolder.f18332a;
            }
            return null;
        }
        return null;
    }

    public long getFolderBackdropGeneration() {
        C1583i0 c1583i0;
        if (Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null) {
            return c1583i0.f18351v;
        }
        return 0L;
    }

    public RenderNode getFolderBackdropNode() {
        C1583i0 c1583i0;
        if (this.mFolderBackdropCaptureEnabled && !this.mIsRecordingBackdrop && (c1583i0 = this.mFolderBackdropHolder) != null && c1583i0.e()) {
            return this.mFolderBackdropHolder.f18332a;
        }
        return null;
    }

    public float getLocationInDragLayer(View view, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        return getDescendantCoordRelativeToSelf(view, iArr);
    }

    public float getOverlayFolderBlurProgress() {
        return this.mOverlayFolderBlurProgress;
    }

    public void getViewRectRelativeToSelf(View view, Rect rect) {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i6 = iArr[0];
        int i7 = iArr[1];
        view.getLocationInWindow(iArr);
        int i8 = iArr[0] - i6;
        int i9 = iArr[1] - i7;
        rect.set(i8, i9, view.getMeasuredWidth() + i8, view.getMeasuredHeight() + i9);
    }

    public boolean hasOverlayUnderlyingFolder() {
        View view;
        if (this.mFolderBackdropCaptureEnabled && (view = this.mOverlayUnderlyingFolder) != null && view.getParent() == this) {
            return true;
        }
        return false;
    }

    public boolean hasResizeFrames() {
        if (this.mResizeFrames.size() > 0) {
            return true;
        }
        return false;
    }

    public boolean hasValidFolderBackdropNode() {
        C1583i0 c1583i0;
        if (this.mFolderBackdropCaptureEnabled && Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null && c1583i0.e()) {
            return true;
        }
        return false;
    }

    public void hidePageHints() {
        this.mShowPageHints = false;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        C1583i0 c1583i0;
        C1583i0 c1583i02;
        ViewParent invalidateChildInParent = super.invalidateChildInParent(iArr, rect);
        if (!this.mIsRecordingBackdrop && !this.mIsRecordingOverlayFolder && this.mFolderBackdropCaptureEnabled && this.mFolderBackdropTarget != null && (!this.mFolderBackdropFrozen || Build.VERSION.SDK_INT < 31 || (c1583i02 = this.mFolderBackdropHolder) == null || !c1583i02.e())) {
            if (Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null) {
                if (this.mOverlayUnderlyingFolder != null) {
                    c1583i0.f18322M = true;
                } else {
                    c1583i0.f18313D = true;
                }
            }
            InterfaceC1587j0 interfaceC1587j0 = this.mFolderBackdropListener;
            if (interfaceC1587j0 != null) {
                interfaceC1587j0.b();
            }
        }
        return invalidateChildInParent;
    }

    public void invalidateExcludedIconOverlay() {
        if (this.mExcludedFolderIcon != null && this.mFolderBackdropCaptureEnabled) {
            invalidate();
        }
    }

    public boolean isBackdropTarget(View view) {
        if (this.mFolderBackdropCaptureEnabled && this.mFolderBackdropTarget == view) {
            return true;
        }
        return false;
    }

    public boolean isBackdropTargetFloatingMenu() {
        if (this.mFolderBackdropCaptureEnabled && (this.mFolderBackdropTarget instanceof SharedPreferencesOnSharedPreferenceChangeListenerC2135e)) {
            return true;
        }
        return false;
    }

    public boolean isFolderBackdropCaptureEnabled() {
        if (this.mFolderBackdropCaptureEnabled && Build.VERSION.SDK_INT >= 31 && this.mFolderBackdropHolder != null) {
            return true;
        }
        return false;
    }

    public boolean isOpenEditMenu() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof n3.j) {
                return true;
            }
        }
        return false;
    }

    public boolean isOpenFloatingMenu() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof SharedPreferencesOnSharedPreferenceChangeListenerC2135e) {
                return true;
            }
        }
        return false;
    }

    public boolean isOverlayUnderlyingFolder(View view) {
        if (this.mFolderBackdropCaptureEnabled && view != null && this.mOverlayUnderlyingFolder == view && !this.mIsRecordingBackdrop) {
            return true;
        }
        return false;
    }

    public boolean isRecordingBackdrop() {
        return this.mIsRecordingBackdrop;
    }

    public float mapCoordInSelfToDescendent(View view, int[] iArr) {
        View view2;
        Rect rect = f3.f18250a;
        ArrayList arrayList = new ArrayList();
        float[] fArr = {iArr[0], iArr[1]};
        while (view != this) {
            arrayList.add(view);
            view = (View) view.getParent();
        }
        arrayList.add(this);
        Matrix matrix = new Matrix();
        float f6 = 1.0f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            View view3 = (View) arrayList.get(size);
            if (size > 0) {
                view2 = (View) arrayList.get(size - 1);
            } else {
                view2 = null;
            }
            fArr[0] = fArr[0] + view3.getScrollX();
            fArr[1] = fArr[1] + view3.getScrollY();
            if (view2 != null) {
                fArr[0] = fArr[0] - view2.getLeft();
                fArr[1] = fArr[1] - view2.getTop();
                view2.getMatrix().invert(matrix);
                matrix.mapPoints(fArr);
                f6 = view2.getScaleX() * f6;
            }
        }
        iArr[0] = Math.round(fArr[0]);
        iArr[1] = Math.round(fArr[1]);
        return f6;
    }

    @Override // com.luutinhit.launcher6.InsertAbleFrameLayout, android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        super.onChildViewAdded(view, view2);
        View view3 = this.mOverlayView;
        if (view3 != null) {
            view3.bringToFront();
        }
        updateChildIndices();
    }

    @Override // com.luutinhit.launcher6.InsertAbleFrameLayout, android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        updateChildIndices();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        View view3;
        C1583i0 c1583i0;
        C1583i0 c1583i02;
        C1583i0 c1583i03;
        super.onDescendantInvalidated(view, view2);
        if (!this.mIsRecordingBackdrop && !this.mIsRecordingOverlayFolder && this.mFolderBackdropCaptureEnabled && (view3 = this.mFolderBackdropTarget) != null) {
            View view4 = this.mOverlayUnderlyingFolder;
            if (view4 != null && view == view4) {
                View view5 = this.mExcludedFolderIcon;
                if (view5 == null || !isViewOrDescendant(view2, view5)) {
                    if (Build.VERSION.SDK_INT >= 31 && (c1583i03 = this.mFolderBackdropHolder) != null) {
                        c1583i03.f18322M = true;
                        invalidate();
                    }
                    InterfaceC1587j0 interfaceC1587j0 = this.mFolderBackdropListener;
                    if (interfaceC1587j0 != null) {
                        interfaceC1587j0.b();
                        return;
                    }
                    return;
                }
                return;
            }
            if (view != view3 && !(view instanceof C1632o0) && !(view instanceof BlurScreenLayout) && !(view instanceof BlurWallpaperBackground)) {
                View view6 = this.mExcludedFolderIcon;
                if (view6 == null || !isViewOrDescendant(view2, view6)) {
                    if (!this.mFolderBackdropFrozen || Build.VERSION.SDK_INT < 31 || (c1583i02 = this.mFolderBackdropHolder) == null || !c1583i02.e()) {
                        if (Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null) {
                            c1583i0.f18313D = true;
                            invalidate();
                        }
                        InterfaceC1587j0 interfaceC1587j02 = this.mFolderBackdropListener;
                        if (interfaceC1587j02 != null) {
                            interfaceC1587j02.b();
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C1583i0 c1583i0;
        KeyEvent.Callback callback = this.mExcludedFolderIcon;
        if (callback instanceof InterfaceC1961i) {
            ((InterfaceC1961i) callback).setSuppressDrawForCapture(false);
        }
        this.mFolderBackdropCaptureEnabled = false;
        this.mFolderBackdropFrozen = false;
        this.mDrawExcludedIconOnTop = true;
        this.mFolderBackdropTarget = null;
        this.mOverlayUnderlyingFolder = null;
        this.mExcludedFolderIcon = null;
        this.mFolderBackdropListener = null;
        finishRealOverlayWarmup(true);
        this.mFolderScreenBlurProgress = 0.0f;
        this.mOverlayFolderBlurProgress = 0.0f;
        if (Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null) {
            c1583i0.a();
        }
        super.onDetachedFromWindow();
    }

    public void onEnterScrollArea(int i6) {
        this.mInScrollArea = true;
        invalidate();
    }

    public void onExitScrollArea() {
        this.mInScrollArea = false;
        invalidate();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        Folder openFolder;
        AccessibilityManager accessibilityManager;
        boolean z5;
        Launcher launcher = this.mLauncher;
        if (launcher != null && launcher.getWorkspace() != null && (openFolder = this.mLauncher.getWorkspace().getOpenFolder()) != null && (accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility")) != null && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7) {
                if (action == 9) {
                    if (!isEventOverFolder(openFolder, motionEvent) && (!isInAccessibleDrag() || !isEventOverDropTargetBar(motionEvent))) {
                        sendTapOutsideFolderAccessibilityEvent(openFolder.f16855a0);
                        this.mHoverPointClosesFolder = true;
                        return true;
                    }
                    this.mHoverPointClosesFolder = false;
                    return false;
                }
            } else {
                if (!isEventOverFolder(openFolder, motionEvent) && (!isInAccessibleDrag() || !isEventOverDropTargetBar(motionEvent))) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (!z5 && !this.mHoverPointClosesFolder) {
                    sendTapOutsideFolderAccessibilityEvent(openFolder.f16855a0);
                    this.mHoverPointClosesFolder = true;
                    return true;
                }
                if (!z5) {
                    return true;
                }
                this.mHoverPointClosesFolder = false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        if (handleTouchDown(r8, true) != false) goto L17;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Launcher launcher = this.mLauncher;
        if (launcher == null || !launcher.isWidgetConfigOverlayShowing()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (!handleTouchDownFloatingMenu(motionEvent, true)) {
                    if (!handleTouchDownEditMenu(motionEvent, true)) {
                    }
                }
            } else if (action == 1 || action == 3) {
                InterfaceC1591k0 interfaceC1591k0 = this.mTouchCompleteListener;
                if (interfaceC1591k0 != null) {
                    C1553a2 c1553a2 = (C1553a2) interfaceC1591k0;
                    V1.l lVar = c1553a2.f17563l;
                    if (!lVar.f3710b) {
                        lVar.c();
                        c1553a2.removeCallbacks(c1553a2.f17560K);
                        if (!c1553a2.f17565n.showingFloatingMenu) {
                            c1553a2.a();
                        }
                    }
                }
                this.mTouchCompleteListener = null;
            }
            if (hasResizeFrames()) {
                clearAllResizeFrames();
                return true;
            }
            C1563d0 c1563d0 = this.mDragController;
            if (c1563d0.g) {
                return false;
            }
            if (c1563d0.f17968A == null) {
                c1563d0.f17968A = VelocityTracker.obtain();
            }
            c1563d0.f17968A.addMovement(motionEvent);
            int action2 = motionEvent.getAction();
            int[] h6 = c1563d0.h(motionEvent.getX(), motionEvent.getY());
            int i6 = h6[0];
            int i7 = h6[1];
            if (action2 != 0) {
                if (action2 != 1) {
                    if (action2 == 3) {
                        c1563d0.a();
                    }
                } else {
                    c1563d0.f17989w = System.currentTimeMillis();
                    if (c1563d0.f17973f) {
                        C1636p0 c1636p0 = c1563d0.f17977k;
                        InterfaceC1624m0 interfaceC1624m0 = c1636p0.f19059h;
                        DeleteDropTarget.D(c1636p0.g);
                        c1563d0.e(i6, i7);
                    }
                    c1563d0.f();
                }
            } else {
                c1563d0.f17974h = i6;
                c1563d0.f17975i = i7;
                c1563d0.f17986t = null;
            }
            return c1563d0.f17973f;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        try {
            super.onLayout(z5, i6, i7, i8, i9);
        } catch (Throwable th) {
            th = th;
        }
        try {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof LayoutParams) {
                        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                        if (layoutParams2.f16730d) {
                            int i11 = layoutParams2.f16728b;
                            childAt.layout(i11, layoutParams2.f16729c, childAt.getMeasuredWidth() + i11, layoutParams2.f16729c + childAt.getMeasuredHeight());
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            th.getMessage();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        Folder openFolder = this.mLauncher.getWorkspace().getOpenFolder();
        if (openFolder != null) {
            if (view == openFolder) {
                return super.onRequestSendAccessibilityEvent(view, accessibilityEvent);
            }
            if (isInAccessibleDrag() && (view instanceof SearchDropTargetBar)) {
                return super.onRequestSendAccessibilityEvent(view, accessibilityEvent);
            }
            return false;
        }
        return super.onRequestSendAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (handleTouchDown(r11, false) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        if (r0 != 3) goto L75;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Launcher launcher = this.mLauncher;
        if (launcher == null || !launcher.isWidgetConfigOverlayShowing()) {
            int action = motionEvent.getAction();
            int x2 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            if (action == 0) {
                if (!handleTouchDownFloatingMenu(motionEvent, false)) {
                    if (!handleTouchDownEditMenu(motionEvent, false)) {
                    }
                }
            } else if (action == 1 || action == 3) {
                InterfaceC1591k0 interfaceC1591k0 = this.mTouchCompleteListener;
                if (interfaceC1591k0 != null) {
                    C1553a2 c1553a2 = (C1553a2) interfaceC1591k0;
                    V1.l lVar = c1553a2.f17563l;
                    if (!lVar.f3710b) {
                        lVar.c();
                        c1553a2.removeCallbacks(c1553a2.f17560K);
                        if (!c1553a2.f17565n.showingFloatingMenu) {
                            c1553a2.a();
                        }
                    }
                }
                this.mTouchCompleteListener = null;
            }
            ViewOnKeyListenerC1570f viewOnKeyListenerC1570f = this.mCurrentResizeFrame;
            if (viewOnKeyListenerC1570f != null) {
                if (action != 1) {
                    if (action == 2) {
                        viewOnKeyListenerC1570f.e(x2 - this.mXDown, y5 - this.mYDown);
                        return true;
                    }
                }
                viewOnKeyListenerC1570f.e(x2 - this.mXDown, y5 - this.mYDown);
                ViewOnKeyListenerC1570f viewOnKeyListenerC1570f2 = this.mCurrentResizeFrame;
                CellLayout cellLayout = viewOnKeyListenerC1570f2.f18218m;
                int widthGap = cellLayout.getWidthGap() + cellLayout.getCellWidth();
                int heightGap = cellLayout.getHeightGap() + cellLayout.getCellHeight();
                viewOnKeyListenerC1570f2.f18212O = viewOnKeyListenerC1570f2.f18206I * widthGap;
                viewOnKeyListenerC1570f2.f18213P = viewOnKeyListenerC1570f2.f18207J * heightGap;
                viewOnKeyListenerC1570f2.f18210M = 0;
                viewOnKeyListenerC1570f2.f18211N = 0;
                viewOnKeyListenerC1570f2.post(new RunnableC1562d(0, viewOnKeyListenerC1570f2));
                this.mCurrentResizeFrame = null;
                return true;
            }
            C1563d0 c1563d0 = this.mDragController;
            if (!c1563d0.f17973f || c1563d0.g) {
                return false;
            }
            try {
                if (c1563d0.f17968A == null) {
                    c1563d0.f17968A = VelocityTracker.obtain();
                }
                c1563d0.f17968A.addMovement(motionEvent);
                int action2 = motionEvent.getAction();
                int[] h6 = c1563d0.h(motionEvent.getX(), motionEvent.getY());
                int i6 = h6[0];
                int i7 = h6[1];
                Handler handler = c1563d0.f17970b;
                G0.n nVar = c1563d0.f17985s;
                if (action2 != 0) {
                    if (action2 != 1) {
                        if (action2 != 2) {
                            if (action2 == 3) {
                                handler.removeCallbacks(nVar);
                                c1563d0.a();
                                return true;
                            }
                        } else {
                            c1563d0.j(i6, i7);
                            return true;
                        }
                    } else {
                        c1563d0.j(i6, i7);
                        handler.removeCallbacks(nVar);
                        if (c1563d0.f17973f) {
                            C1636p0 c1636p0 = c1563d0.f17977k;
                            InterfaceC1624m0 interfaceC1624m0 = c1636p0.f19059h;
                            DeleteDropTarget.D(c1636p0.g);
                            c1563d0.e(i6, i7);
                        }
                        c1563d0.f();
                        return true;
                    }
                } else {
                    c1563d0.f17974h = i6;
                    c1563d0.f17975i = i7;
                    int i8 = c1563d0.f17976j;
                    if (i6 >= i8 && i6 <= c1563d0.f17981o.getWidth() - i8) {
                        c1563d0.f17984r = 0;
                        c1563d0.j(i6, i7);
                        return true;
                    }
                    c1563d0.f17984r = 1;
                    handler.postDelayed(nVar, 500L);
                    c1563d0.j(i6, i7);
                    return true;
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return true;
    }

    public void setBackgroundAlpha(float f6) {
        if (f6 != this.mBackgroundAlpha) {
            this.mBackgroundAlpha = f6;
            invalidate();
        }
    }

    public void setFolderBackdropCapture(View view, View view2, boolean z5, InterfaceC1587j0 interfaceC1587j0) {
        setOverlayBackdropCapture(view, view2, true, z5, interfaceC1587j0);
    }

    public void setFolderBackdropFrozen(boolean z5) {
        this.mFolderBackdropFrozen = z5;
    }

    public void setFolderScreenBlurProgress(float f6) {
        C1583i0 c1583i0;
        float max = Math.max(0.0f, Math.min(1.0f, f6));
        this.mFolderScreenBlurProgress = max;
        if (Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null && c1583i0.i(max) && this.mFolderBackdropCaptureEnabled) {
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOverlayBackdropCapture(View view, View view2, boolean z5, boolean z6, InterfaceC1587j0 interfaceC1587j0) {
        View view3;
        View view4;
        boolean z7;
        Folder folder;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        C1583i0 c1583i0;
        View view5;
        C1583i0 c1583i02;
        Launcher launcher;
        View view6 = this.mFolderBackdropTarget;
        View view7 = this.mExcludedFolderIcon;
        View view8 = this.mOverlayUnderlyingFolder;
        InterfaceC1587j0 interfaceC1587j02 = null;
        if (z6) {
            view3 = view;
        } else {
            view3 = null;
        }
        if (z6) {
            view4 = view2;
        } else {
            view4 = null;
        }
        if (z6 && !z5) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (!z6 || !(view3 instanceof SharedPreferencesOnSharedPreferenceChangeListenerC2135e) || (launcher = this.mLauncher) == null || launcher.getWorkspace() == null || (folder = this.mLauncher.getWorkspace().getOpenFolder()) == null || folder.getParent() != this) {
            folder = null;
        }
        if (view6 != view3) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (view8 != folder) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (view7 != view4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.mFolderBackdropCaptureEnabled == z6 && !z8 && !z9 && !z10 && this.mDrawExcludedIconOnTop == z7) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z6 && ((view6 != null && view6 == folder) || (view8 != null && view8 == view3))) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.mFolderBackdropTarget = view3;
        this.mOverlayUnderlyingFolder = folder;
        this.mExcludedFolderIcon = view4;
        this.mDrawExcludedIconOnTop = z7;
        if (z6) {
            interfaceC1587j02 = interfaceC1587j0;
        }
        this.mFolderBackdropListener = interfaceC1587j02;
        if (z6 && view3 != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.mFolderBackdropCaptureEnabled = z13;
        if (z13 && (this.mRealWarmupStep >= 0 || (Build.VERSION.SDK_INT >= 31 && (c1583i02 = this.mFolderBackdropHolder) != null && c1583i02.f18344o))) {
            finishRealOverlayWarmup(false);
        }
        if (!this.mFolderBackdropCaptureEnabled) {
            this.mFolderScreenBlurProgress = 0.0f;
            this.mOverlayFolderBlurProgress = 0.0f;
            this.mFolderBackdropFrozen = false;
            this.mDrawExcludedIconOnTop = true;
        } else if (folder == null) {
            this.mOverlayFolderBlurProgress = 0.0f;
        } else if (z9) {
            this.mOverlayFolderBlurProgress = 0.0f;
        }
        if (z10 && view7 != 0) {
            if (view7 instanceof InterfaceC1961i) {
                ((InterfaceC1961i) view7).setSuppressDrawForCapture(false);
            }
            view7.invalidate();
        }
        if (z10 && view4 != null) {
            view4.invalidate();
        }
        if (!z12 && z8 && view6 != null) {
            invalidateLiquidGlassSubtree(view6);
        }
        if (!z12 && z8 && (view5 = this.mFolderBackdropTarget) != null) {
            invalidateLiquidGlassSubtree(view5);
        } else if (z12 && z8) {
            View view9 = this.mFolderBackdropTarget;
            if (view9 instanceof SharedPreferencesOnSharedPreferenceChangeListenerC2135e) {
                invalidateLiquidGlassSubtree(view9);
            }
        }
        if (Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null) {
            if (!this.mFolderBackdropCaptureEnabled) {
                c1583i0.a();
            } else {
                if (this.mOverlayUnderlyingFolder == null) {
                    c1583i0.b();
                }
                if (!z12) {
                    this.mFolderBackdropHolder.f18313D = true;
                }
                if (this.mOverlayUnderlyingFolder != null) {
                    C1583i0 c1583i03 = this.mFolderBackdropHolder;
                    c1583i03.f18322M = true;
                    c1583i03.h(this.mOverlayFolderBlurProgress);
                }
                this.mFolderBackdropHolder.i(this.mFolderScreenBlurProgress);
            }
            if (z11) {
                invalidate();
            }
        }
    }

    public void setOverlayFolderBlurProgress(float f6) {
        C1583i0 c1583i0;
        float max = Math.max(0.0f, Math.min(1.0f, f6));
        this.mOverlayFolderBlurProgress = max;
        if (Build.VERSION.SDK_INT >= 31 && (c1583i0 = this.mFolderBackdropHolder) != null && c1583i0.h(max) && this.mFolderBackdropCaptureEnabled && this.mOverlayUnderlyingFolder != null) {
            invalidate();
        }
    }

    public void setTouchCompleteListener(InterfaceC1591k0 interfaceC1591k0) {
        this.mTouchCompleteListener = interfaceC1591k0;
    }

    public void setup(Launcher launcher, C1563d0 c1563d0) {
        this.mLauncher = launcher;
        this.mDragController = c1563d0;
    }

    public void showOverlayView(View view) {
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        this.mOverlayView = view;
        addView(view, layoutParams);
        this.mOverlayView.bringToFront();
    }

    public void showPageHints() {
        this.mShowPageHints = true;
        Workspace workspace = this.mLauncher.getWorkspace();
        View childAt = workspace.getChildAt(workspace.getFirstNormalPageIndex());
        if (childAt != null) {
            getDescendantRectRelativeToSelf(childAt, this.mScrollChildPosition);
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void startOverlayShaderWarmup(boolean z5) {
        boolean z6;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31 && isAttachedToWindow() && !this.mFolderBackdropCaptureEnabled && this.mFolderBackdropHolder != null && this.mRealWarmupStep < 0) {
            boolean z7 = true;
            int i7 = 0;
            if (i6 >= 31) {
                if (m3.l.f22903f.compareAndSet(false, true)) {
                    z6 = true;
                    if (z5 || i6 < 33 || !m3.l.g.compareAndSet(false, true)) {
                        z7 = false;
                    }
                    if (!z6 || z7) {
                        this.mRealWarmupBlur = z6;
                        this.mRealWarmupLiveGlass = z7;
                        if (!z6) {
                            i7 = 2;
                        }
                        this.mRealWarmupStep = i7;
                        invalidate();
                    }
                    return;
                }
            } else {
                ExecutorService executorService = m3.l.f22899a;
            }
            z6 = false;
            if (z5) {
            }
            z7 = false;
            if (!z6) {
            }
            this.mRealWarmupBlur = z6;
            this.mRealWarmupLiveGlass = z7;
            if (!z6) {
            }
            this.mRealWarmupStep = i7;
            invalidate();
        }
    }

    public float getDescendantCoordRelativeToSelf(View view, int[] iArr, boolean z5) {
        Rect rect = f3.f18250a;
        ArrayList arrayList = new ArrayList();
        float[] fArr = {iArr[0], iArr[1]};
        for (View view2 = view; view2 != this && view2 != null; view2 = (View) view2.getParent()) {
            arrayList.add(view2);
        }
        arrayList.add(this);
        int size = arrayList.size();
        float f6 = 1.0f;
        for (int i6 = 0; i6 < size; i6++) {
            View view3 = (View) arrayList.get(i6);
            if (view3 != view || z5) {
                fArr[0] = fArr[0] - view3.getScrollX();
                fArr[1] = fArr[1] - view3.getScrollY();
            }
            view3.getMatrix().mapPoints(fArr);
            fArr[0] = fArr[0] + view3.getLeft();
            fArr[1] = fArr[1] + view3.getTop();
            f6 *= view3.getScaleX();
        }
        iArr[0] = Math.round(fArr[0]);
        iArr[1] = Math.round(fArr[1]);
        return f6;
    }

    @Override // com.luutinhit.launcher6.InsertAbleFrameLayout, android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public void animateViewIntoPosition(C1632o0 c1632o0, View view, Runnable runnable, View view2) {
        animateViewIntoPosition(c1632o0, view, -1, runnable, view2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.DragLayer$LayoutParams, com.luutinhit.launcher6.a1] */
    @Override // com.luutinhit.launcher6.InsertAbleFrameLayout, android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ?? c1552a1 = new C1552a1(getContext(), attributeSet);
        c1552a1.f16730d = false;
        return c1552a1;
    }

    public void animateViewIntoPosition(C1632o0 c1632o0, View view, int i6, Runnable runnable, View view2) {
        int round;
        int round2;
        int i7;
        float f6;
        V2 v22 = (V2) view.getParent();
        L l2 = (L) view.getLayoutParams();
        if (v22 != null) {
            v22.g(view);
        }
        Rect rect = new Rect();
        getViewRectRelativeToSelf(c1632o0, rect);
        float scaleX = view.getScaleX();
        float f7 = 1.0f - scaleX;
        int[] iArr = {l2.f17107k + ((int) ((view.getMeasuredWidth() * f7) / 2.0f)), l2.f17108l + ((int) ((view.getMeasuredHeight() * f7) / 2.0f))};
        float descendantCoordRelativeToSelf = getDescendantCoordRelativeToSelf((View) view.getParent(), iArr) * scaleX;
        int i8 = iArr[0];
        int i9 = iArr[1];
        if (view instanceof TextView) {
            f6 = descendantCoordRelativeToSelf / c1632o0.getIntrinsicIconScaleFactor();
            round = (int) ((Math.round(((TextView) view).getPaddingTop() * f6) + i9) - (((1.0f - f6) * c1632o0.getMeasuredHeight()) / 2.0f));
            if (c1632o0.getDragVisualizeOffset() != null) {
                round -= Math.round(c1632o0.getDragVisualizeOffset().y * f6);
            }
            i7 = i8 - ((c1632o0.getMeasuredWidth() - Math.round(descendantCoordRelativeToSelf * view.getMeasuredWidth())) / 2);
        } else {
            if (view instanceof FolderIcon) {
                round = (int) (((int) ((Math.round((view.getPaddingTop() - c1632o0.getDragRegionTop()) * descendantCoordRelativeToSelf) + i9) - ((descendantCoordRelativeToSelf * 2.0f) / 2.0f))) - (((1.0f - descendantCoordRelativeToSelf) * c1632o0.getMeasuredHeight()) / 2.0f));
                round2 = (c1632o0.getMeasuredWidth() - Math.round(view.getMeasuredWidth() * descendantCoordRelativeToSelf)) / 2;
            } else {
                round = i9 - (Math.round((c1632o0.getHeight() - view.getMeasuredHeight()) * descendantCoordRelativeToSelf) / 2);
                round2 = Math.round((c1632o0.getMeasuredWidth() - view.getMeasuredWidth()) * descendantCoordRelativeToSelf) / 2;
            }
            i7 = i8 - round2;
            f6 = descendantCoordRelativeToSelf;
        }
        int i10 = round;
        int i11 = rect.left;
        int i12 = rect.top;
        view.setVisibility(4);
        animateViewIntoPosition(c1632o0, i11, i12, i7, i10, 1.0f, 1.0f, 1.0f, f6, f6, new RunnableC1672y1(view, runnable, 2, false), 0, i6, view2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.DragLayer$LayoutParams, com.luutinhit.launcher6.a1] */
    @Override // com.luutinhit.launcher6.InsertAbleFrameLayout, android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ?? c1552a1 = new C1552a1(layoutParams);
        c1552a1.f16730d = false;
        return c1552a1;
    }

    public void animateView(C1632o0 c1632o0, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, int i6, TimeInterpolator timeInterpolator, Runnable runnable, int i7, View view) {
        ValueAnimator valueAnimator = this.mDropAnim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.mDropView = c1632o0;
        ValueAnimator valueAnimator2 = c1632o0.f19040s;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            valueAnimator2.cancel();
        }
        C1632o0 c1632o02 = this.mDropView;
        c1632o02.f19042u = 0.0f;
        c1632o02.f19041t = 0.0f;
        c1632o02.requestLayout();
        if (view != null) {
            this.mAnchorViewInitialScrollX = view.getScrollX();
        }
        this.mAnchorView = view;
        ValueAnimator valueAnimator3 = new ValueAnimator();
        this.mDropAnim = valueAnimator3;
        valueAnimator3.setInterpolator(timeInterpolator);
        this.mDropAnim.setDuration(i6);
        this.mDropAnim.setFloatValues(0.0f, 1.0f);
        this.mDropAnim.addUpdateListener(animatorUpdateListener);
        this.mDropAnim.addListener(new C1575g0(this, runnable, i7));
        this.mDropAnim.start();
    }

    public void animateViewIntoPosition(C1632o0 c1632o0, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10, Runnable runnable, int i10, int i11, View view) {
        animateView(c1632o0, new Rect(i6, i7, c1632o0.getMeasuredWidth() + i6, c1632o0.getMeasuredHeight() + i7), new Rect(i8, i9, c1632o0.getMeasuredWidth() + i8, c1632o0.getMeasuredHeight() + i9), f6, f7, f8, f9, f10, i11, null, null, runnable, i10, view);
    }
}
