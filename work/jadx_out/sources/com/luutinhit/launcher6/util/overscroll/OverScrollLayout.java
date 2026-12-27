package com.luutinhit.launcher6.util.overscroll;

import S3.a;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.os.Build;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.luutinhit.launcher6.appslibrary.SearchBoxBackground;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import r0.AbstractC2057L;
import x3.C2236d;
import x3.InterfaceC2233a;
import x3.InterfaceC2234b;
import x3.InterfaceC2235c;
import x3.InterfaceC2238f;
import x3.InterfaceC2239g;
import x3.RunnableC2237e;
import x3.RunnableC2240h;

/* loaded from: classes.dex */
public class OverScrollLayout extends LinearLayout {
    public static final int SCROLL_BOTTOM = 2;
    public static final int SCROLL_LEFT = 3;
    public static final int SCROLL_RIGHT = 4;
    public static final int SCROLL_TOP = 1;
    private static final String TAG = "OverScrollLayout";
    private boolean abortScroller;
    private float baseOverScrollLength;
    private boolean bottomOverScrollEnable;
    private boolean canOverScrollHorizontally;
    private boolean canOverScrollVertical;
    private InterfaceC2235c checkListener;
    private boolean checkScrollDirectionFinish;
    private View child;
    private ViewConfiguration configuration;
    private int dealtX;
    private int dealtY;
    private GestureDetector detector;
    private boolean disallowIntercept;
    private float downX;
    private float downY;
    private boolean finishOverScroll;
    private RunnableC2237e flingRunnable;
    private OverScroller flingScroller;
    private boolean isHorizontallyMove;
    private boolean isOverScrollBottom;
    private boolean isOverScrollLeft;
    private boolean isOverScrollRight;
    private boolean isOverScrollTop;
    private boolean isVerticalMove;
    private boolean leftOverScrollEnable;
    private boolean mCaptureEnabled;
    private C2236d mNodeHolder;
    private Scroller mScroller;
    private InterfaceC2239g mSourceInvalidatedListener;
    private float oldX;
    private float oldY;
    private InterfaceC2233a onOverScrollFinishListener;
    private InterfaceC2234b onOverScrollListener;
    private InterfaceC2238f onScrollChangedListener;
    private RunnableC2240h overScrollRunnable;
    private boolean rightOverScrollEnable;
    private boolean shouldSetScrollerStart;
    private boolean topOverScrollEnable;

    public OverScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.topOverScrollEnable = true;
        this.bottomOverScrollEnable = true;
        this.leftOverScrollEnable = true;
        this.rightOverScrollEnable = true;
        this.mCaptureEnabled = false;
        if (Build.VERSION.SDK_INT >= 31) {
            this.mNodeHolder = new C2236d();
        }
        this.configuration = ViewConfiguration.get(getContext());
        this.mScroller = new Scroller(getContext(), new PathInterpolator(0.25f, 0.68f, 0.38f, 0.88f));
        this.flingRunnable = new RunnableC2237e(this);
        this.overScrollRunnable = new RunnableC2240h(this);
        this.flingScroller = new OverScroller(getContext());
        this.detector = new GestureDetector(getContext(), new a(2, this));
    }

    public static void i(OverScrollLayout overScrollLayout, float f6) {
        float scaledMaximumFlingVelocity = f6 / overScrollLayout.configuration.getScaledMaximumFlingVelocity();
        if (overScrollLayout.canOverScrollVertical) {
            if (!overScrollLayout.m()) {
                overScrollLayout.overScrollRunnable.a(0.0f, -scaledMaximumFlingVelocity);
                return;
            } else {
                overScrollLayout.overScrollRunnable.a(0.0f, scaledMaximumFlingVelocity);
                return;
            }
        }
        if (overScrollLayout.l()) {
            overScrollLayout.overScrollRunnable.a(-scaledMaximumFlingVelocity, 0.0f);
        } else {
            overScrollLayout.overScrollRunnable.a(scaledMaximumFlingVelocity, 0.0f);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        int i6;
        if (this.mScroller.computeScrollOffset()) {
            scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
            postInvalidate();
            return;
        }
        if (this.abortScroller) {
            this.abortScroller = false;
            return;
        }
        if (this.finishOverScroll) {
            InterfaceC2233a interfaceC2233a = this.onOverScrollFinishListener;
            if (interfaceC2233a != null) {
                if (this.isOverScrollTop) {
                    i6 = 1;
                } else if (this.isOverScrollBottom) {
                    i6 = 2;
                } else if (this.isOverScrollLeft) {
                    i6 = 3;
                } else if (this.isOverScrollRight) {
                    i6 = 4;
                } else {
                    i6 = 0;
                }
                interfaceC2233a.q(i6);
            }
            this.isOverScrollTop = false;
            this.isOverScrollBottom = false;
            this.isOverScrollLeft = false;
            this.isOverScrollRight = false;
            this.finishOverScroll = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C2236d c2236d;
        RecordingCanvas beginRecording;
        if (this.mCaptureEnabled && Build.VERSION.SDK_INT >= 31 && this.mNodeHolder != null && canvas.isHardwareAccelerated()) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                C2236d c2236d2 = this.mNodeHolder;
                if (c2236d2.f25030b != width || c2236d2.f25031c != height) {
                    c2236d2.f25030b = width;
                    c2236d2.f25031c = height;
                    c2236d2.f25029a.setPosition(0, 0, width, height);
                    c2236d2.f25029a.setClipToBounds(false);
                }
                beginRecording = c2236d2.f25029a.beginRecording(width, height);
                try {
                    dispatchDrawSuper(beginRecording);
                    c2236d2.f25029a.endRecording();
                    c2236d2.e = true;
                    c2236d2.f25032d++;
                    canvas.drawRenderNode(c2236d2.f25029a);
                    return;
                } catch (Throwable th) {
                    c2236d2.f25029a.endRecording();
                    throw th;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (!this.mCaptureEnabled && Build.VERSION.SDK_INT >= 31 && (c2236d = this.mNodeHolder) != null && c2236d.e) {
            c2236d.e = false;
            c2236d.f25029a.discardDisplayList();
        }
    }

    public void dispatchDrawSuper(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x01e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a5 A[Catch: all -> 0x000a, TryCatch #0 {all -> 0x000a, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000d, B:19:0x02f0, B:21:0x002c, B:22:0x0032, B:23:0x0038, B:25:0x003c, B:27:0x0040, B:29:0x0044, B:32:0x004a, B:34:0x005b, B:36:0x0062, B:39:0x0084, B:42:0x008a, B:44:0x0099, B:47:0x00bd, B:50:0x00c3, B:52:0x00d2, B:53:0x00a5, B:55:0x00a9, B:58:0x00ae, B:60:0x00b5, B:64:0x006c, B:66:0x0070, B:69:0x0075, B:71:0x007c, B:75:0x00dc, B:77:0x00e0, B:78:0x00eb, B:80:0x00f1, B:82:0x00f8, B:84:0x0115, B:86:0x0119, B:87:0x011b, B:89:0x011f, B:91:0x0123, B:92:0x0125, B:94:0x0130, B:96:0x0134, B:98:0x0142, B:100:0x014e, B:103:0x0154, B:107:0x0138, B:109:0x013c, B:112:0x0169, B:114:0x016d, B:116:0x0171, B:119:0x0177, B:121:0x0188, B:123:0x018f, B:126:0x01b1, B:129:0x01b7, B:131:0x01c6, B:133:0x01d0, B:136:0x01d5, B:138:0x01dc, B:141:0x01e5, B:144:0x01eb, B:146:0x01fa, B:148:0x0199, B:150:0x019d, B:153:0x01a2, B:155:0x01a9, B:159:0x0204, B:161:0x0208, B:162:0x0213, B:164:0x0219, B:166:0x0220, B:168:0x023d, B:170:0x0241, B:171:0x0243, B:173:0x0247, B:175:0x024b, B:176:0x024d, B:178:0x0258, B:180:0x025c, B:182:0x026a, B:184:0x0276, B:186:0x027c, B:189:0x0260, B:191:0x0264, B:194:0x0291, B:196:0x0296, B:197:0x029c, B:199:0x02b2, B:200:0x02be, B:202:0x02d0, B:203:0x02dc, B:205:0x02e0, B:207:0x02e4, B:209:0x02e8, B:212:0x02ed, B:213:0x02d3, B:214:0x02b5), top: B:2:0x0001 }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        try {
            if (this.disallowIntercept) {
                return super.dispatchTouchEvent(motionEvent);
            }
            this.detector.onTouchEvent(motionEvent);
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            if (action != 5) {
                                if (action == 6) {
                                    this.oldY = 0.0f;
                                    this.oldX = 0.0f;
                                }
                            } else {
                                this.oldY = 0.0f;
                                this.oldX = 0.0f;
                            }
                        }
                    } else if (this.child != null) {
                        if (this.canOverScrollVertical) {
                            if (!this.isOverScrollTop && !this.isOverScrollBottom) {
                                o(motionEvent.getX(), motionEvent.getY());
                                if (this.oldY == 0.0f) {
                                    this.oldY = motionEvent.getY();
                                    return true;
                                }
                                float y5 = motionEvent.getY();
                                if (!this.isOverScrollTop) {
                                    if (this.topOverScrollEnable && this.isVerticalMove && this.oldY - y5 < 0.0f && !m()) {
                                    }
                                    z7 = false;
                                    if (this.isOverScrollTop && z7) {
                                        this.oldY = motionEvent.getY();
                                        this.isOverScrollTop = z7;
                                        motionEvent.setAction(3);
                                        super.dispatchTouchEvent(motionEvent);
                                        return true;
                                    }
                                    this.isOverScrollTop = z7;
                                    float y6 = motionEvent.getY();
                                    if (!this.isOverScrollBottom) {
                                        if (this.bottomOverScrollEnable && this.isVerticalMove && this.oldY - y6 > 0.0f && !j()) {
                                        }
                                        z8 = false;
                                        if (this.isOverScrollBottom && z8) {
                                            this.oldY = motionEvent.getY();
                                            this.isOverScrollBottom = z8;
                                            motionEvent.setAction(3);
                                            super.dispatchTouchEvent(motionEvent);
                                            return true;
                                        }
                                        this.isOverScrollBottom = z8;
                                        this.oldY = motionEvent.getY();
                                    }
                                    z8 = true;
                                    if (this.isOverScrollBottom) {
                                    }
                                    this.isOverScrollBottom = z8;
                                    this.oldY = motionEvent.getY();
                                }
                                z7 = true;
                                if (this.isOverScrollTop) {
                                }
                                this.isOverScrollTop = z7;
                                float y62 = motionEvent.getY();
                                if (!this.isOverScrollBottom) {
                                }
                                z8 = true;
                                if (this.isOverScrollBottom) {
                                }
                                this.isOverScrollBottom = z8;
                                this.oldY = motionEvent.getY();
                            }
                            if (this.shouldSetScrollerStart) {
                                this.shouldSetScrollerStart = false;
                                this.mScroller.startScroll(this.dealtX, this.dealtY, 0, 0);
                            }
                            float f6 = this.oldY;
                            if (f6 == 0.0f) {
                                this.oldY = motionEvent.getY();
                                return true;
                            }
                            this.dealtY = (int) (this.dealtY + p(f6 - motionEvent.getY(), this.dealtY));
                            this.oldY = motionEvent.getY();
                            if (this.isOverScrollTop && this.dealtY > 0) {
                                this.dealtY = 0;
                            }
                            if (this.isOverScrollBottom && this.dealtY < 0) {
                                this.dealtY = 0;
                            }
                            mSmoothScrollTo(this.dealtX, this.dealtY);
                            boolean z9 = this.isOverScrollTop;
                            if ((z9 && this.dealtY == 0 && !this.isOverScrollBottom) || (this.isOverScrollBottom && this.dealtY == 0 && !z9)) {
                                this.oldY = 0.0f;
                                this.isOverScrollTop = false;
                                this.isOverScrollBottom = false;
                                if (j() || m()) {
                                    this.oldY = 0.0f;
                                    this.dealtY = 0;
                                    motionEvent.setAction(0);
                                    super.dispatchTouchEvent(motionEvent);
                                    motionEvent.setAction(2);
                                    if (super.dispatchTouchEvent(motionEvent)) {
                                    }
                                    return false;
                                }
                            }
                            return true;
                        }
                        if (this.canOverScrollHorizontally) {
                            if (!this.isOverScrollLeft && !this.isOverScrollRight) {
                                o(motionEvent.getX(), motionEvent.getY());
                                if (this.oldX == 0.0f) {
                                    this.oldX = motionEvent.getX();
                                    return true;
                                }
                                float x2 = motionEvent.getX();
                                if (!this.isOverScrollLeft) {
                                    if (this.leftOverScrollEnable && this.isHorizontallyMove && this.oldX - x2 < 0.0f && !k()) {
                                    }
                                    z5 = false;
                                    if (this.isOverScrollLeft && z5) {
                                        this.oldX = motionEvent.getX();
                                        this.isOverScrollLeft = z5;
                                        motionEvent.setAction(3);
                                        super.dispatchTouchEvent(motionEvent);
                                        return true;
                                    }
                                    this.isOverScrollLeft = z5;
                                    float x5 = motionEvent.getX();
                                    if (this.rightOverScrollEnable && this.isHorizontallyMove && this.oldX - x5 > 0.0f && !l()) {
                                        z6 = true;
                                        if (this.isOverScrollRight && z6) {
                                            this.oldX = motionEvent.getX();
                                            this.isOverScrollRight = z6;
                                            motionEvent.setAction(3);
                                            super.dispatchTouchEvent(motionEvent);
                                            return true;
                                        }
                                        this.isOverScrollRight = z6;
                                        this.oldX = motionEvent.getX();
                                    }
                                    z6 = false;
                                    if (this.isOverScrollRight) {
                                    }
                                    this.isOverScrollRight = z6;
                                    this.oldX = motionEvent.getX();
                                }
                                z5 = true;
                                if (this.isOverScrollLeft) {
                                }
                                this.isOverScrollLeft = z5;
                                float x52 = motionEvent.getX();
                                if (this.rightOverScrollEnable) {
                                    z6 = true;
                                    if (this.isOverScrollRight) {
                                    }
                                    this.isOverScrollRight = z6;
                                    this.oldX = motionEvent.getX();
                                }
                                z6 = false;
                                if (this.isOverScrollRight) {
                                }
                                this.isOverScrollRight = z6;
                                this.oldX = motionEvent.getX();
                            }
                            if (this.shouldSetScrollerStart) {
                                this.shouldSetScrollerStart = false;
                                this.mScroller.startScroll(this.dealtX, this.dealtY, 0, 0);
                            }
                            float f7 = this.oldX;
                            if (f7 == 0.0f) {
                                this.oldX = motionEvent.getX();
                                return true;
                            }
                            this.dealtX = (int) (this.dealtX + p(f7 - motionEvent.getX(), this.dealtX));
                            this.oldX = motionEvent.getX();
                            if (this.isOverScrollLeft && this.dealtX > 0) {
                                this.dealtX = 0;
                            }
                            if (this.isOverScrollRight && this.dealtX < 0) {
                                this.dealtX = 0;
                            }
                            mSmoothScrollTo(this.dealtX, this.dealtY);
                            boolean z10 = this.isOverScrollLeft;
                            if ((z10 && this.dealtX == 0 && !this.isOverScrollRight) || (this.isOverScrollRight && this.dealtX == 0 && !z10)) {
                                this.oldX = 0.0f;
                                this.isOverScrollRight = false;
                                this.isOverScrollLeft = false;
                                if (k() || l()) {
                                    this.oldX = 0.0f;
                                    this.dealtX = 0;
                                    motionEvent.setAction(0);
                                    super.dispatchTouchEvent(motionEvent);
                                    motionEvent.setAction(2);
                                    if (super.dispatchTouchEvent(motionEvent)) {
                                    }
                                    return false;
                                }
                            }
                            return true;
                        }
                    } else {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                this.finishOverScroll = true;
                mSmoothScrollTo(0, 0);
                return super.dispatchTouchEvent(motionEvent);
            }
            this.flingRunnable.f25033k = true;
            this.downY = motionEvent.getY();
            this.oldY = 0.0f;
            int currY = this.mScroller.getCurrY();
            this.dealtY = currY;
            if (currY == 0) {
                this.isVerticalMove = false;
            } else {
                this.shouldSetScrollerStart = true;
                this.abortScroller = true;
                this.mScroller.abortAnimation();
            }
            this.downX = motionEvent.getX();
            this.oldX = 0.0f;
            int currX = this.mScroller.getCurrX();
            this.dealtX = currX;
            if (currX == 0) {
                this.isHorizontallyMove = false;
            } else {
                this.shouldSetScrollerStart = true;
                this.abortScroller = true;
                this.mScroller.abortAnimation();
            }
            if (!this.isOverScrollTop && !this.isOverScrollBottom && !this.isOverScrollLeft && !this.isOverScrollRight) {
                n();
                return super.dispatchTouchEvent(motionEvent);
            }
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public long getContentGeneration() {
        C2236d c2236d;
        if (Build.VERSION.SDK_INT >= 31 && (c2236d = this.mNodeHolder) != null) {
            return c2236d.f25032d;
        }
        return 0L;
    }

    public RenderNode getContentNode() {
        boolean hasDisplayList;
        C2236d c2236d = this.mNodeHolder;
        if (c2236d != null && c2236d.e) {
            hasDisplayList = c2236d.f25029a.hasDisplayList();
            if (hasDisplayList) {
                return this.mNodeHolder.f25029a;
            }
            return null;
        }
        return null;
    }

    public InterfaceC2235c getOverScrollCheckListener() {
        return null;
    }

    public boolean hasValidContentNode() {
        C2236d c2236d;
        boolean hasDisplayList;
        if (Build.VERSION.SDK_INT >= 31 && (c2236d = this.mNodeHolder) != null && c2236d.e) {
            hasDisplayList = c2236d.f25029a.hasDisplayList();
            if (hasDisplayList) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        InterfaceC2239g interfaceC2239g;
        SearchBoxBackground searchBoxBackground;
        ViewParent invalidateChildInParent = super.invalidateChildInParent(iArr, rect);
        if (this.mCaptureEnabled && (interfaceC2239g = this.mSourceInvalidatedListener) != null) {
            SearchViewLayout searchViewLayout = ((L3.a) interfaceC2239g).f2058k;
            if (searchViewLayout.f20342H && (searchBoxBackground = searchViewLayout.f20363s) != null) {
                searchBoxBackground.invalidate();
            }
        }
        return invalidateChildInParent;
    }

    public final boolean j() {
        View view = this.child;
        if (view != null && view.canScrollVertically(1)) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        View view = this.child;
        if (view != null && view.canScrollHorizontally(-1)) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        View view = this.child;
        if (view != null && view.canScrollHorizontally(1)) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        View view = this.child;
        if (view != null && view.canScrollVertically(-1)) {
            return true;
        }
        return false;
    }

    public void mSmoothScrollBy(int i6, int i7) {
        Scroller scroller = this.mScroller;
        scroller.startScroll(scroller.getFinalX(), this.mScroller.getFinalY(), i6, i7);
        invalidate();
    }

    public void mSmoothScrollTo(int i6, int i7) {
        mSmoothScrollBy(i6 - this.mScroller.getFinalX(), i7 - this.mScroller.getFinalY());
    }

    public final void n() {
        int i6;
        boolean z5;
        if (this.checkScrollDirectionFinish) {
            return;
        }
        View view = this.child;
        boolean z6 = false;
        if (!(view instanceof AbsListView) && !(view instanceof ScrollView) && !(view instanceof WebView)) {
            if (view instanceof RecyclerView) {
                AbstractC2057L layoutManager = ((RecyclerView) view).getLayoutManager();
                if (layoutManager instanceof StaggeredGridLayoutManager) {
                    i6 = ((StaggeredGridLayoutManager) layoutManager).f6492t;
                } else if (layoutManager instanceof LinearLayoutManager) {
                    i6 = ((LinearLayoutManager) layoutManager).f6380p;
                } else {
                    i6 = -1;
                }
                if (i6 == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.canOverScrollHorizontally = z5;
                if (1 == i6) {
                    z6 = true;
                }
                this.canOverScrollVertical = z6;
            } else if (view instanceof HorizontalScrollView) {
                this.canOverScrollHorizontally = true;
                this.canOverScrollVertical = false;
            } else if (view instanceof ViewPager) {
                this.canOverScrollHorizontally = false;
                this.canOverScrollVertical = false;
            } else {
                this.canOverScrollHorizontally = false;
                this.canOverScrollVertical = true;
            }
        } else {
            this.canOverScrollHorizontally = false;
            this.canOverScrollVertical = true;
        }
        this.checkScrollDirectionFinish = true;
        if (this.canOverScrollVertical) {
            this.baseOverScrollLength = getHeight();
        } else {
            this.baseOverScrollLength = getWidth();
        }
    }

    public final void o(float f6, float f7) {
        if (!this.isVerticalMove && !this.isHorizontallyMove) {
            boolean z5 = false;
            if (this.canOverScrollVertical) {
                if (Math.abs(f7 - this.downY) >= this.configuration.getScaledTouchSlop()) {
                    z5 = true;
                }
                this.isVerticalMove = z5;
            } else if (this.canOverScrollHorizontally) {
                if (Math.abs(f6 - this.downX) >= this.configuration.getScaledTouchSlop()) {
                    z5 = true;
                }
                this.isHorizontallyMove = z5;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        InterfaceC2239g interfaceC2239g;
        SearchBoxBackground searchBoxBackground;
        super.onDescendantInvalidated(view, view2);
        if (this.mCaptureEnabled && (interfaceC2239g = this.mSourceInvalidatedListener) != null) {
            SearchViewLayout searchViewLayout = ((L3.a) interfaceC2239g).f2058k;
            if (searchViewLayout.f20342H && (searchBoxBackground = searchViewLayout.f20363s) != null) {
                searchBoxBackground.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C2236d c2236d;
        if (Build.VERSION.SDK_INT >= 31 && (c2236d = this.mNodeHolder) != null) {
            c2236d.e = false;
            c2236d.f25029a.discardDisplayList();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int childCount = getChildCount();
        if (childCount <= 1) {
            if (childCount == 1) {
                View childAt = getChildAt(0);
                this.child = childAt;
                childAt.setOverScrollMode(2);
            }
            super.onFinishInflate();
            return;
        }
        throw new IllegalStateException("OverScrollLayout only can host 1 element");
    }

    @Override // android.view.View
    public void onScrollChanged(int i6, int i7, int i8, int i9) {
        InterfaceC2239g interfaceC2239g;
        SearchBoxBackground searchBoxBackground;
        super.onScrollChanged(i6, i7, i8, i9);
        InterfaceC2238f interfaceC2238f = this.onScrollChangedListener;
        if (interfaceC2238f != null) {
            interfaceC2238f.a(i6, i7, i8, i9);
        }
        if (this.mCaptureEnabled && (interfaceC2239g = this.mSourceInvalidatedListener) != null) {
            SearchViewLayout searchViewLayout = ((L3.a) interfaceC2239g).f2058k;
            if (searchViewLayout.f20342H && (searchBoxBackground = searchViewLayout.f20363s) != null) {
                searchBoxBackground.invalidate();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final float p(float f6, float f7) {
        if (f6 * f7 < 0.0f) {
            return f6;
        }
        return (1.0f - Math.min(new AccelerateInterpolator(0.15f).getInterpolation((float) Math.min(Math.max(Math.abs(f7), 0.1d) / Math.abs(this.baseOverScrollLength), 1.0d)), 1.0f)) * f6;
    }

    public void setCaptureEnabled(boolean z5) {
        if (this.mCaptureEnabled != z5) {
            this.mCaptureEnabled = z5;
            if (Build.VERSION.SDK_INT >= 31 && this.mNodeHolder != null) {
                invalidate();
            }
        }
    }

    public void setDisallowInterceptTouchEvent(boolean z5) {
        this.disallowIntercept = z5;
    }

    public void setOnOverScrollFinishListener(InterfaceC2233a interfaceC2233a) {
        this.onOverScrollFinishListener = interfaceC2233a;
    }

    public void setOnScrollChangedListener(InterfaceC2238f interfaceC2238f) {
        this.onScrollChangedListener = interfaceC2238f;
    }

    public void setOnSourceInvalidatedListener(InterfaceC2239g interfaceC2239g) {
        this.mSourceInvalidatedListener = interfaceC2239g;
    }

    public void setOnOverScrollListener(InterfaceC2234b interfaceC2234b) {
    }

    public void setOverScrollCheckListener(InterfaceC2235c interfaceC2235c) {
    }
}
