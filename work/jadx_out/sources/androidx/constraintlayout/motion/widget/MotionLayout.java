package androidx.constraintlayout.motion.widget;

import B1.C0031n;
import O.InterfaceC0082o;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import k0.AbstractC1854a;
import v.C2159b;
import v.C2162e;
import y.C2246a;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements InterfaceC0082o {
    private static final boolean DEBUG = false;
    public static final int DEBUG_SHOW_NONE = 0;
    public static final int DEBUG_SHOW_PATH = 2;
    public static final int DEBUG_SHOW_PROGRESS = 1;
    private static final float EPSILON = 1.0E-5f;
    public static boolean IS_IN_EDIT_MODE = false;
    static final int MAX_KEY_FRAMES = 50;
    static final String TAG = "MotionLayout";
    public static final int TOUCH_UP_COMPLETE = 0;
    public static final int TOUCH_UP_COMPLETE_TO_END = 2;
    public static final int TOUCH_UP_COMPLETE_TO_START = 1;
    public static final int TOUCH_UP_DECELERATE = 4;
    public static final int TOUCH_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int TOUCH_UP_NEVER_TO_END = 7;
    public static final int TOUCH_UP_NEVER_TO_START = 6;
    public static final int TOUCH_UP_STOP = 3;
    public static final int VELOCITY_LAYOUT = 1;
    public static final int VELOCITY_POST_LAYOUT = 0;
    public static final int VELOCITY_STATIC_LAYOUT = 3;
    public static final int VELOCITY_STATIC_POST_LAYOUT = 2;
    private long mAnimationStartTime;
    private int mBeginState;
    private RectF mBoundsCheck;
    int mCurrentState;
    int mDebugPath;
    private s mDecelerateLogic;
    private ArrayList<Object> mDecoratorsHelpers;
    private boolean mDelayedApply;
    private C0177a mDesignTool;
    t mDevModeDraw;
    private int mEndState;
    int mEndWrapHeight;
    int mEndWrapWidth;
    boolean mFirstDown;
    HashMap<View, p> mFrameArrayList;
    private int mFrames;
    int mHeightMeasureMode;
    private boolean mInLayout;
    private boolean mInRotation;
    boolean mInTransition;
    boolean mIndirectTransition;
    private boolean mInteractionEnabled;
    Interpolator mInterpolator;
    private Matrix mInverseMatrix;
    boolean mIsAnimating;
    private boolean mKeepAnimating;
    private v.f mKeyCache;
    private long mLastDrawTime;
    private float mLastFps;
    private int mLastHeightMeasureSpec;
    int mLastLayoutHeight;
    int mLastLayoutWidth;
    private float mLastPos;
    float mLastVelocity;
    private int mLastWidthMeasureSpec;
    private float mLastY;
    private float mListenerPosition;
    private int mListenerState;
    protected boolean mMeasureDuringTransition;
    u mModel;
    private boolean mNeedsFireTransitionCompleted;
    int mOldHeight;
    int mOldWidth;
    private Runnable mOnComplete;
    private ArrayList<Object> mOnHideHelpers;
    private ArrayList<Object> mOnShowHelpers;
    float mPostInterpolationPosition;
    HashMap<View, y.l> mPreRotate;
    private int mPreRotateHeight;
    private int mPreRotateWidth;
    private int mPreviouseRotation;
    Interpolator mProgressInterpolator;
    private View mRegionView;
    int mRotatMode;
    D mScene;
    private int[] mScheduledTransitionTo;
    int mScheduledTransitions;
    float mScrollTargetDT;
    float mScrollTargetDX;
    float mScrollTargetDY;
    long mScrollTargetTime;
    int mStartWrapHeight;
    int mStartWrapWidth;
    private x mStateCache;
    private C2246a mStopLogic;
    Rect mTempRect;
    private boolean mTemporalInterpolator;
    ArrayList<Integer> mTransitionCompleted;
    private float mTransitionDuration;
    float mTransitionGoalPosition;
    private boolean mTransitionInstantly;
    float mTransitionLastPosition;
    private long mTransitionLastTime;
    private y mTransitionListener;
    private CopyOnWriteArrayList<y> mTransitionListeners;
    float mTransitionPosition;
    z mTransitionState;
    boolean mUndergoingMotion;
    int mWidthMeasureMode;

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap<>();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = DEBUG;
        this.mIndirectTransition = DEBUG;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = DEBUG;
        this.mStopLogic = new C2246a();
        this.mDecelerateLogic = new s(this);
        this.mFirstDown = true;
        this.mUndergoingMotion = DEBUG;
        this.mKeepAnimating = DEBUG;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mDecoratorsHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = DEBUG;
        this.mMeasureDuringTransition = DEBUG;
        this.mKeyCache = new v.f();
        this.mInLayout = DEBUG;
        this.mOnComplete = null;
        this.mScheduledTransitionTo = null;
        this.mScheduledTransitions = 0;
        this.mInRotation = DEBUG;
        this.mRotatMode = 0;
        this.mPreRotate = new HashMap<>();
        this.mTempRect = new Rect();
        this.mDelayedApply = DEBUG;
        this.mTransitionState = z.f5578k;
        this.mModel = new u(this);
        this.mNeedsFireTransitionCompleted = DEBUG;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList<>();
        y(attributeSet);
    }

    public static void access$1400(MotionLayout motionLayout) {
        int i6;
        float f6;
        float f7;
        float f8;
        int childCount = motionLayout.getChildCount();
        motionLayout.mModel.a();
        boolean z5 = true;
        motionLayout.mInTransition = true;
        SparseArray sparseArray = new SparseArray();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = motionLayout.getChildAt(i8);
            sparseArray.put(childAt.getId(), motionLayout.mFrameArrayList.get(childAt));
        }
        int width = motionLayout.getWidth();
        int height = motionLayout.getHeight();
        C c6 = motionLayout.mScene.f5342c;
        if (c6 != null) {
            i6 = c6.f5337p;
        } else {
            i6 = -1;
        }
        if (i6 != -1) {
            for (int i9 = 0; i9 < childCount; i9++) {
                p pVar = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i9));
                if (pVar != null) {
                    pVar.f5518B = i6;
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[motionLayout.mFrameArrayList.size()];
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            p pVar2 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i11));
            int i12 = pVar2.f5529f.f5315u;
            if (i12 != -1) {
                sparseBooleanArray.put(i12, true);
                iArr[i10] = pVar2.f5529f.f5315u;
                i10++;
            }
        }
        if (motionLayout.mDecoratorsHelpers != null) {
            for (int i13 = 0; i13 < i10; i13++) {
                p pVar3 = motionLayout.mFrameArrayList.get(motionLayout.findViewById(iArr[i13]));
                if (pVar3 != null) {
                    motionLayout.mScene.f(pVar3);
                }
            }
            Iterator<Object> it = motionLayout.mDecoratorsHelpers.iterator();
            if (!it.hasNext()) {
                for (int i14 = 0; i14 < i10; i14++) {
                    p pVar4 = motionLayout.mFrameArrayList.get(motionLayout.findViewById(iArr[i14]));
                    if (pVar4 != null) {
                        pVar4.h(width, height, motionLayout.getNanoTime());
                    }
                }
            } else {
                throw AbstractC1854a.m(it);
            }
        } else {
            for (int i15 = 0; i15 < i10; i15++) {
                p pVar5 = motionLayout.mFrameArrayList.get(motionLayout.findViewById(iArr[i15]));
                if (pVar5 != null) {
                    motionLayout.mScene.f(pVar5);
                    pVar5.h(width, height, motionLayout.getNanoTime());
                }
            }
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt2 = motionLayout.getChildAt(i16);
            p pVar6 = motionLayout.mFrameArrayList.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && pVar6 != null) {
                motionLayout.mScene.f(pVar6);
                pVar6.h(width, height, motionLayout.getNanoTime());
            }
        }
        C c7 = motionLayout.mScene.f5342c;
        if (c7 != null) {
            f6 = c7.f5330i;
        } else {
            f6 = 0.0f;
        }
        if (f6 != 0.0f) {
            if (f6 >= 0.0d) {
                z5 = DEBUG;
            }
            float abs = Math.abs(f6);
            float f9 = -3.4028235E38f;
            float f10 = Float.MAX_VALUE;
            float f11 = Float.MAX_VALUE;
            float f12 = -3.4028235E38f;
            for (int i17 = 0; i17 < childCount; i17++) {
                p pVar7 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i17));
                if (!Float.isNaN(pVar7.f5534l)) {
                    for (int i18 = 0; i18 < childCount; i18++) {
                        p pVar8 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i18));
                        if (!Float.isNaN(pVar8.f5534l)) {
                            f10 = Math.min(f10, pVar8.f5534l);
                            f9 = Math.max(f9, pVar8.f5534l);
                        }
                    }
                    while (i7 < childCount) {
                        p pVar9 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i7));
                        if (!Float.isNaN(pVar9.f5534l)) {
                            pVar9.f5536n = 1.0f / (1.0f - abs);
                            if (z5) {
                                pVar9.f5535m = abs - (((f9 - pVar9.f5534l) / (f9 - f10)) * abs);
                            } else {
                                pVar9.f5535m = abs - (((pVar9.f5534l - f10) * abs) / (f9 - f10));
                            }
                        }
                        i7++;
                    }
                    return;
                }
                A a6 = pVar7.g;
                float f13 = a6.f5309o;
                float f14 = a6.f5310p;
                if (z5) {
                    f8 = f14 - f13;
                } else {
                    f8 = f14 + f13;
                }
                f11 = Math.min(f11, f8);
                f12 = Math.max(f12, f8);
            }
            while (i7 < childCount) {
                p pVar10 = motionLayout.mFrameArrayList.get(motionLayout.getChildAt(i7));
                A a7 = pVar10.g;
                float f15 = a7.f5309o;
                float f16 = a7.f5310p;
                if (z5) {
                    f7 = f16 - f15;
                } else {
                    f7 = f16 + f15;
                }
                pVar10.f5536n = 1.0f / (1.0f - abs);
                pVar10.f5535m = abs - (((f7 - f11) * abs) / (f12 - f11));
                i7++;
            }
        }
    }

    public static Rect access$2000(MotionLayout motionLayout, w.e eVar) {
        motionLayout.mTempRect.top = eVar.s();
        motionLayout.mTempRect.left = eVar.r();
        Rect rect = motionLayout.mTempRect;
        int q5 = eVar.q();
        Rect rect2 = motionLayout.mTempRect;
        rect.right = q5 + rect2.left;
        int k5 = eVar.k();
        Rect rect3 = motionLayout.mTempRect;
        rect2.bottom = k5 + rect3.top;
        return rect3;
    }

    public final void A() {
        CopyOnWriteArrayList<y> copyOnWriteArrayList;
        if (this.mTransitionListener == null && ((copyOnWriteArrayList = this.mTransitionListeners) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        int i6 = 0;
        this.mIsAnimating = DEBUG;
        ArrayList<Integer> arrayList = this.mTransitionCompleted;
        int size = arrayList.size();
        while (i6 < size) {
            Integer num = arrayList.get(i6);
            i6++;
            Integer num2 = num;
            y yVar = this.mTransitionListener;
            if (yVar != null) {
                ((com.luutinhit.launcher6.appslibrary.n) yVar).T(num2.intValue());
            }
            CopyOnWriteArrayList<y> copyOnWriteArrayList2 = this.mTransitionListeners;
            if (copyOnWriteArrayList2 != null) {
                Iterator<y> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((com.luutinhit.launcher6.appslibrary.n) it.next()).T(num2.intValue());
                }
            }
        }
        this.mTransitionCompleted.clear();
    }

    public void addTransitionListener(y yVar) {
        if (this.mTransitionListeners == null) {
            this.mTransitionListeners = new CopyOnWriteArrayList<>();
        }
        this.mTransitionListeners.add(yVar);
    }

    public void animateTo(float f6) {
        if (this.mScene != null) {
            float f7 = this.mTransitionLastPosition;
            float f8 = this.mTransitionPosition;
            if (f7 != f8 && this.mTransitionInstantly) {
                this.mTransitionLastPosition = f8;
            }
            float f9 = this.mTransitionLastPosition;
            if (f9 == f6) {
                return;
            }
            this.mTemporalInterpolator = DEBUG;
            this.mTransitionGoalPosition = f6;
            this.mTransitionDuration = r0.c() / 1000.0f;
            setProgress(this.mTransitionGoalPosition);
            this.mInterpolator = null;
            this.mProgressInterpolator = this.mScene.e();
            this.mTransitionInstantly = DEBUG;
            this.mAnimationStartTime = getNanoTime();
            this.mInTransition = true;
            this.mTransitionPosition = f9;
            this.mTransitionLastPosition = f9;
            invalidate();
        }
    }

    public boolean applyViewTransition(int i6, p pVar) {
        D d6 = this.mScene;
        if (d6 != null) {
            ArrayList arrayList = (ArrayList) d6.f5355r.f430m;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                G g = (G) obj;
                if (g.f5399a == i6) {
                    ArrayList arrayList2 = (ArrayList) g.f5403f.f5455a.get(-1);
                    if (arrayList2 != null) {
                        pVar.f5545w.addAll(arrayList2);
                        return true;
                    }
                    return true;
                }
            }
        }
        return DEBUG;
    }

    public androidx.constraintlayout.widget.p cloneConstraintSet(int i6) {
        D d6 = this.mScene;
        if (d6 == null) {
            return null;
        }
        androidx.constraintlayout.widget.p b2 = d6.b(i6);
        androidx.constraintlayout.widget.p pVar = new androidx.constraintlayout.widget.p();
        pVar.f(b2);
        return pVar;
    }

    public void disableAutoTransition(boolean z5) {
        D d6 = this.mScene;
        if (d6 == null) {
            return;
        }
        d6.f5343d = z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x037c  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchDraw(Canvas canvas) {
        char c6;
        Iterator<p> it;
        int i6;
        int i7;
        int i8;
        y.k kVar;
        y.k kVar2;
        y.f fVar;
        y.f fVar2;
        A a6;
        Paint paint;
        A a7;
        Paint paint2;
        Paint paint3;
        C2162e c2162e;
        int size;
        int i9;
        double d6;
        C2159b c2159b;
        ArrayList arrayList;
        String resourceEntryName;
        String resourceEntryName2;
        String str;
        C0031n c0031n;
        ArrayList arrayList2;
        ArrayList<Object> arrayList3 = this.mDecoratorsHelpers;
        if (arrayList3 != null) {
            Iterator<Object> it2 = arrayList3.iterator();
            if (it2.hasNext()) {
                throw AbstractC1854a.m(it2);
            }
        }
        evaluate(DEBUG);
        D d7 = this.mScene;
        if (d7 != null && (c0031n = d7.f5355r) != null && (arrayList2 = (ArrayList) c0031n.f432o) != null) {
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj = arrayList2.get(i10);
                i10++;
                ((F) obj).a();
            }
            ArrayList arrayList4 = (ArrayList) c0031n.f432o;
            ArrayList arrayList5 = (ArrayList) c0031n.f433p;
            arrayList4.removeAll(arrayList5);
            arrayList5.clear();
            if (((ArrayList) c0031n.f432o).isEmpty()) {
                c0031n.f432o = null;
            }
        }
        super.dispatchDraw(canvas);
        if (this.mScene != null) {
            if ((this.mDebugPath & 1) == 1 && !isInEditMode()) {
                this.mFrames++;
                long nanoTime = getNanoTime();
                long j6 = this.mLastDrawTime;
                if (j6 != -1) {
                    if (nanoTime - j6 > 200000000) {
                        this.mLastFps = ((int) ((this.mFrames / (((float) r10) * 1.0E-9f)) * 100.0f)) / 100.0f;
                        this.mFrames = 0;
                        this.mLastDrawTime = nanoTime;
                    }
                } else {
                    this.mLastDrawTime = nanoTime;
                }
                Paint paint4 = new Paint();
                paint4.setTextSize(42.0f);
                float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
                StringBuilder sb = new StringBuilder();
                sb.append(this.mLastFps);
                sb.append(" fps ");
                int i11 = this.mBeginState;
                String str2 = "UNDEFINED";
                if (i11 == -1) {
                    resourceEntryName = "UNDEFINED";
                } else {
                    resourceEntryName = getContext().getResources().getResourceEntryName(i11);
                }
                String q5 = Up.q(sb, resourceEntryName, " -> ");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(q5);
                int i12 = this.mEndState;
                if (i12 == -1) {
                    resourceEntryName2 = "UNDEFINED";
                } else {
                    resourceEntryName2 = getContext().getResources().getResourceEntryName(i12);
                }
                sb2.append(resourceEntryName2);
                sb2.append(" (progress: ");
                sb2.append(progress);
                sb2.append(" ) state=");
                int i13 = this.mCurrentState;
                if (i13 == -1) {
                    str = "undefined";
                } else {
                    if (i13 != -1) {
                        str2 = getContext().getResources().getResourceEntryName(i13);
                    }
                    str = str2;
                }
                sb2.append(str);
                String sb3 = sb2.toString();
                paint4.setColor(-16777216);
                canvas.drawText(sb3, 11.0f, getHeight() - 29, paint4);
                paint4.setColor(-7864184);
                canvas.drawText(sb3, 10.0f, getHeight() - 30, paint4);
            }
            if (this.mDebugPath > 1) {
                if (this.mDevModeDraw == null) {
                    this.mDevModeDraw = new t(this);
                }
                t tVar = this.mDevModeDraw;
                HashMap<View, p> hashMap = this.mFrameArrayList;
                int c7 = this.mScene.c();
                int i14 = this.mDebugPath;
                tVar.getClass();
                if (hashMap != null && hashMap.size() != 0) {
                    canvas.save();
                    MotionLayout motionLayout = tVar.f5566n;
                    boolean isInEditMode = motionLayout.isInEditMode();
                    Paint paint5 = tVar.e;
                    if (!isInEditMode && (i14 & 1) == 2) {
                        StringBuilder sb4 = new StringBuilder();
                        c6 = 0;
                        sb4.append(motionLayout.getContext().getResources().getResourceName(motionLayout.mEndState));
                        sb4.append(":");
                        sb4.append(motionLayout.getProgress());
                        String sb5 = sb4.toString();
                        canvas.drawText(sb5, 10.0f, motionLayout.getHeight() - 30, tVar.f5560h);
                        canvas.drawText(sb5, 11.0f, motionLayout.getHeight() - 29, paint5);
                    } else {
                        c6 = 0;
                    }
                    Iterator<p> it3 = hashMap.values().iterator();
                    while (it3.hasNext()) {
                        p next = it3.next();
                        int i15 = next.f5529f.f5306l;
                        ArrayList arrayList6 = next.f5543u;
                        int size3 = arrayList6.size();
                        int i16 = 0;
                        while (i16 < size3) {
                            Object obj2 = arrayList6.get(i16);
                            i16++;
                            i15 = Math.max(i15, ((A) obj2).f5306l);
                        }
                        int max = Math.max(i15, next.g.f5306l);
                        if (i14 > 0 && max == 0) {
                            max = 1;
                        }
                        if (max != 0) {
                            float[] fArr = tVar.f5557c;
                            if (fArr != null) {
                                double[] B5 = next.f5532j[c6].B();
                                int[] iArr = tVar.f5556b;
                                if (iArr != null) {
                                    int size4 = arrayList6.size();
                                    int i17 = 0;
                                    int i18 = 0;
                                    while (i17 < size4) {
                                        Object obj3 = arrayList6.get(i17);
                                        i17++;
                                        iArr[i18] = ((A) obj3).f5319y;
                                        i18++;
                                    }
                                }
                                int i19 = 0;
                                int i20 = 0;
                                while (i19 < B5.length) {
                                    next.f5532j[c6].x(B5[i19], next.f5538p);
                                    next.f5529f.c(B5[i19], next.f5537o, next.f5538p, fArr, i20);
                                    i20 += 2;
                                    i19++;
                                    it3 = it3;
                                }
                                it = it3;
                                i6 = i20 / 2;
                            } else {
                                it = it3;
                                i6 = 0;
                            }
                            tVar.f5563k = i6;
                            if (max >= 1) {
                                int i21 = c7 / 16;
                                float[] fArr2 = tVar.f5555a;
                                if (fArr2 == null || fArr2.length != i21 * 2) {
                                    tVar.f5555a = new float[i21 * 2];
                                    tVar.f5558d = new Path();
                                }
                                int i22 = tVar.f5565m;
                                float f6 = i22;
                                canvas.translate(f6, f6);
                                paint5.setColor(1996488704);
                                Paint paint6 = tVar.f5561i;
                                paint6.setColor(1996488704);
                                Paint paint7 = tVar.f5559f;
                                paint7.setColor(1996488704);
                                Paint paint8 = tVar.g;
                                paint8.setColor(1996488704);
                                float[] fArr3 = tVar.f5555a;
                                float f7 = 1.0f / (i21 - 1);
                                float f8 = 1.0f;
                                HashMap hashMap2 = next.f5547y;
                                i7 = c7;
                                if (hashMap2 == null) {
                                    kVar = null;
                                } else {
                                    kVar = (y.k) hashMap2.get("translationX");
                                }
                                i8 = i14;
                                HashMap hashMap3 = next.f5547y;
                                if (hashMap3 == null) {
                                    kVar2 = null;
                                } else {
                                    kVar2 = (y.k) hashMap3.get("translationY");
                                }
                                HashMap hashMap4 = next.f5548z;
                                if (hashMap4 == null) {
                                    fVar = null;
                                } else {
                                    fVar = (y.f) hashMap4.get("translationX");
                                }
                                HashMap hashMap5 = next.f5548z;
                                if (hashMap5 == null) {
                                    fVar2 = null;
                                } else {
                                    fVar2 = (y.f) hashMap5.get("translationY");
                                }
                                int i23 = 0;
                                while (true) {
                                    a6 = next.f5529f;
                                    float f9 = Float.NaN;
                                    paint = paint8;
                                    if (i23 >= i21) {
                                        break;
                                    }
                                    float f10 = i23 * f7;
                                    int i24 = i21;
                                    float f11 = next.f5536n;
                                    if (f11 != f8) {
                                        float f12 = next.f5535m;
                                        if (f10 < f12) {
                                            f10 = 0.0f;
                                        }
                                        if (f10 > f12) {
                                            paint2 = paint6;
                                            paint3 = paint7;
                                            if (f10 < 1.0d) {
                                                f10 = Math.min((f10 - f12) * f11, 1.0f);
                                                double d8 = f10;
                                                c2162e = a6.f5305k;
                                                size = arrayList6.size();
                                                i9 = 0;
                                                float f13 = 0.0f;
                                                while (i9 < size) {
                                                    Object obj4 = arrayList6.get(i9);
                                                    i9++;
                                                    A a8 = (A) obj4;
                                                    int i25 = size;
                                                    C2162e c2162e2 = a8.f5305k;
                                                    if (c2162e2 != null) {
                                                        float f14 = a8.f5307m;
                                                        if (f14 < f10) {
                                                            f13 = f14;
                                                            c2162e = c2162e2;
                                                        } else if (Float.isNaN(f9)) {
                                                            f9 = a8.f5307m;
                                                        }
                                                    }
                                                    size = i25;
                                                }
                                                if (c2162e != null) {
                                                    if (Float.isNaN(f9)) {
                                                        f9 = 1.0f;
                                                    }
                                                    d6 = (((float) c2162e.a((f10 - f13) / r17)) * (f9 - f13)) + f13;
                                                } else {
                                                    d6 = d8;
                                                }
                                                next.f5532j[c6].x(d6, next.f5538p);
                                                c2159b = next.f5533k;
                                                if (c2159b != null) {
                                                    double[] dArr = next.f5538p;
                                                    arrayList = arrayList6;
                                                    if (dArr.length > 0) {
                                                        c2159b.x(d6, dArr);
                                                    }
                                                } else {
                                                    arrayList = arrayList6;
                                                }
                                                int i26 = i23 * 2;
                                                next.f5529f.c(d6, next.f5537o, next.f5538p, fArr3, i26);
                                                if (fVar != null) {
                                                    fArr3[i26] = fVar.a(f10) + fArr3[i26];
                                                } else if (kVar != null) {
                                                    fArr3[i26] = kVar.a(f10) + fArr3[i26];
                                                }
                                                if (fVar2 != null) {
                                                    int i27 = i26 + 1;
                                                    fArr3[i27] = fVar2.a(f10) + fArr3[i27];
                                                } else if (kVar2 != null) {
                                                    int i28 = i26 + 1;
                                                    fArr3[i28] = kVar2.a(f10) + fArr3[i28];
                                                }
                                                i23++;
                                                paint8 = paint;
                                                i21 = i24;
                                                paint6 = paint2;
                                                paint7 = paint3;
                                                arrayList6 = arrayList;
                                                f8 = 1.0f;
                                            }
                                            double d82 = f10;
                                            c2162e = a6.f5305k;
                                            size = arrayList6.size();
                                            i9 = 0;
                                            float f132 = 0.0f;
                                            while (i9 < size) {
                                            }
                                            if (c2162e != null) {
                                            }
                                            next.f5532j[c6].x(d6, next.f5538p);
                                            c2159b = next.f5533k;
                                            if (c2159b != null) {
                                            }
                                            int i262 = i23 * 2;
                                            next.f5529f.c(d6, next.f5537o, next.f5538p, fArr3, i262);
                                            if (fVar != null) {
                                            }
                                            if (fVar2 != null) {
                                            }
                                            i23++;
                                            paint8 = paint;
                                            i21 = i24;
                                            paint6 = paint2;
                                            paint7 = paint3;
                                            arrayList6 = arrayList;
                                            f8 = 1.0f;
                                        }
                                    }
                                    paint2 = paint6;
                                    paint3 = paint7;
                                    double d822 = f10;
                                    c2162e = a6.f5305k;
                                    size = arrayList6.size();
                                    i9 = 0;
                                    float f1322 = 0.0f;
                                    while (i9 < size) {
                                    }
                                    if (c2162e != null) {
                                    }
                                    next.f5532j[c6].x(d6, next.f5538p);
                                    c2159b = next.f5533k;
                                    if (c2159b != null) {
                                    }
                                    int i2622 = i23 * 2;
                                    next.f5529f.c(d6, next.f5537o, next.f5538p, fArr3, i2622);
                                    if (fVar != null) {
                                    }
                                    if (fVar2 != null) {
                                    }
                                    i23++;
                                    paint8 = paint;
                                    i21 = i24;
                                    paint6 = paint2;
                                    paint7 = paint3;
                                    arrayList6 = arrayList;
                                    f8 = 1.0f;
                                }
                                tVar.a(canvas, max, tVar.f5563k, next);
                                paint5.setColor(-21965);
                                paint7.setColor(-2067046);
                                paint6.setColor(-2067046);
                                paint.setColor(-13391360);
                                float f15 = -i22;
                                canvas.translate(f15, f15);
                                tVar.a(canvas, max, tVar.f5563k, next);
                                if (max == 5) {
                                    tVar.f5558d.reset();
                                    int i29 = 0;
                                    while (i29 <= MAX_KEY_FRAMES) {
                                        next.f5532j[c6].x(next.a(i29 / MAX_KEY_FRAMES, null), next.f5538p);
                                        int[] iArr2 = next.f5537o;
                                        double[] dArr2 = next.f5538p;
                                        float f16 = a6.f5309o;
                                        float f17 = a6.f5310p;
                                        float f18 = a6.f5311q;
                                        float f19 = a6.f5312r;
                                        int i30 = 0;
                                        while (i30 < iArr2.length) {
                                            int[] iArr3 = iArr2;
                                            float f20 = (float) dArr2[i30];
                                            int i31 = iArr3[i30];
                                            if (i31 != 1) {
                                                if (i31 != 2) {
                                                    if (i31 != 3) {
                                                        if (i31 == 4) {
                                                            f19 = f20;
                                                        }
                                                    } else {
                                                        f18 = f20;
                                                    }
                                                } else {
                                                    f17 = f20;
                                                }
                                            } else {
                                                f16 = f20;
                                            }
                                            i30++;
                                            iArr2 = iArr3;
                                        }
                                        if (a6.f5317w != null) {
                                            double d9 = 0.0f;
                                            double d10 = f16;
                                            a7 = a6;
                                            double d11 = f17;
                                            float sin = (float) (((Math.sin(d11) * d10) + d9) - (f18 / 2.0f));
                                            f17 = (float) ((d9 - (Math.cos(d11) * d10)) - (f19 / 2.0f));
                                            f16 = sin;
                                        } else {
                                            a7 = a6;
                                        }
                                        float f21 = f18 + f16;
                                        float f22 = f19 + f17;
                                        Float.isNaN(Float.NaN);
                                        Float.isNaN(Float.NaN);
                                        float f23 = f16 + 0.0f;
                                        float f24 = f17 + 0.0f;
                                        float f25 = f21 + 0.0f;
                                        float f26 = f22 + 0.0f;
                                        float[] fArr4 = tVar.f5562j;
                                        fArr4[c6] = f23;
                                        fArr4[1] = f24;
                                        fArr4[2] = f25;
                                        fArr4[3] = f24;
                                        fArr4[4] = f25;
                                        fArr4[5] = f26;
                                        fArr4[6] = f23;
                                        fArr4[7] = f26;
                                        tVar.f5558d.moveTo(f23, f24);
                                        tVar.f5558d.lineTo(fArr4[2], fArr4[3]);
                                        tVar.f5558d.lineTo(fArr4[4], fArr4[5]);
                                        tVar.f5558d.lineTo(fArr4[6], fArr4[7]);
                                        tVar.f5558d.close();
                                        i29++;
                                        a6 = a7;
                                    }
                                    paint5.setColor(1140850688);
                                    canvas.translate(2.0f, 2.0f);
                                    canvas.drawPath(tVar.f5558d, paint5);
                                    canvas.translate(-2.0f, -2.0f);
                                    paint5.setColor(-65536);
                                    canvas.drawPath(tVar.f5558d, paint5);
                                    it3 = it;
                                    c7 = i7;
                                    i14 = i8;
                                }
                            } else {
                                i7 = c7;
                                i8 = i14;
                            }
                            it3 = it;
                            c7 = i7;
                            i14 = i8;
                        }
                    }
                    canvas.restore();
                }
            }
            ArrayList<Object> arrayList7 = this.mDecoratorsHelpers;
            if (arrayList7 != null) {
                Iterator<Object> it4 = arrayList7.iterator();
                if (it4.hasNext()) {
                    throw AbstractC1854a.m(it4);
                }
            }
        }
    }

    public void enableTransition(int i6, boolean z5) {
        C transition = getTransition(i6);
        int i7 = 0;
        if (z5) {
            transition.f5336o = DEBUG;
            return;
        }
        D d6 = this.mScene;
        if (transition == d6.f5342c) {
            ArrayList i8 = d6.i(this.mCurrentState);
            int size = i8.size();
            while (true) {
                if (i7 >= size) {
                    break;
                }
                Object obj = i8.get(i7);
                i7++;
                C c6 = (C) obj;
                if (!c6.f5336o) {
                    this.mScene.f5342c = c6;
                    break;
                }
            }
        }
        transition.f5336o = true;
    }

    public void enableViewTransition(int i6, boolean z5) {
        D d6 = this.mScene;
        if (d6 != null) {
            ArrayList arrayList = (ArrayList) d6.f5355r.f430m;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                G g = (G) obj;
                if (g.f5399a == i6) {
                    g.f5401c = !z5;
                    return;
                }
            }
        }
    }

    public void endTrigger(boolean z5) {
        float f6;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            p pVar = this.mFrameArrayList.get(getChildAt(i6));
            if (pVar != null && "button".equals(com.bumptech.glide.d.v(pVar.f5526b)) && pVar.f5517A != null) {
                int i7 = 0;
                while (true) {
                    m[] mVarArr = pVar.f5517A;
                    if (i7 < mVarArr.length) {
                        m mVar = mVarArr[i7];
                        if (z5) {
                            f6 = -100.0f;
                        } else {
                            f6 = 100.0f;
                        }
                        mVar.g(pVar.f5526b, f6);
                        i7++;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void evaluate(boolean z5) {
        float f6;
        boolean z6;
        char c6;
        z zVar;
        int childCount;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i6;
        float f7;
        boolean z7;
        int i7;
        if (this.mTransitionLastTime == -1) {
            this.mTransitionLastTime = getNanoTime();
        }
        float f8 = this.mTransitionLastPosition;
        if (f8 > 0.0f && f8 < 1.0f) {
            this.mCurrentState = -1;
        }
        boolean z8 = this.mKeepAnimating;
        boolean z9 = true;
        boolean z10 = DEBUG;
        if (!z8 && (!this.mInTransition || (!z5 && this.mTransitionGoalPosition == f8))) {
            f7 = 1.0f;
        } else {
            float signum = Math.signum(this.mTransitionGoalPosition - f8);
            long nanoTime = getNanoTime();
            Interpolator interpolator3 = this.mInterpolator;
            if (!(interpolator3 instanceof q)) {
                f6 = ((((float) (nanoTime - this.mTransitionLastTime)) * signum) * 1.0E-9f) / this.mTransitionDuration;
            } else {
                f6 = 0.0f;
            }
            float f9 = this.mTransitionLastPosition + f6;
            if (this.mTransitionInstantly) {
                f9 = this.mTransitionGoalPosition;
            }
            if ((signum > 0.0f && f9 >= this.mTransitionGoalPosition) || (signum <= 0.0f && f9 <= this.mTransitionGoalPosition)) {
                f9 = this.mTransitionGoalPosition;
                this.mInTransition = DEBUG;
                z6 = true;
            } else {
                z6 = DEBUG;
            }
            this.mTransitionLastPosition = f9;
            this.mTransitionPosition = f9;
            this.mTransitionLastTime = nanoTime;
            if (interpolator3 != null && !z6) {
                if (this.mTemporalInterpolator) {
                    float interpolation2 = interpolator3.getInterpolation(((float) (nanoTime - this.mAnimationStartTime)) * 1.0E-9f);
                    Interpolator interpolator4 = this.mInterpolator;
                    C2246a c2246a = this.mStopLogic;
                    if (interpolator4 == c2246a) {
                        if (c2246a.f25079c.a()) {
                            c6 = 2;
                        } else {
                            c6 = 1;
                        }
                    } else {
                        c6 = 0;
                    }
                    this.mTransitionLastPosition = interpolation2;
                    this.mTransitionLastTime = nanoTime;
                    Interpolator interpolator5 = this.mInterpolator;
                    if (interpolator5 instanceof q) {
                        float a6 = ((q) interpolator5).a();
                        this.mLastVelocity = a6;
                        if (Math.abs(a6) * this.mTransitionDuration <= EPSILON && c6 == 2) {
                            this.mInTransition = DEBUG;
                        }
                        if (a6 > 0.0f && interpolation2 >= 1.0f) {
                            this.mTransitionLastPosition = 1.0f;
                            this.mInTransition = DEBUG;
                            interpolation2 = 1.0f;
                        }
                        if (a6 < 0.0f && interpolation2 <= 0.0f) {
                            this.mTransitionLastPosition = 0.0f;
                            this.mInTransition = DEBUG;
                            f9 = 0.0f;
                            if (Math.abs(this.mLastVelocity) > EPSILON) {
                                setState(z.f5580m);
                            }
                            zVar = z.f5581n;
                            if (c6 != 1) {
                                if ((signum > 0.0f && f9 >= this.mTransitionGoalPosition) || (signum <= 0.0f && f9 <= this.mTransitionGoalPosition)) {
                                    f9 = this.mTransitionGoalPosition;
                                    this.mInTransition = DEBUG;
                                }
                                if (f9 >= 1.0f || f9 <= 0.0f) {
                                    this.mInTransition = DEBUG;
                                    setState(zVar);
                                }
                            }
                            childCount = getChildCount();
                            this.mKeepAnimating = DEBUG;
                            long nanoTime2 = getNanoTime();
                            this.mPostInterpolationPosition = f9;
                            interpolator = this.mProgressInterpolator;
                            if (interpolator == null) {
                                interpolation = f9;
                            } else {
                                interpolation = interpolator.getInterpolation(f9);
                            }
                            interpolator2 = this.mProgressInterpolator;
                            if (interpolator2 != null) {
                                float interpolation3 = interpolator2.getInterpolation((signum / this.mTransitionDuration) + f9);
                                this.mLastVelocity = interpolation3;
                                this.mLastVelocity = interpolation3 - this.mProgressInterpolator.getInterpolation(f9);
                            }
                            for (i6 = 0; i6 < childCount; i6++) {
                                View childAt = getChildAt(i6);
                                p pVar = this.mFrameArrayList.get(childAt);
                                if (pVar != null) {
                                    this.mKeepAnimating = pVar.e(interpolation, nanoTime2, childAt, this.mKeyCache) | this.mKeepAnimating;
                                }
                            }
                            f7 = 1.0f;
                            if ((signum <= 0.0f && f9 >= this.mTransitionGoalPosition) || (signum <= 0.0f && f9 <= this.mTransitionGoalPosition)) {
                                z7 = true;
                            } else {
                                z7 = DEBUG;
                            }
                            if (!this.mKeepAnimating && !this.mInTransition && z7) {
                                setState(zVar);
                            }
                            if (this.mMeasureDuringTransition) {
                                requestLayout();
                            }
                            this.mKeepAnimating = (!z7) | this.mKeepAnimating;
                            if (f9 <= 0.0f && (i7 = this.mBeginState) != -1 && this.mCurrentState != i7) {
                                this.mCurrentState = i7;
                                this.mScene.b(i7).a(this);
                                setState(zVar);
                                z10 = true;
                            }
                            if (f9 >= 1.0d) {
                                int i8 = this.mCurrentState;
                                int i9 = this.mEndState;
                                if (i8 != i9) {
                                    this.mCurrentState = i9;
                                    this.mScene.b(i9).a(this);
                                    setState(zVar);
                                    z10 = true;
                                }
                            }
                            if (this.mKeepAnimating && !this.mInTransition) {
                                if ((signum > 0.0f && f9 == 1.0f) || (signum < 0.0f && f9 == 0.0f)) {
                                    setState(zVar);
                                }
                            } else {
                                invalidate();
                            }
                            if (!this.mKeepAnimating && !this.mInTransition && ((signum > 0.0f && f9 == 1.0f) || (signum < 0.0f && f9 == 0.0f))) {
                                onNewStateAttachHandlers();
                            }
                        }
                    }
                    f9 = interpolation2;
                    if (Math.abs(this.mLastVelocity) > EPSILON) {
                    }
                    zVar = z.f5581n;
                    if (c6 != 1) {
                    }
                    childCount = getChildCount();
                    this.mKeepAnimating = DEBUG;
                    long nanoTime22 = getNanoTime();
                    this.mPostInterpolationPosition = f9;
                    interpolator = this.mProgressInterpolator;
                    if (interpolator == null) {
                    }
                    interpolator2 = this.mProgressInterpolator;
                    if (interpolator2 != null) {
                    }
                    while (i6 < childCount) {
                    }
                    f7 = 1.0f;
                    if (signum <= 0.0f) {
                    }
                    z7 = DEBUG;
                    if (!this.mKeepAnimating) {
                        setState(zVar);
                    }
                    if (this.mMeasureDuringTransition) {
                    }
                    this.mKeepAnimating = (!z7) | this.mKeepAnimating;
                    if (f9 <= 0.0f) {
                        this.mCurrentState = i7;
                        this.mScene.b(i7).a(this);
                        setState(zVar);
                        z10 = true;
                    }
                    if (f9 >= 1.0d) {
                    }
                    if (this.mKeepAnimating) {
                    }
                    invalidate();
                    if (!this.mKeepAnimating) {
                        onNewStateAttachHandlers();
                    }
                } else {
                    float interpolation4 = interpolator3.getInterpolation(f9);
                    Interpolator interpolator6 = this.mInterpolator;
                    if (interpolator6 instanceof q) {
                        this.mLastVelocity = ((q) interpolator6).a();
                    } else {
                        this.mLastVelocity = ((interpolator6.getInterpolation(f9 + f6) - interpolation4) * signum) / f6;
                    }
                    f9 = interpolation4;
                }
            } else {
                this.mLastVelocity = f6;
            }
            c6 = 0;
            if (Math.abs(this.mLastVelocity) > EPSILON) {
            }
            zVar = z.f5581n;
            if (c6 != 1) {
            }
            childCount = getChildCount();
            this.mKeepAnimating = DEBUG;
            long nanoTime222 = getNanoTime();
            this.mPostInterpolationPosition = f9;
            interpolator = this.mProgressInterpolator;
            if (interpolator == null) {
            }
            interpolator2 = this.mProgressInterpolator;
            if (interpolator2 != null) {
            }
            while (i6 < childCount) {
            }
            f7 = 1.0f;
            if (signum <= 0.0f) {
            }
            z7 = DEBUG;
            if (!this.mKeepAnimating) {
            }
            if (this.mMeasureDuringTransition) {
            }
            this.mKeepAnimating = (!z7) | this.mKeepAnimating;
            if (f9 <= 0.0f) {
            }
            if (f9 >= 1.0d) {
            }
            if (this.mKeepAnimating) {
            }
            invalidate();
            if (!this.mKeepAnimating) {
            }
        }
        float f10 = this.mTransitionLastPosition;
        if (f10 >= f7) {
            int i10 = this.mCurrentState;
            int i11 = this.mEndState;
            if (i10 == i11) {
                z9 = z10;
            }
            this.mCurrentState = i11;
        } else {
            if (f10 <= 0.0f) {
                int i12 = this.mCurrentState;
                int i13 = this.mBeginState;
                if (i12 == i13) {
                    z9 = z10;
                }
                this.mCurrentState = i13;
            }
            this.mNeedsFireTransitionCompleted |= z10;
            if (z10 && !this.mInLayout) {
                requestLayout();
            }
            this.mTransitionPosition = this.mTransitionLastPosition;
        }
        z10 = z9;
        this.mNeedsFireTransitionCompleted |= z10;
        if (z10) {
            requestLayout();
        }
        this.mTransitionPosition = this.mTransitionLastPosition;
    }

    public void fireTransitionCompleted() {
        int i6;
        CopyOnWriteArrayList<y> copyOnWriteArrayList;
        if ((this.mTransitionListener != null || ((copyOnWriteArrayList = this.mTransitionListeners) != null && !copyOnWriteArrayList.isEmpty())) && this.mListenerState == -1) {
            this.mListenerState = this.mCurrentState;
            if (!this.mTransitionCompleted.isEmpty()) {
                ArrayList<Integer> arrayList = this.mTransitionCompleted;
                i6 = arrayList.get(arrayList.size() - 1).intValue();
            } else {
                i6 = -1;
            }
            int i7 = this.mCurrentState;
            if (i6 != i7 && i7 != -1) {
                this.mTransitionCompleted.add(Integer.valueOf(i7));
            }
        }
        A();
        Runnable runnable = this.mOnComplete;
        if (runnable != null) {
            runnable.run();
            this.mOnComplete = null;
        }
        int[] iArr = this.mScheduledTransitionTo;
        if (iArr != null && this.mScheduledTransitions > 0) {
            transitionToState(iArr[0]);
            int[] iArr2 = this.mScheduledTransitionTo;
            System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
            this.mScheduledTransitions--;
        }
    }

    public void fireTrigger(int i6, boolean z5, float f6) {
        y yVar = this.mTransitionListener;
        if (yVar != null) {
            yVar.getClass();
        }
        CopyOnWriteArrayList<y> copyOnWriteArrayList = this.mTransitionListeners;
        if (copyOnWriteArrayList != null) {
            Iterator<y> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
    }

    public void getAnchorDpDt(int i6, float f6, float f7, float f8, float[] fArr) {
        HashMap<View, p> hashMap = this.mFrameArrayList;
        View viewById = getViewById(i6);
        p pVar = hashMap.get(viewById);
        if (pVar != null) {
            pVar.c(f6, f7, f8, fArr);
            float y5 = viewById.getY();
            this.mLastPos = f6;
            this.mLastY = y5;
            return;
        }
        if (viewById == null) {
            new StringBuilder("").append(i6);
        } else {
            viewById.getContext().getResources().getResourceName(i6);
        }
    }

    public androidx.constraintlayout.widget.p getConstraintSet(int i6) {
        D d6 = this.mScene;
        if (d6 == null) {
            return null;
        }
        return d6.b(i6);
    }

    public int[] getConstraintSetIds() {
        D d6 = this.mScene;
        if (d6 == null) {
            return null;
        }
        SparseArray sparseArray = d6.f5345h;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i6 = 0; i6 < size; i6++) {
            iArr[i6] = sparseArray.keyAt(i6);
        }
        return iArr;
    }

    public String getConstraintSetNames(int i6) {
        D d6 = this.mScene;
        if (d6 == null) {
            return null;
        }
        for (Map.Entry entry : d6.f5346i.entrySet()) {
            Integer num = (Integer) entry.getValue();
            if (num != null && num.intValue() == i6) {
                return (String) entry.getKey();
            }
        }
        return null;
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public ArrayList<C> getDefinedTransitions() {
        D d6 = this.mScene;
        if (d6 == null) {
            return null;
        }
        return d6.e;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, androidx.constraintlayout.motion.widget.a] */
    public C0177a getDesignTool() {
        if (this.mDesignTool == null) {
            this.mDesignTool = new Object();
        }
        return this.mDesignTool;
    }

    public int getEndState() {
        return this.mEndState;
    }

    public int[] getMatchingConstraintSetIds(String... strArr) {
        D d6 = this.mScene;
        if (d6 == null) {
            return null;
        }
        SparseArray sparseArray = d6.f5345h;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            androidx.constraintlayout.widget.p pVar = (androidx.constraintlayout.widget.p) sparseArray.valueAt(i7);
            int keyAt = sparseArray.keyAt(i7);
            pVar.getClass();
            int length = strArr.length;
            int i8 = 0;
            while (true) {
                if (i8 < length) {
                    String str = strArr[i8];
                    for (String str2 : pVar.f5817c) {
                        if (str2.equals(str)) {
                            break;
                        }
                    }
                } else {
                    String[] strArr2 = pVar.f5817c;
                    iArr[i6] = keyAt;
                    i6++;
                    break;
                }
                i8++;
            }
        }
        return Arrays.copyOf(iArr, i6);
    }

    public p getMotionController(int i6) {
        return this.mFrameArrayList.get(findViewById(i6));
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.mTransitionLastPosition;
    }

    public D getScene() {
        return this.mScene;
    }

    public int getStartState() {
        return this.mBeginState;
    }

    public float getTargetPosition() {
        return this.mTransitionGoalPosition;
    }

    public C getTransition(int i6) {
        ArrayList arrayList = this.mScene.e;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C c6 = (C) obj;
            if (c6.f5324a == i6) {
                return c6;
            }
        }
        return null;
    }

    public Bundle getTransitionState() {
        if (this.mStateCache == null) {
            this.mStateCache = new x(this);
        }
        x xVar = this.mStateCache;
        MotionLayout motionLayout = xVar.e;
        xVar.f5577d = motionLayout.mEndState;
        xVar.f5576c = motionLayout.mBeginState;
        xVar.f5575b = motionLayout.getVelocity();
        xVar.f5574a = motionLayout.getProgress();
        x xVar2 = this.mStateCache;
        xVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", xVar2.f5574a);
        bundle.putFloat("motion.velocity", xVar2.f5575b);
        bundle.putInt("motion.StartState", xVar2.f5576c);
        bundle.putInt("motion.EndState", xVar2.f5577d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        if (this.mScene != null) {
            this.mTransitionDuration = r0.c() / 1000.0f;
        }
        return this.mTransitionDuration * 1000.0f;
    }

    public float getVelocity() {
        return this.mLastVelocity;
    }

    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object, G.a] */
    public void getViewVelocity(View view, float f6, float f7, float[] fArr, int i6) {
        float[] fArr2;
        float f8;
        char c6;
        char c7;
        y.k kVar;
        y.k kVar2;
        y.k kVar3;
        y.k kVar4;
        y.k kVar5;
        y.f fVar;
        y.f fVar2;
        y.f fVar3;
        y.f fVar4;
        y.f fVar5;
        y.f fVar6;
        float[] fArr3;
        y.k kVar6;
        float[] fArr4;
        y.f fVar7;
        double[] dArr;
        float f9 = this.mLastVelocity;
        float f10 = this.mTransitionLastPosition;
        if (this.mInterpolator != null) {
            float signum = Math.signum(this.mTransitionGoalPosition - f10);
            float interpolation = this.mInterpolator.getInterpolation(this.mTransitionLastPosition + EPSILON);
            float interpolation2 = this.mInterpolator.getInterpolation(this.mTransitionLastPosition);
            f9 = (((interpolation - interpolation2) / EPSILON) * signum) / this.mTransitionDuration;
            f10 = interpolation2;
        }
        Interpolator interpolator = this.mInterpolator;
        if (interpolator instanceof q) {
            f9 = ((q) interpolator).a();
        }
        float f11 = f9;
        p pVar = this.mFrameArrayList.get(view);
        if ((i6 & 1) == 0) {
            int width = view.getWidth();
            int height = view.getHeight();
            float[] fArr5 = pVar.f5544v;
            float a6 = pVar.a(f10, fArr5);
            HashMap hashMap = pVar.f5547y;
            if (hashMap == null) {
                kVar = null;
            } else {
                kVar = (y.k) hashMap.get("translationX");
            }
            HashMap hashMap2 = pVar.f5547y;
            if (hashMap2 == null) {
                kVar2 = null;
            } else {
                kVar2 = (y.k) hashMap2.get("translationY");
            }
            HashMap hashMap3 = pVar.f5547y;
            if (hashMap3 == null) {
                kVar3 = null;
            } else {
                kVar3 = (y.k) hashMap3.get("rotation");
            }
            c6 = 1;
            HashMap hashMap4 = pVar.f5547y;
            c7 = 0;
            if (hashMap4 == null) {
                kVar4 = null;
            } else {
                kVar4 = (y.k) hashMap4.get("scaleX");
            }
            HashMap hashMap5 = pVar.f5547y;
            f8 = f11;
            if (hashMap5 == null) {
                kVar5 = null;
            } else {
                kVar5 = (y.k) hashMap5.get("scaleY");
            }
            HashMap hashMap6 = pVar.f5548z;
            if (hashMap6 == null) {
                fVar = null;
            } else {
                fVar = (y.f) hashMap6.get("translationX");
            }
            HashMap hashMap7 = pVar.f5548z;
            if (hashMap7 == null) {
                fVar2 = null;
            } else {
                fVar2 = (y.f) hashMap7.get("translationY");
            }
            HashMap hashMap8 = pVar.f5548z;
            if (hashMap8 == null) {
                fVar3 = null;
            } else {
                fVar3 = (y.f) hashMap8.get("rotation");
            }
            HashMap hashMap9 = pVar.f5548z;
            if (hashMap9 == null) {
                fVar4 = null;
            } else {
                fVar4 = (y.f) hashMap9.get("scaleX");
            }
            HashMap hashMap10 = pVar.f5548z;
            if (hashMap10 == null) {
                fVar5 = null;
            } else {
                fVar5 = (y.f) hashMap10.get("scaleY");
            }
            ?? obj = new Object();
            obj.e = 0.0f;
            obj.f1209d = 0.0f;
            obj.f1208c = 0.0f;
            obj.f1207b = 0.0f;
            obj.f1206a = 0.0f;
            if (kVar3 != null) {
                fVar6 = fVar5;
                obj.e = (float) kVar3.f25089a.z(a6);
                obj.f1210f = kVar3.a(a6);
            } else {
                fVar6 = fVar5;
            }
            if (kVar != null) {
                fArr3 = fArr5;
                kVar6 = kVar;
                obj.f1208c = (float) kVar.f25089a.z(a6);
            } else {
                fArr3 = fArr5;
                kVar6 = kVar;
            }
            if (kVar2 != null) {
                fArr4 = fArr3;
                obj.f1209d = (float) kVar2.f25089a.z(a6);
            } else {
                fArr4 = fArr3;
            }
            if (kVar4 != null) {
                obj.f1206a = (float) kVar4.f25089a.z(a6);
            }
            if (kVar5 != null) {
                obj.f1207b = (float) kVar5.f25089a.z(a6);
            }
            if (fVar3 != null) {
                obj.e = fVar3.b(a6);
            }
            if (fVar != null) {
                obj.f1208c = fVar.b(a6);
            }
            if (fVar2 != null) {
                obj.f1209d = fVar2.b(a6);
            }
            if (fVar4 != null) {
                obj.f1206a = fVar4.b(a6);
            }
            if (fVar6 != null) {
                fVar7 = fVar6;
                obj.f1207b = fVar7.b(a6);
            } else {
                fVar7 = fVar6;
            }
            C2159b c2159b = pVar.f5533k;
            if (c2159b != null) {
                double[] dArr2 = pVar.f5538p;
                if (dArr2.length > 0) {
                    double d6 = a6;
                    c2159b.x(d6, dArr2);
                    pVar.f5533k.A(d6, pVar.f5539q);
                    int[] iArr = pVar.f5537o;
                    double[] dArr3 = pVar.f5539q;
                    double[] dArr4 = pVar.f5538p;
                    pVar.f5529f.getClass();
                    A.e(f6, f7, fArr, iArr, dArr3, dArr4);
                }
                obj.a(f6, f7, width, height, fArr);
            } else if (pVar.f5532j != null) {
                double a7 = pVar.a(a6, fArr4);
                pVar.f5532j[0].A(a7, pVar.f5539q);
                pVar.f5532j[0].x(a7, pVar.f5538p);
                float f12 = fArr4[0];
                int i7 = 0;
                while (true) {
                    dArr = pVar.f5539q;
                    if (i7 >= dArr.length) {
                        break;
                    }
                    dArr[i7] = dArr[i7] * f12;
                    i7++;
                }
                int[] iArr2 = pVar.f5537o;
                double[] dArr5 = pVar.f5538p;
                pVar.f5529f.getClass();
                A.e(f6, f7, fArr, iArr2, dArr, dArr5);
                obj.a(f6, f7, width, height, fArr);
            } else {
                A a8 = pVar.g;
                float f13 = a8.f5309o;
                A a9 = pVar.f5529f;
                float f14 = f13 - a9.f5309o;
                float f15 = a8.f5310p - a9.f5310p;
                float f16 = a8.f5311q - a9.f5311q;
                float f17 = f15 + (a8.f5312r - a9.f5312r);
                fArr[0] = ((f14 + f16) * f6) + ((1.0f - f6) * f14);
                fArr[1] = (f17 * f7) + ((1.0f - f7) * f15);
                obj.e = 0.0f;
                obj.f1209d = 0.0f;
                obj.f1208c = 0.0f;
                obj.f1207b = 0.0f;
                obj.f1206a = 0.0f;
                if (kVar3 != null) {
                    obj.e = (float) kVar3.f25089a.z(a6);
                    obj.f1210f = kVar3.a(a6);
                }
                if (kVar6 != null) {
                    obj.f1208c = (float) kVar6.f25089a.z(a6);
                }
                if (kVar2 != null) {
                    obj.f1209d = (float) kVar2.f25089a.z(a6);
                }
                if (kVar4 != null) {
                    obj.f1206a = (float) kVar4.f25089a.z(a6);
                }
                if (kVar5 != null) {
                    obj.f1207b = (float) kVar5.f25089a.z(a6);
                }
                if (fVar3 != null) {
                    obj.e = fVar3.b(a6);
                }
                if (fVar != null) {
                    obj.f1208c = fVar.b(a6);
                }
                if (fVar2 != null) {
                    obj.f1209d = fVar2.b(a6);
                }
                if (fVar4 != null) {
                    obj.f1206a = fVar4.b(a6);
                }
                if (fVar7 != null) {
                    obj.f1207b = fVar7.b(a6);
                }
                fArr2 = fArr;
                obj.a(f6, f7, width, height, fArr2);
            }
            fArr2 = fArr;
        } else {
            fArr2 = fArr;
            f8 = f11;
            c6 = 1;
            c7 = 0;
            pVar.c(f10, f6, f7, fArr2);
        }
        if (i6 < 2) {
            fArr2[c7] = fArr2[c7] * f8;
            fArr2[c6] = fArr2[c6] * f8;
        }
    }

    public boolean isDelayedApplicationOfInitialState() {
        return this.mDelayedApply;
    }

    public boolean isInRotation() {
        return this.mInRotation;
    }

    public boolean isInteractionEnabled() {
        return this.mInteractionEnabled;
    }

    public boolean isViewTransitionEnabled(int i6) {
        D d6 = this.mScene;
        if (d6 != null) {
            ArrayList arrayList = (ArrayList) d6.f5355r.f430m;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                if (((G) obj).f5399a == i6) {
                    return !r4.f5401c;
                }
            }
        }
        return DEBUG;
    }

    public void jumpToState(int i6) {
        if (!isAttachedToWindow()) {
            this.mCurrentState = i6;
        }
        if (this.mBeginState == i6) {
            setProgress(0.0f);
        } else if (this.mEndState == i6) {
            setProgress(1.0f);
        } else {
            setTransition(i6, i6);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i6) {
        int rotation;
        C c6;
        if (i6 != 0) {
            try {
                D d6 = new D(getContext(), this, i6);
                this.mScene = d6;
                int i7 = -1;
                if (this.mCurrentState == -1) {
                    this.mCurrentState = d6.h();
                    this.mBeginState = this.mScene.h();
                    C c7 = this.mScene.f5342c;
                    if (c7 != null) {
                        i7 = c7.f5326c;
                    }
                    this.mEndState = i7;
                }
                if (isAttachedToWindow()) {
                    try {
                        Display display = getDisplay();
                        if (display == null) {
                            rotation = 0;
                        } else {
                            rotation = display.getRotation();
                        }
                        this.mPreviouseRotation = rotation;
                        D d7 = this.mScene;
                        if (d7 != null) {
                            androidx.constraintlayout.widget.p b2 = d7.b(this.mCurrentState);
                            this.mScene.o(this);
                            ArrayList<Object> arrayList = this.mDecoratorsHelpers;
                            if (arrayList != null) {
                                Iterator<Object> it = arrayList.iterator();
                                if (it.hasNext()) {
                                    if (it.next() == null) {
                                        throw null;
                                    }
                                    throw new ClassCastException();
                                }
                            }
                            if (b2 != null) {
                                b2.b(this);
                            }
                            this.mBeginState = this.mCurrentState;
                        }
                        onNewStateAttachHandlers();
                        x xVar = this.mStateCache;
                        if (xVar != null) {
                            if (this.mDelayedApply) {
                                post(new r(0, this));
                                return;
                            } else {
                                xVar.a();
                                return;
                            }
                        }
                        D d8 = this.mScene;
                        if (d8 != null && (c6 = d8.f5342c) != null && c6.f5335n == 4) {
                            transitionToEnd();
                            setState(z.f5579l);
                            setState(z.f5580m);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        throw new IllegalArgumentException("unable to parse MotionScene file", e);
                    }
                }
                this.mScene = null;
                return;
            } catch (Exception e4) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e4);
            }
        }
        this.mScene = null;
    }

    public int lookUpConstraintId(String str) {
        Integer num;
        D d6 = this.mScene;
        if (d6 == null || (num = (Integer) d6.f5346i.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public v obtainVelocityTracker() {
        w wVar = w.f5572b;
        wVar.f5573a = VelocityTracker.obtain();
        return wVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C c6;
        int i6;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.mPreviouseRotation = display.getRotation();
        }
        D d6 = this.mScene;
        if (d6 != null && (i6 = this.mCurrentState) != -1) {
            androidx.constraintlayout.widget.p b2 = d6.b(i6);
            this.mScene.o(this);
            ArrayList<Object> arrayList = this.mDecoratorsHelpers;
            if (arrayList != null) {
                Iterator<Object> it = arrayList.iterator();
                if (it.hasNext()) {
                    throw AbstractC1854a.m(it);
                }
            }
            if (b2 != null) {
                b2.b(this);
            }
            this.mBeginState = this.mCurrentState;
        }
        onNewStateAttachHandlers();
        x xVar = this.mStateCache;
        if (xVar != null) {
            if (this.mDelayedApply) {
                post(new r(2, this));
                return;
            } else {
                xVar.a();
                return;
            }
        }
        D d7 = this.mScene;
        if (d7 != null && (c6 = d7.f5342c) != null && c6.f5335n == 4) {
            transitionToEnd();
            setState(z.f5579l);
            setState(z.f5580m);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x00ed, code lost:
    
        if (r15 == 0) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00fd  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        E e;
        int i6;
        RectF b2;
        MotionLayout motionLayout;
        int currentState;
        Iterator it;
        Iterator it2;
        int i7 = 1;
        D d6 = this.mScene;
        if (d6 == null || !this.mInteractionEnabled) {
            return DEBUG;
        }
        C0031n c0031n = d6.f5355r;
        if (c0031n != null && (currentState = (motionLayout = (MotionLayout) c0031n.f429l).getCurrentState()) != -1) {
            HashSet hashSet = (HashSet) c0031n.f431n;
            ArrayList arrayList = (ArrayList) c0031n.f430m;
            if (hashSet == null) {
                c0031n.f431n = new HashSet();
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    G g = (G) obj;
                    int childCount = motionLayout.getChildCount();
                    for (int i9 = 0; i9 < childCount; i9++) {
                        View childAt = motionLayout.getChildAt(i9);
                        if (g.c(childAt)) {
                            childAt.getId();
                            ((HashSet) c0031n.f431n).add(childAt);
                        }
                    }
                }
            }
            float x2 = motionEvent.getX();
            float y5 = motionEvent.getY();
            Rect rect = new Rect();
            int action = motionEvent.getAction();
            ArrayList arrayList2 = (ArrayList) c0031n.f432o;
            int i10 = 2;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                ArrayList arrayList3 = (ArrayList) c0031n.f432o;
                int size2 = arrayList3.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList3.get(i11);
                    i11 += i7;
                    F f6 = (F) obj2;
                    if (action != i7) {
                        if (action != i10) {
                            f6.getClass();
                        } else {
                            View view = f6.f5390c.f5526b;
                            Rect rect2 = f6.f5397l;
                            view.getHitRect(rect2);
                            if (!rect2.contains((int) x2, (int) y5) && !f6.f5393h) {
                                f6.b();
                            }
                        }
                    } else if (!f6.f5393h) {
                        f6.b();
                    }
                    i7 = 1;
                    i10 = 2;
                }
            }
            z5 = DEBUG;
            int i12 = 1;
            if (action == 0 || action == 1) {
                androidx.constraintlayout.widget.p constraintSet = motionLayout.getConstraintSet(currentState);
                int size3 = arrayList.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj3 = arrayList.get(i13);
                    i13 += i12;
                    G g5 = (G) obj3;
                    int i14 = g5.f5400b;
                    if (i14 == i12) {
                        if (action == 0) {
                            it = ((HashSet) c0031n.f431n).iterator();
                            while (it.hasNext()) {
                                View view2 = (View) it.next();
                                if (g5.c(view2)) {
                                    view2.getHitRect(rect);
                                    if (rect.contains((int) x2, (int) y5)) {
                                        it2 = it;
                                        g5.a(c0031n, (MotionLayout) c0031n.f429l, currentState, constraintSet, view2);
                                    } else {
                                        it2 = it;
                                    }
                                    it = it2;
                                }
                            }
                        }
                    } else {
                        if (i14 == 2) {
                            if (action != i12) {
                            }
                        } else if (i14 == 3) {
                        }
                        it = ((HashSet) c0031n.f431n).iterator();
                        while (it.hasNext()) {
                        }
                    }
                    i12 = 1;
                }
            }
        } else {
            z5 = DEBUG;
        }
        C c6 = this.mScene.f5342c;
        if (c6 != null && !c6.f5336o && (e = c6.f5333l) != null) {
            if ((motionEvent.getAction() != 0 || (b2 = e.b(this, new RectF())) == null || b2.contains(motionEvent.getX(), motionEvent.getY())) && (i6 = e.e) != -1) {
                View view3 = this.mRegionView;
                if (view3 == null || view3.getId() != i6) {
                    this.mRegionView = findViewById(i6);
                }
                if (this.mRegionView != null) {
                    this.mBoundsCheck.set(r1.getLeft(), this.mRegionView.getTop(), this.mRegionView.getRight(), this.mRegionView.getBottom());
                    if (this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY()) && !x(this.mRegionView.getLeft(), this.mRegionView.getTop(), this.mRegionView, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                    return z5;
                }
                return z5;
            }
            return z5;
        }
        return z5;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        MotionLayout motionLayout;
        this.mInLayout = true;
        try {
            if (this.mScene == null) {
                super.onLayout(z5, i6, i7, i8, i9);
                this.mInLayout = DEBUG;
                return;
            }
            motionLayout = this;
            int i10 = i8 - i6;
            int i11 = i9 - i7;
            try {
                if (motionLayout.mLastLayoutWidth == i10) {
                    if (motionLayout.mLastLayoutHeight != i11) {
                    }
                    motionLayout.mLastLayoutWidth = i10;
                    motionLayout.mLastLayoutHeight = i11;
                    motionLayout.mOldWidth = i10;
                    motionLayout.mOldHeight = i11;
                    motionLayout.mInLayout = DEBUG;
                }
                rebuildScene();
                evaluate(true);
                motionLayout.mLastLayoutWidth = i10;
                motionLayout.mLastLayoutHeight = i11;
                motionLayout.mOldWidth = i10;
                motionLayout.mOldHeight = i11;
                motionLayout.mInLayout = DEBUG;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                motionLayout.mInLayout = DEBUG;
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            motionLayout = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r7 == r9.f5571f) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f5  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i6, int i7) {
        boolean z5;
        int i8;
        boolean z6;
        int i9;
        int i10;
        float signum;
        Interpolator interpolator;
        float f6;
        float f7;
        int childCount;
        Interpolator interpolator2;
        if (this.mScene == null) {
            super.onMeasure(i6, i7);
            return;
        }
        boolean z7 = true;
        if (this.mLastWidthMeasureSpec == i6 && this.mLastHeightMeasureSpec == i7) {
            z5 = DEBUG;
        } else {
            z5 = true;
        }
        if (this.mNeedsFireTransitionCompleted) {
            this.mNeedsFireTransitionCompleted = DEBUG;
            onNewStateAttachHandlers();
            A();
            z5 = true;
        }
        if (this.mDirtyHierarchy) {
            z5 = true;
        }
        this.mLastWidthMeasureSpec = i6;
        this.mLastHeightMeasureSpec = i7;
        int h6 = this.mScene.h();
        C c6 = this.mScene.f5342c;
        if (c6 == null) {
            i8 = -1;
        } else {
            i8 = c6.f5326c;
        }
        if (!z5) {
            u uVar = this.mModel;
            if (h6 == uVar.e) {
            }
        }
        if (this.mBeginState != -1) {
            super.onMeasure(i6, i7);
            this.mModel.e(this.mScene.b(h6), this.mScene.b(i8));
            this.mModel.f();
            u uVar2 = this.mModel;
            uVar2.e = h6;
            uVar2.f5571f = i8;
            z6 = DEBUG;
            if (!this.mMeasureDuringTransition || z6) {
                int paddingBottom = getPaddingBottom() + getPaddingTop();
                int q5 = this.mLayoutWidget.q() + getPaddingRight() + getPaddingLeft();
                int k5 = this.mLayoutWidget.k() + paddingBottom;
                i9 = this.mWidthMeasureMode;
                if (i9 != Integer.MIN_VALUE || i9 == 0) {
                    q5 = (int) ((this.mPostInterpolationPosition * (this.mEndWrapWidth - r1)) + this.mStartWrapWidth);
                    requestLayout();
                }
                i10 = this.mHeightMeasureMode;
                if (i10 != Integer.MIN_VALUE || i10 == 0) {
                    k5 = (int) ((this.mPostInterpolationPosition * (this.mEndWrapHeight - r2)) + this.mStartWrapHeight);
                    requestLayout();
                }
                setMeasuredDimension(q5, k5);
            }
            signum = Math.signum(this.mTransitionGoalPosition - this.mTransitionLastPosition);
            long nanoTime = getNanoTime();
            interpolator = this.mInterpolator;
            if (interpolator instanceof C2246a) {
                f6 = ((((float) (nanoTime - this.mTransitionLastTime)) * signum) * 1.0E-9f) / this.mTransitionDuration;
            } else {
                f6 = 0.0f;
            }
            f7 = this.mTransitionLastPosition + f6;
            if (this.mTransitionInstantly) {
                f7 = this.mTransitionGoalPosition;
            }
            if ((signum <= 0.0f && f7 >= this.mTransitionGoalPosition) || (signum <= 0.0f && f7 <= this.mTransitionGoalPosition)) {
                f7 = this.mTransitionGoalPosition;
            } else {
                z7 = DEBUG;
            }
            if (interpolator != null && !z7) {
                if (!this.mTemporalInterpolator) {
                    f7 = interpolator.getInterpolation(((float) (nanoTime - this.mAnimationStartTime)) * 1.0E-9f);
                } else {
                    f7 = interpolator.getInterpolation(f7);
                }
            }
            if ((signum > 0.0f && f7 >= this.mTransitionGoalPosition) || (signum <= 0.0f && f7 <= this.mTransitionGoalPosition)) {
                f7 = this.mTransitionGoalPosition;
            }
            this.mPostInterpolationPosition = f7;
            childCount = getChildCount();
            long nanoTime2 = getNanoTime();
            interpolator2 = this.mProgressInterpolator;
            if (interpolator2 != null) {
                f7 = interpolator2.getInterpolation(f7);
            }
            float f8 = f7;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                p pVar = this.mFrameArrayList.get(childAt);
                if (pVar != null) {
                    pVar.e(f8, nanoTime2, childAt, this.mKeyCache);
                }
            }
            if (this.mMeasureDuringTransition) {
                requestLayout();
                return;
            }
            return;
        }
        if (z5) {
            super.onMeasure(i6, i7);
        }
        z6 = true;
        if (!this.mMeasureDuringTransition) {
        }
        int paddingBottom2 = getPaddingBottom() + getPaddingTop();
        int q52 = this.mLayoutWidget.q() + getPaddingRight() + getPaddingLeft();
        int k52 = this.mLayoutWidget.k() + paddingBottom2;
        i9 = this.mWidthMeasureMode;
        if (i9 != Integer.MIN_VALUE) {
        }
        q52 = (int) ((this.mPostInterpolationPosition * (this.mEndWrapWidth - r1)) + this.mStartWrapWidth);
        requestLayout();
        i10 = this.mHeightMeasureMode;
        if (i10 != Integer.MIN_VALUE) {
        }
        k52 = (int) ((this.mPostInterpolationPosition * (this.mEndWrapHeight - r2)) + this.mStartWrapHeight);
        requestLayout();
        setMeasuredDimension(q52, k52);
        signum = Math.signum(this.mTransitionGoalPosition - this.mTransitionLastPosition);
        long nanoTime3 = getNanoTime();
        interpolator = this.mInterpolator;
        if (interpolator instanceof C2246a) {
        }
        f7 = this.mTransitionLastPosition + f6;
        if (this.mTransitionInstantly) {
        }
        if (signum <= 0.0f) {
        }
        z7 = DEBUG;
        if (interpolator != null) {
            if (!this.mTemporalInterpolator) {
            }
        }
        if (signum > 0.0f) {
            f7 = this.mTransitionGoalPosition;
            this.mPostInterpolationPosition = f7;
            childCount = getChildCount();
            long nanoTime22 = getNanoTime();
            interpolator2 = this.mProgressInterpolator;
            if (interpolator2 != null) {
            }
            float f82 = f7;
            while (i11 < childCount) {
            }
            if (this.mMeasureDuringTransition) {
            }
        }
        f7 = this.mTransitionGoalPosition;
        this.mPostInterpolationPosition = f7;
        childCount = getChildCount();
        long nanoTime222 = getNanoTime();
        interpolator2 = this.mProgressInterpolator;
        if (interpolator2 != null) {
        }
        float f822 = f7;
        while (i11 < childCount) {
        }
        if (this.mMeasureDuringTransition) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        return DEBUG;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return DEBUG;
    }

    @Override // O.InterfaceC0081n
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8) {
        C c6;
        boolean z5;
        boolean z6;
        float f6;
        E e;
        float f7;
        float f8;
        E e4;
        E e6;
        E e7;
        int i9;
        D d6 = this.mScene;
        if (d6 != null && (c6 = d6.f5342c) != null && !(z5 = c6.f5336o)) {
            int i10 = -1;
            if (z5 || (e7 = c6.f5333l) == null || (i9 = e7.e) == -1 || view.getId() == i9) {
                C c7 = d6.f5342c;
                if (c7 != null && (e6 = c7.f5333l) != null) {
                    z6 = e6.f5382u;
                } else {
                    z6 = DEBUG;
                }
                if (z6) {
                    E e8 = c6.f5333l;
                    if (e8 != null && (e8.f5384w & 4) != 0) {
                        i10 = i7;
                    }
                    float f9 = this.mTransitionPosition;
                    if ((f9 == 1.0f || f9 == 0.0f) && view.canScrollVertically(i10)) {
                        return;
                    }
                }
                E e9 = c6.f5333l;
                if (e9 != null && (e9.f5384w & 1) != 0) {
                    float f10 = i6;
                    float f11 = i7;
                    C c8 = d6.f5342c;
                    if (c8 != null && (e4 = c8.f5333l) != null) {
                        f6 = 0.0f;
                        e4.f5379r.getAnchorDpDt(e4.f5367d, e4.f5379r.getProgress(), e4.f5369h, e4.g, e4.f5375n);
                        float f12 = e4.f5372k;
                        float[] fArr = e4.f5375n;
                        if (f12 != 0.0f) {
                            if (fArr[0] == 0.0f) {
                                fArr[0] = 1.0E-7f;
                            }
                            f8 = (f10 * f12) / fArr[0];
                        } else {
                            if (fArr[1] == 0.0f) {
                                fArr[1] = 1.0E-7f;
                            }
                            f8 = (f11 * e4.f5373l) / fArr[1];
                        }
                    } else {
                        f6 = 0.0f;
                        f8 = 0.0f;
                    }
                    float f13 = this.mTransitionLastPosition;
                    if ((f13 <= f6 && f8 < f6) || (f13 >= 1.0f && f8 > f6)) {
                        view.setNestedScrollingEnabled(DEBUG);
                        view.post(new r(3, view));
                        return;
                    }
                } else {
                    f6 = 0.0f;
                }
                float f14 = this.mTransitionPosition;
                long nanoTime = getNanoTime();
                float f15 = i6;
                this.mScrollTargetDX = f15;
                float f16 = i7;
                this.mScrollTargetDY = f16;
                this.mScrollTargetDT = (float) ((nanoTime - this.mScrollTargetTime) * 1.0E-9d);
                this.mScrollTargetTime = nanoTime;
                C c9 = d6.f5342c;
                if (c9 != null && (e = c9.f5333l) != null) {
                    MotionLayout motionLayout = e.f5379r;
                    float progress = motionLayout.getProgress();
                    if (!e.f5374m) {
                        e.f5374m = true;
                        motionLayout.setProgress(progress);
                    }
                    e.f5379r.getAnchorDpDt(e.f5367d, progress, e.f5369h, e.g, e.f5375n);
                    float f17 = e.f5372k;
                    float[] fArr2 = e.f5375n;
                    if (Math.abs((e.f5373l * fArr2[1]) + (f17 * fArr2[0])) < 0.01d) {
                        fArr2[0] = 0.01f;
                        fArr2[1] = 0.01f;
                    }
                    float f18 = e.f5372k;
                    if (f18 != f6) {
                        f7 = (f15 * f18) / fArr2[0];
                    } else {
                        f7 = (f16 * e.f5373l) / fArr2[1];
                    }
                    float max = Math.max(Math.min(progress + f7, 1.0f), 0.0f);
                    if (max != motionLayout.getProgress()) {
                        motionLayout.setProgress(max);
                    }
                }
                if (f14 != this.mTransitionPosition) {
                    iArr[0] = i6;
                    iArr[1] = i7;
                }
                evaluate(DEBUG);
                if (iArr[0] != 0 || iArr[1] != 0) {
                    this.mUndergoingMotion = true;
                }
            }
        }
    }

    @Override // O.InterfaceC0081n
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10) {
    }

    @Override // O.InterfaceC0081n
    public void onNestedScrollAccepted(View view, View view2, int i6, int i7) {
        this.mScrollTargetTime = getNanoTime();
        this.mScrollTargetDT = 0.0f;
        this.mScrollTargetDX = 0.0f;
        this.mScrollTargetDY = 0.0f;
    }

    public void onNewStateAttachHandlers() {
        C c6;
        E e;
        View findViewById;
        View findViewById2;
        D d6 = this.mScene;
        if (d6 != null) {
            if (d6.a(this.mCurrentState, this)) {
                requestLayout();
                return;
            }
            int i6 = this.mCurrentState;
            KeyEvent.Callback callback = null;
            if (i6 != -1) {
                D d7 = this.mScene;
                ArrayList arrayList = d7.e;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    C c7 = (C) obj;
                    if (c7.f5334m.size() > 0) {
                        ArrayList arrayList2 = c7.f5334m;
                        int size2 = arrayList2.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj2 = arrayList2.get(i8);
                            i8++;
                            int i9 = ((B) obj2).f5322l;
                            if (i9 != -1 && (findViewById2 = findViewById(i9)) != null) {
                                findViewById2.setOnClickListener(null);
                            }
                        }
                    }
                }
                ArrayList arrayList3 = d7.g;
                int size3 = arrayList3.size();
                int i10 = 0;
                while (i10 < size3) {
                    Object obj3 = arrayList3.get(i10);
                    i10++;
                    C c8 = (C) obj3;
                    if (c8.f5334m.size() > 0) {
                        ArrayList arrayList4 = c8.f5334m;
                        int size4 = arrayList4.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj4 = arrayList4.get(i11);
                            i11++;
                            int i12 = ((B) obj4).f5322l;
                            if (i12 != -1 && (findViewById = findViewById(i12)) != null) {
                                findViewById.setOnClickListener(null);
                            }
                        }
                    }
                }
                int size5 = arrayList.size();
                int i13 = 0;
                while (i13 < size5) {
                    Object obj5 = arrayList.get(i13);
                    i13++;
                    C c9 = (C) obj5;
                    if (c9.f5334m.size() > 0) {
                        ArrayList arrayList5 = c9.f5334m;
                        int size6 = arrayList5.size();
                        int i14 = 0;
                        while (i14 < size6) {
                            Object obj6 = arrayList5.get(i14);
                            i14++;
                            ((B) obj6).a(this, i6, c9);
                        }
                    }
                }
                int size7 = arrayList3.size();
                int i15 = 0;
                while (i15 < size7) {
                    Object obj7 = arrayList3.get(i15);
                    i15++;
                    C c10 = (C) obj7;
                    if (c10.f5334m.size() > 0) {
                        ArrayList arrayList6 = c10.f5334m;
                        int size8 = arrayList6.size();
                        int i16 = 0;
                        while (i16 < size8) {
                            Object obj8 = arrayList6.get(i16);
                            i16++;
                            ((B) obj8).a(this, i6, c10);
                        }
                    }
                }
            }
            if (this.mScene.q() && (c6 = this.mScene.f5342c) != null && (e = c6.f5333l) != null) {
                int i17 = e.f5367d;
                if (i17 != -1) {
                    MotionLayout motionLayout = e.f5379r;
                    KeyEvent.Callback findViewById3 = motionLayout.findViewById(i17);
                    if (findViewById3 == null) {
                        com.bumptech.glide.d.u(motionLayout.getContext(), e.f5367d);
                    }
                    callback = findViewById3;
                }
                if (callback instanceof NestedScrollView) {
                    NestedScrollView nestedScrollView = (NestedScrollView) callback;
                    nestedScrollView.setOnTouchListener(new Q2.a(1));
                    nestedScrollView.setOnScrollChangeListener(new T1.j(23));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        E e;
        D d6 = this.mScene;
        if (d6 != null) {
            boolean isRtl = isRtl();
            d6.f5354q = isRtl;
            C c6 = d6.f5342c;
            if (c6 != null && (e = c6.f5333l) != null) {
                e.c(isRtl);
            }
        }
    }

    @Override // O.InterfaceC0081n
    public boolean onStartNestedScroll(View view, View view2, int i6, int i7) {
        C c6;
        E e;
        D d6 = this.mScene;
        if (d6 != null && (c6 = d6.f5342c) != null && (e = c6.f5333l) != null && (e.f5384w & 2) == 0) {
            return true;
        }
        return DEBUG;
    }

    @Override // O.InterfaceC0081n
    public void onStopNestedScroll(View view, int i6) {
        E e;
        float f6;
        int i7;
        D d6 = this.mScene;
        if (d6 != null) {
            float f7 = this.mScrollTargetDT;
            float f8 = 0.0f;
            if (f7 != 0.0f) {
                float f9 = this.mScrollTargetDX / f7;
                float f10 = this.mScrollTargetDY / f7;
                C c6 = d6.f5342c;
                if (c6 != null && (e = c6.f5333l) != null) {
                    e.f5374m = DEBUG;
                    MotionLayout motionLayout = e.f5379r;
                    float progress = motionLayout.getProgress();
                    e.f5379r.getAnchorDpDt(e.f5367d, progress, e.f5369h, e.g, e.f5375n);
                    float f11 = e.f5372k;
                    float[] fArr = e.f5375n;
                    float f12 = fArr[0];
                    float f13 = e.f5373l;
                    float f14 = fArr[1];
                    if (f11 != 0.0f) {
                        f6 = (f9 * f11) / f12;
                    } else {
                        f6 = (f10 * f13) / f14;
                    }
                    if (!Float.isNaN(f6)) {
                        progress += f6 / 3.0f;
                    }
                    if (progress != 0.0f && progress != 1.0f && (i7 = e.f5366c) != 3) {
                        if (progress >= 0.5d) {
                            f8 = 1.0f;
                        }
                        motionLayout.touchAnimateTo(i7, f8, f6);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x07c1 A[RETURN] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        v vVar;
        v vVar2;
        E e;
        float f6;
        float f7;
        char c6;
        char c7;
        float f8;
        float f9;
        int i6;
        float f10;
        char c8;
        char c9;
        float f11;
        boolean z5;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float right;
        float f17;
        int top;
        int bottom;
        int i7;
        float f18;
        float degrees;
        float f19;
        int i8;
        float f20;
        View findViewById;
        float f21;
        float f22;
        char c10;
        boolean z6;
        float f23;
        float f24;
        C c11;
        MotionEvent motionEvent2;
        C c12;
        boolean z7;
        int i9;
        RectF rectF;
        int i10;
        float f25;
        float f26;
        float f27;
        D d6 = this.mScene;
        if (d6 != null && this.mInteractionEnabled && d6.q()) {
            D d7 = this.mScene;
            C c13 = d7.f5342c;
            if (c13 != null && c13.f5336o) {
                return super.onTouchEvent(motionEvent);
            }
            int currentState = getCurrentState();
            RectF rectF2 = new RectF();
            v vVar3 = d7.f5353p;
            MotionLayout motionLayout = d7.f5340a;
            if (vVar3 == null) {
                d7.f5353p = motionLayout.obtainVelocityTracker();
            }
            VelocityTracker velocityTracker = ((w) d7.f5353p).f5573a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (currentState != -1) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 2 && !d7.f5351n) {
                        float rawY = motionEvent.getRawY() - d7.f5357t;
                        float rawX = motionEvent.getRawX() - d7.f5356s;
                        if ((rawX != 0.0d || rawY != 0.0d) && (motionEvent2 = d7.f5350m) != null) {
                            if (currentState != -1) {
                                ArrayList i11 = d7.i(currentState);
                                RectF rectF3 = new RectF();
                                int size = i11.size();
                                int i12 = 0;
                                float f28 = 0.0f;
                                C c14 = null;
                                while (i12 < size) {
                                    Object obj = i11.get(i12);
                                    int i13 = i12 + 1;
                                    C c15 = (C) obj;
                                    if (c15.f5336o) {
                                        i9 = i13;
                                    } else {
                                        E e4 = c15.f5333l;
                                        if (e4 != null) {
                                            e4.c(d7.f5354q);
                                            RectF b2 = c15.f5333l.b(motionLayout, rectF3);
                                            if (b2 != null) {
                                                i9 = i13;
                                                if (!b2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                                }
                                            } else {
                                                i9 = i13;
                                            }
                                            RectF a6 = c15.f5333l.a(motionLayout, rectF3);
                                            if (a6 == null || a6.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                                E e6 = c15.f5333l;
                                                float f29 = (e6.f5373l * rawY) + (e6.f5372k * rawX);
                                                if (e6.f5371j) {
                                                    float x2 = motionEvent2.getX();
                                                    c15.f5333l.getClass();
                                                    float y5 = motionEvent2.getY();
                                                    c15.f5333l.getClass();
                                                    rectF = rectF3;
                                                    f25 = rawY;
                                                    f26 = rawX;
                                                    i10 = size;
                                                    f29 = ((float) (Math.atan2(rawY + r11, rawX + r8) - Math.atan2(x2 - 0.5f, y5 - 0.5f))) * 10.0f;
                                                } else {
                                                    rectF = rectF3;
                                                    i10 = size;
                                                    f25 = rawY;
                                                    f26 = rawX;
                                                }
                                                if (c15.f5326c == currentState) {
                                                    f27 = -1.0f;
                                                } else {
                                                    f27 = 1.1f;
                                                }
                                                float f30 = f29 * f27;
                                                if (f30 > f28) {
                                                    c14 = c15;
                                                    f28 = f30;
                                                }
                                            }
                                        } else {
                                            rectF = rectF3;
                                            i9 = i13;
                                            i10 = size;
                                            f25 = rawY;
                                            f26 = rawX;
                                        }
                                        i12 = i9;
                                        rectF3 = rectF;
                                        rawY = f25;
                                        rawX = f26;
                                        size = i10;
                                    }
                                    i12 = i9;
                                }
                                c12 = c14;
                            } else {
                                c12 = d7.f5342c;
                            }
                            if (c12 != null) {
                                setTransition(c12);
                                RectF b6 = d7.f5342c.f5333l.b(motionLayout, rectF2);
                                if (b6 != null && !b6.contains(d7.f5350m.getX(), d7.f5350m.getY())) {
                                    z7 = true;
                                } else {
                                    z7 = DEBUG;
                                }
                                d7.f5352o = z7;
                                E e7 = d7.f5342c.f5333l;
                                float f31 = d7.f5356s;
                                float f32 = d7.f5357t;
                                e7.f5377p = f31;
                                e7.f5378q = f32;
                                e7.f5374m = DEBUG;
                            }
                        }
                    }
                } else {
                    d7.f5356s = motionEvent.getRawX();
                    d7.f5357t = motionEvent.getRawY();
                    d7.f5350m = motionEvent;
                    d7.f5351n = DEBUG;
                    E e8 = d7.f5342c.f5333l;
                    if (e8 != null) {
                        RectF a7 = e8.a(motionLayout, rectF2);
                        if (a7 != null && !a7.contains(d7.f5350m.getX(), d7.f5350m.getY())) {
                            d7.f5350m = null;
                            d7.f5351n = true;
                        } else {
                            RectF b7 = d7.f5342c.f5333l.b(motionLayout, rectF2);
                            if (b7 != null && !b7.contains(d7.f5350m.getX(), d7.f5350m.getY())) {
                                d7.f5352o = true;
                            } else {
                                d7.f5352o = DEBUG;
                            }
                            E e9 = d7.f5342c.f5333l;
                            float f33 = d7.f5356s;
                            float f34 = d7.f5357t;
                            e9.f5377p = f33;
                            e9.f5378q = f34;
                        }
                    }
                }
                c11 = this.mScene.f5342c;
                if ((c11.f5339r & 4) == 0) {
                    return c11.f5333l.f5374m;
                }
                return true;
            }
            if (!d7.f5351n) {
                C c16 = d7.f5342c;
                if (c16 != null && (e = c16.f5333l) != null && !d7.f5352o) {
                    v vVar4 = d7.f5353p;
                    boolean z8 = e.f5371j;
                    z zVar = z.f5581n;
                    float[] fArr = e.f5375n;
                    MotionLayout motionLayout2 = e.f5379r;
                    if (z8) {
                        w wVar = (w) vVar4;
                        VelocityTracker velocityTracker2 = wVar.f5573a;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        int action2 = motionEvent.getAction();
                        if (action2 != 0) {
                            int[] iArr = e.f5376o;
                            if (action2 != 1) {
                                if (action2 == 2) {
                                    motionEvent.getRawY();
                                    motionEvent.getRawX();
                                    float width = motionLayout2.getWidth() / 2.0f;
                                    float height = motionLayout2.getHeight() / 2.0f;
                                    int i14 = e.f5370i;
                                    if (i14 != -1) {
                                        View findViewById2 = motionLayout2.findViewById(i14);
                                        motionLayout2.getLocationOnScreen(iArr);
                                        height = ((findViewById2.getBottom() + findViewById2.getTop()) / 2.0f) + iArr[1];
                                        width = iArr[0] + ((findViewById2.getRight() + findViewById2.getLeft()) / 2.0f);
                                    } else {
                                        int i15 = e.f5367d;
                                        if (i15 != -1 && (findViewById = motionLayout2.findViewById(motionLayout2.getMotionController(i15).f5529f.f5315u)) != null) {
                                            motionLayout2.getLocationOnScreen(iArr);
                                            width = iArr[0] + ((findViewById.getRight() + findViewById.getLeft()) / 2.0f);
                                            height = iArr[1] + ((findViewById.getBottom() + findViewById.getTop()) / 2.0f);
                                        }
                                    }
                                    float rawX2 = motionEvent.getRawX() - width;
                                    float rawY2 = motionEvent.getRawY() - height;
                                    float atan2 = (float) (((Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width) - Math.atan2(e.f5378q - height, e.f5377p - width)) * 180.0d) / 3.141592653589793d);
                                    if (atan2 > 330.0f) {
                                        atan2 -= 360.0f;
                                    } else if (atan2 < -330.0f) {
                                        atan2 += 360.0f;
                                    }
                                    if (Math.abs(atan2) > 0.01d || e.f5374m) {
                                        float progress = motionLayout2.getProgress();
                                        if (!e.f5374m) {
                                            e.f5374m = true;
                                            motionLayout2.setProgress(progress);
                                        }
                                        int i16 = e.f5367d;
                                        if (i16 != -1) {
                                            c10 = 1;
                                            f21 = atan2;
                                            f22 = progress;
                                            e.f5379r.getAnchorDpDt(i16, f22, e.f5369h, e.g, e.f5375n);
                                            fArr[1] = (float) Math.toDegrees(fArr[1]);
                                        } else {
                                            f21 = atan2;
                                            f22 = progress;
                                            c10 = 1;
                                            fArr[1] = 360.0f;
                                        }
                                        float max = Math.max(Math.min(((e.f5383v * f21) / fArr[c10]) + f22, 1.0f), 0.0f);
                                        float progress2 = motionLayout2.getProgress();
                                        if (max != progress2) {
                                            if (progress2 == 0.0f || progress2 == 1.0f) {
                                                if (progress2 == 0.0f) {
                                                    z6 = true;
                                                } else {
                                                    z6 = DEBUG;
                                                }
                                                motionLayout2.endTrigger(z6);
                                            }
                                            motionLayout2.setProgress(max);
                                            VelocityTracker velocityTracker3 = wVar.f5573a;
                                            if (velocityTracker3 != null) {
                                                velocityTracker3.computeCurrentVelocity(1000);
                                            }
                                            VelocityTracker velocityTracker4 = wVar.f5573a;
                                            if (velocityTracker4 != null) {
                                                f23 = velocityTracker4.getXVelocity();
                                            } else {
                                                f23 = 0.0f;
                                            }
                                            VelocityTracker velocityTracker5 = wVar.f5573a;
                                            if (velocityTracker5 != null) {
                                                f24 = velocityTracker5.getYVelocity();
                                            } else {
                                                f24 = 0.0f;
                                            }
                                            double d8 = f24;
                                            double d9 = f23;
                                            motionLayout2.mLastVelocity = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d8, d9) - r8) * Math.hypot(d8, d9)) / Math.hypot(rawX2, rawY2)));
                                        } else {
                                            motionLayout2.mLastVelocity = 0.0f;
                                        }
                                        e.f5377p = motionEvent.getRawX();
                                        e.f5378q = motionEvent.getRawY();
                                    }
                                }
                            } else {
                                e.f5374m = DEBUG;
                                VelocityTracker velocityTracker6 = wVar.f5573a;
                                if (velocityTracker6 != null) {
                                    velocityTracker6.computeCurrentVelocity(16);
                                }
                                VelocityTracker velocityTracker7 = wVar.f5573a;
                                if (velocityTracker7 != null) {
                                    f15 = velocityTracker7.getXVelocity();
                                } else {
                                    f15 = 0.0f;
                                }
                                VelocityTracker velocityTracker8 = wVar.f5573a;
                                if (velocityTracker8 != null) {
                                    f16 = velocityTracker8.getYVelocity();
                                } else {
                                    f16 = 0.0f;
                                }
                                float progress3 = motionLayout2.getProgress();
                                float width2 = motionLayout2.getWidth() / 2.0f;
                                float height2 = motionLayout2.getHeight() / 2.0f;
                                int i17 = e.f5370i;
                                if (i17 != -1) {
                                    View findViewById3 = motionLayout2.findViewById(i17);
                                    motionLayout2.getLocationOnScreen(iArr);
                                    right = iArr[0] + ((findViewById3.getRight() + findViewById3.getLeft()) / 2.0f);
                                    f17 = iArr[1];
                                    top = findViewById3.getTop();
                                    bottom = findViewById3.getBottom();
                                } else {
                                    int i18 = e.f5367d;
                                    if (i18 != -1) {
                                        View findViewById4 = motionLayout2.findViewById(motionLayout2.getMotionController(i18).f5529f.f5315u);
                                        motionLayout2.getLocationOnScreen(iArr);
                                        right = iArr[0] + ((findViewById4.getRight() + findViewById4.getLeft()) / 2.0f);
                                        f17 = iArr[1];
                                        top = findViewById4.getTop();
                                        bottom = findViewById4.getBottom();
                                    }
                                    float rawX3 = motionEvent.getRawX() - width2;
                                    double degrees2 = Math.toDegrees(Math.atan2(motionEvent.getRawY() - height2, rawX3));
                                    i7 = e.f5367d;
                                    if (i7 == -1) {
                                        f18 = f16;
                                        e.f5379r.getAnchorDpDt(i7, progress3, e.f5369h, e.g, e.f5375n);
                                        fArr[1] = (float) Math.toDegrees(fArr[1]);
                                    } else {
                                        f18 = f16;
                                        fArr[1] = 360.0f;
                                    }
                                    degrees = ((float) (Math.toDegrees(Math.atan2(f18 + r8, f15 + rawX3)) - degrees2)) * 62.5f;
                                    if (Float.isNaN(degrees)) {
                                        f19 = (((degrees * 3.0f) * e.f5383v) / fArr[1]) + progress3;
                                    } else {
                                        f19 = progress3;
                                    }
                                    if (f19 == 0.0f && f19 != 1.0f && (i8 = e.f5366c) != 3) {
                                        float f35 = (degrees * e.f5383v) / fArr[1];
                                        if (f19 < 0.5d) {
                                            f20 = 0.0f;
                                        } else {
                                            f20 = 1.0f;
                                        }
                                        if (i8 == 6) {
                                            if (progress3 + f35 < 0.0f) {
                                                f35 = Math.abs(f35);
                                            }
                                            f20 = 1.0f;
                                        }
                                        if (e.f5366c == 7) {
                                            if (progress3 + f35 > 1.0f) {
                                                f35 = -Math.abs(f35);
                                            }
                                            f20 = 0.0f;
                                        }
                                        motionLayout2.touchAnimateTo(e.f5366c, f20, f35 * 3.0f);
                                        if (0.0f >= progress3 || 1.0f <= progress3) {
                                            motionLayout2.setState(zVar);
                                        }
                                    } else if (0.0f < f19 || 1.0f <= f19) {
                                        motionLayout2.setState(zVar);
                                    }
                                }
                                float f36 = right;
                                height2 = ((bottom + top) / 2.0f) + f17;
                                width2 = f36;
                                float rawX32 = motionEvent.getRawX() - width2;
                                double degrees22 = Math.toDegrees(Math.atan2(motionEvent.getRawY() - height2, rawX32));
                                i7 = e.f5367d;
                                if (i7 == -1) {
                                }
                                degrees = ((float) (Math.toDegrees(Math.atan2(f18 + r8, f15 + rawX32)) - degrees22)) * 62.5f;
                                if (Float.isNaN(degrees)) {
                                }
                                if (f19 == 0.0f) {
                                }
                                if (0.0f < f19) {
                                }
                                motionLayout2.setState(zVar);
                            }
                        } else {
                            e.f5377p = motionEvent.getRawX();
                            e.f5378q = motionEvent.getRawY();
                            e.f5374m = DEBUG;
                        }
                    } else {
                        w wVar2 = (w) vVar4;
                        VelocityTracker velocityTracker9 = wVar2.f5573a;
                        if (velocityTracker9 != null) {
                            velocityTracker9.addMovement(motionEvent);
                        }
                        int action3 = motionEvent.getAction();
                        if (action3 != 0) {
                            if (action3 != 1) {
                                if (action3 == 2) {
                                    float rawY3 = motionEvent.getRawY() - e.f5378q;
                                    float rawX4 = motionEvent.getRawX() - e.f5377p;
                                    if (Math.abs((e.f5373l * rawY3) + (e.f5372k * rawX4)) > e.f5385x || e.f5374m) {
                                        float progress4 = motionLayout2.getProgress();
                                        if (!e.f5374m) {
                                            e.f5374m = true;
                                            motionLayout2.setProgress(progress4);
                                        }
                                        int i19 = e.f5367d;
                                        if (i19 != -1) {
                                            e.f5379r.getAnchorDpDt(i19, progress4, e.f5369h, e.g, e.f5375n);
                                            c8 = 1;
                                            c9 = 0;
                                        } else {
                                            float min = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                                            c8 = 1;
                                            fArr[1] = e.f5373l * min;
                                            c9 = 0;
                                            fArr[0] = min * e.f5372k;
                                        }
                                        if (Math.abs(((e.f5373l * fArr[c8]) + (e.f5372k * fArr[c9])) * e.f5383v) < 0.01d) {
                                            fArr[0] = 0.01f;
                                            fArr[c8] = 0.01f;
                                        }
                                        if (e.f5372k != 0.0f) {
                                            f11 = rawX4 / fArr[0];
                                        } else {
                                            f11 = rawY3 / fArr[c8];
                                        }
                                        float max2 = Math.max(Math.min(progress4 + f11, 1.0f), 0.0f);
                                        if (e.f5366c == 6) {
                                            max2 = Math.max(max2, 0.01f);
                                        }
                                        if (e.f5366c == 7) {
                                            max2 = Math.min(max2, 0.99f);
                                        }
                                        float progress5 = motionLayout2.getProgress();
                                        if (max2 != progress5) {
                                            if (progress5 == 0.0f || progress5 == 1.0f) {
                                                if (progress5 == 0.0f) {
                                                    z5 = true;
                                                } else {
                                                    z5 = DEBUG;
                                                }
                                                motionLayout2.endTrigger(z5);
                                            }
                                            motionLayout2.setProgress(max2);
                                            VelocityTracker velocityTracker10 = wVar2.f5573a;
                                            if (velocityTracker10 != null) {
                                                velocityTracker10.computeCurrentVelocity(1000);
                                            }
                                            VelocityTracker velocityTracker11 = wVar2.f5573a;
                                            if (velocityTracker11 != null) {
                                                f12 = velocityTracker11.getXVelocity();
                                            } else {
                                                f12 = 0.0f;
                                            }
                                            VelocityTracker velocityTracker12 = wVar2.f5573a;
                                            if (velocityTracker12 != null) {
                                                f13 = velocityTracker12.getYVelocity();
                                            } else {
                                                f13 = 0.0f;
                                            }
                                            if (e.f5372k != 0.0f) {
                                                f14 = f12 / fArr[0];
                                            } else {
                                                f14 = f13 / fArr[1];
                                            }
                                            motionLayout2.mLastVelocity = f14;
                                        } else {
                                            motionLayout2.mLastVelocity = 0.0f;
                                        }
                                        e.f5377p = motionEvent.getRawX();
                                        e.f5378q = motionEvent.getRawY();
                                    }
                                }
                            } else {
                                e.f5374m = DEBUG;
                                VelocityTracker velocityTracker13 = wVar2.f5573a;
                                if (velocityTracker13 != null) {
                                    velocityTracker13.computeCurrentVelocity(1000);
                                }
                                VelocityTracker velocityTracker14 = wVar2.f5573a;
                                if (velocityTracker14 != null) {
                                    f6 = velocityTracker14.getXVelocity();
                                } else {
                                    f6 = 0.0f;
                                }
                                VelocityTracker velocityTracker15 = wVar2.f5573a;
                                if (velocityTracker15 != null) {
                                    f7 = velocityTracker15.getYVelocity();
                                } else {
                                    f7 = 0.0f;
                                }
                                float progress6 = motionLayout2.getProgress();
                                int i20 = e.f5367d;
                                if (i20 != -1) {
                                    e.f5379r.getAnchorDpDt(i20, progress6, e.f5369h, e.g, e.f5375n);
                                    c6 = 1;
                                    c7 = 0;
                                } else {
                                    float min2 = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                                    c6 = 1;
                                    fArr[1] = e.f5373l * min2;
                                    c7 = 0;
                                    fArr[0] = min2 * e.f5372k;
                                }
                                float f37 = e.f5372k;
                                float f38 = fArr[c7];
                                float f39 = fArr[c6];
                                if (f37 != 0.0f) {
                                    f8 = f6 / f38;
                                } else {
                                    f8 = f7 / f39;
                                }
                                if (!Float.isNaN(f8)) {
                                    f9 = (f8 / 3.0f) + progress6;
                                } else {
                                    f9 = progress6;
                                }
                                if (f9 != 0.0f && f9 != 1.0f && (i6 = e.f5366c) != 3) {
                                    if (f9 < 0.5d) {
                                        f10 = 0.0f;
                                    } else {
                                        f10 = 1.0f;
                                    }
                                    if (i6 == 6) {
                                        if (progress6 + f8 < 0.0f) {
                                            f8 = Math.abs(f8);
                                        }
                                        f10 = 1.0f;
                                    }
                                    if (e.f5366c == 7) {
                                        if (progress6 + f8 > 1.0f) {
                                            f8 = -Math.abs(f8);
                                        }
                                        f10 = 0.0f;
                                    }
                                    motionLayout2.touchAnimateTo(e.f5366c, f10, f8);
                                    if (0.0f >= progress6 || 1.0f <= progress6) {
                                        motionLayout2.setState(zVar);
                                    }
                                } else if (0.0f >= f9 || 1.0f <= f9) {
                                    motionLayout2.setState(zVar);
                                }
                            }
                        } else {
                            e.f5377p = motionEvent.getRawX();
                            e.f5378q = motionEvent.getRawY();
                            e.f5374m = DEBUG;
                        }
                    }
                }
                d7.f5356s = motionEvent.getRawX();
                d7.f5357t = motionEvent.getRawY();
                if (motionEvent.getAction() == 1 && (vVar = d7.f5353p) != null) {
                    w wVar3 = (w) vVar;
                    VelocityTracker velocityTracker16 = wVar3.f5573a;
                    if (velocityTracker16 != null) {
                        velocityTracker16.recycle();
                        vVar2 = null;
                        wVar3.f5573a = null;
                    } else {
                        vVar2 = null;
                    }
                    d7.f5353p = vVar2;
                    int i21 = this.mCurrentState;
                    if (i21 != -1) {
                        d7.a(i21, this);
                    }
                }
            }
            c11 = this.mScene.f5342c;
            if ((c11.f5339r & 4) == 0) {
            }
        } else {
            return super.onTouchEvent(motionEvent);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<Object> arrayList = this.mOnShowHelpers;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<Object> arrayList2 = this.mOnHideHelpers;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void parseLayoutDescription(int i6) {
        this.mConstraintLayoutSpec = null;
    }

    @Deprecated
    public void rebuildMotion() {
        rebuildScene();
    }

    public void rebuildScene() {
        this.mModel.f();
        invalidate();
    }

    public boolean removeTransitionListener(y yVar) {
        CopyOnWriteArrayList<y> copyOnWriteArrayList = this.mTransitionListeners;
        if (copyOnWriteArrayList == null) {
            return DEBUG;
        }
        return copyOnWriteArrayList.remove(yVar);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        D d6;
        C c6;
        if (!this.mMeasureDuringTransition && this.mCurrentState == -1 && (d6 = this.mScene) != null && (c6 = d6.f5342c) != null) {
            int i6 = c6.f5338q;
            if (i6 != 0) {
                if (i6 == 2) {
                    int childCount = getChildCount();
                    for (int i7 = 0; i7 < childCount; i7++) {
                        this.mFrameArrayList.get(getChildAt(i7)).f5528d = true;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        super.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [y.l] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    public void rotateTo(int i6, int i7) {
        int i8 = 1;
        this.mInRotation = true;
        this.mPreRotateWidth = getWidth();
        this.mPreRotateHeight = getHeight();
        int rotation = getDisplay().getRotation();
        if ((rotation + 1) % 4 <= (this.mPreviouseRotation + 1) % 4) {
            i8 = 2;
        }
        this.mRotatMode = i8;
        this.mPreviouseRotation = rotation;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            y.l lVar = this.mPreRotate.get(childAt);
            if (lVar == 0) {
                lVar = new Object();
                this.mPreRotate.put(childAt, lVar);
            }
            lVar.f25094b = childAt.getLeft();
            lVar.f25095c = childAt.getTop();
            lVar.f25096d = childAt.getRight();
            lVar.e = childAt.getBottom();
            lVar.f25093a = childAt.getRotation();
        }
        this.mBeginState = -1;
        this.mEndState = i6;
        this.mScene.p(-1, i6);
        this.mModel.e(null, this.mScene.b(this.mEndState));
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        invalidate();
        transitionToEnd(new r(1, this));
        if (i7 > 0) {
            this.mTransitionDuration = i7 / 1000.0f;
        }
    }

    public void scheduleTransitionTo(int i6) {
        if (getCurrentState() == -1) {
            transitionToState(i6);
            return;
        }
        int[] iArr = this.mScheduledTransitionTo;
        if (iArr == null) {
            this.mScheduledTransitionTo = new int[4];
        } else if (iArr.length <= this.mScheduledTransitions) {
            this.mScheduledTransitionTo = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.mScheduledTransitionTo;
        int i7 = this.mScheduledTransitions;
        this.mScheduledTransitions = i7 + 1;
        iArr2[i7] = i6;
    }

    public void setDebugMode(int i6) {
        this.mDebugPath = i6;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z5) {
        this.mDelayedApply = z5;
    }

    public void setInteractionEnabled(boolean z5) {
        this.mInteractionEnabled = z5;
    }

    public void setInterpolatedProgress(float f6) {
        if (this.mScene != null) {
            setState(z.f5580m);
            Interpolator e = this.mScene.e();
            if (e != null) {
                setProgress(e.getInterpolation(f6));
                return;
            }
        }
        setProgress(f6);
    }

    public void setOnHide(float f6) {
        ArrayList<Object> arrayList = this.mOnHideHelpers;
        if (arrayList != null && arrayList.size() > 0) {
            throw AbstractC1854a.l(0, this.mOnHideHelpers);
        }
    }

    public void setOnShow(float f6) {
        ArrayList<Object> arrayList = this.mOnShowHelpers;
        if (arrayList != null && arrayList.size() > 0) {
            throw AbstractC1854a.l(0, this.mOnShowHelpers);
        }
    }

    public void setProgress(float f6, float f7) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new x(this);
            }
            x xVar = this.mStateCache;
            xVar.f5574a = f6;
            xVar.f5575b = f7;
            return;
        }
        setProgress(f6);
        setState(z.f5580m);
        this.mLastVelocity = f7;
        if (f7 != 0.0f) {
            animateTo(f7 <= 0.0f ? 0.0f : 1.0f);
        } else {
            if (f6 == 0.0f || f6 == 1.0f) {
                return;
            }
            animateTo(f6 <= 0.5f ? 0.0f : 1.0f);
        }
    }

    public void setScene(D d6) {
        E e;
        this.mScene = d6;
        boolean isRtl = isRtl();
        d6.f5354q = isRtl;
        C c6 = d6.f5342c;
        if (c6 != null && (e = c6.f5333l) != null) {
            e.c(isRtl);
        }
        rebuildScene();
    }

    public void setStartState(int i6) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new x(this);
            }
            x xVar = this.mStateCache;
            xVar.f5576c = i6;
            xVar.f5577d = i6;
            return;
        }
        this.mCurrentState = i6;
    }

    public void setState(z zVar) {
        z zVar2 = z.f5581n;
        if (zVar == zVar2 && this.mCurrentState == -1) {
            return;
        }
        z zVar3 = this.mTransitionState;
        this.mTransitionState = zVar;
        z zVar4 = z.f5580m;
        if (zVar3 == zVar4 && zVar == zVar4) {
            w();
        }
        int ordinal = zVar3.ordinal();
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal == 2 && zVar == zVar2) {
                fireTransitionCompleted();
                return;
            }
            return;
        }
        if (zVar == zVar4) {
            w();
        }
        if (zVar == zVar2) {
            fireTransitionCompleted();
        }
    }

    public void setTransition(int i6, int i7) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new x(this);
            }
            x xVar = this.mStateCache;
            xVar.f5576c = i6;
            xVar.f5577d = i7;
            return;
        }
        D d6 = this.mScene;
        if (d6 != null) {
            this.mBeginState = i6;
            this.mEndState = i7;
            d6.p(i6, i7);
            this.mModel.e(this.mScene.b(i6), this.mScene.b(i7));
            rebuildScene();
            this.mTransitionLastPosition = 0.0f;
            transitionToStart();
        }
    }

    public void setTransitionDuration(int i6) {
        D d6 = this.mScene;
        if (d6 == null) {
            return;
        }
        C c6 = d6.f5342c;
        if (c6 != null) {
            c6.f5329h = Math.max(i6, 8);
        } else {
            d6.f5348k = i6;
        }
    }

    public void setTransitionListener(y yVar) {
        this.mTransitionListener = yVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.mStateCache == null) {
            this.mStateCache = new x(this);
        }
        x xVar = this.mStateCache;
        xVar.getClass();
        xVar.f5574a = bundle.getFloat("motion.progress");
        xVar.f5575b = bundle.getFloat("motion.velocity");
        xVar.f5576c = bundle.getInt("motion.StartState");
        xVar.f5577d = bundle.getInt("motion.EndState");
        if (isAttachedToWindow()) {
            this.mStateCache.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return com.bumptech.glide.d.u(context, this.mBeginState) + "->" + com.bumptech.glide.d.u(context, this.mEndState) + " (pos:" + this.mTransitionLastPosition + " Dpos/Dt:" + this.mLastVelocity;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        if (r11 != 7) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        if ((((r13 * r5) - (((r0 * r5) * r5) / 2.0f)) + r11) > 1.0f) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        r3 = r10.mStopLogic;
        r4 = r10.mTransitionLastPosition;
        r7 = r10.mTransitionDuration;
        r8 = r10.mScene.g();
        r11 = r10.mScene.f5342c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0092, code lost:
    
        if (r11 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0094, code lost:
    
        r11 = r11.f5333l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0096, code lost:
    
        if (r11 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0098, code lost:
    
        r9 = r11.f5380s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
    
        r3.b(r4, r12, r13, r7, r8, r9);
        r10.mLastVelocity = 0.0f;
        r11 = r10.mCurrentState;
        r10.mTransitionGoalPosition = r12;
        r10.mCurrentState = r11;
        r10.mInterpolator = r10.mStopLogic;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        r9 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        r11 = r10.mDecelerateLogic;
        r12 = r10.mTransitionLastPosition;
        r0 = r10.mScene.g();
        r11.f5551a = r13;
        r11.f5552b = r12;
        r11.f5553c = r0;
        r10.mInterpolator = r10.mDecelerateLogic;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if ((((((r0 * r3) * r3) / 2.0f) + (r13 * r3)) + r11) < 0.0f) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void touchAnimateTo(int i6, float f6, float f7) {
        float f8;
        int i7;
        float f9;
        float f10;
        float f11;
        float f12;
        int i8;
        float f13;
        E e;
        E e4;
        E e6;
        E e7;
        E e8;
        float f14;
        E e9;
        E e10;
        if (this.mScene == null || this.mTransitionLastPosition == f6) {
            return;
        }
        this.mTemporalInterpolator = true;
        this.mAnimationStartTime = getNanoTime();
        float c6 = this.mScene.c() / 1000.0f;
        this.mTransitionDuration = c6;
        this.mTransitionGoalPosition = f6;
        this.mInTransition = true;
        if (i6 != 0 && i6 != 1 && i6 != 2) {
            if (i6 != 4) {
                if (i6 != 5) {
                    if (i6 != 6) {
                    }
                } else {
                    float f15 = this.mTransitionLastPosition;
                    float g = this.mScene.g();
                    if (f7 > 0.0f) {
                        float f16 = f7 / g;
                    } else {
                        float f17 = (-f7) / g;
                    }
                }
            } else {
                s sVar = this.mDecelerateLogic;
                float f18 = this.mTransitionLastPosition;
                float g5 = this.mScene.g();
                sVar.f5551a = f7;
                sVar.f5552b = f18;
                sVar.f5553c = g5;
                this.mInterpolator = this.mDecelerateLogic;
            }
            this.mTransitionInstantly = DEBUG;
            this.mAnimationStartTime = getNanoTime();
            invalidate();
        }
        if (i6 != 1 && i6 != 7) {
            if (i6 != 2 && i6 != 6) {
                f8 = f6;
            } else {
                f8 = 1.0f;
            }
        } else {
            f8 = 0.0f;
        }
        D d6 = this.mScene;
        C c7 = d6.f5342c;
        if (c7 != null && (e10 = c7.f5333l) != null) {
            i7 = e10.f5363D;
        } else {
            i7 = 0;
        }
        if (i7 == 0) {
            C2246a c2246a = this.mStopLogic;
            f13 = f8;
            float f19 = this.mTransitionLastPosition;
            float g6 = d6.g();
            C c8 = this.mScene.f5342c;
            if (c8 != null && (e9 = c8.f5333l) != null) {
                f14 = e9.f5380s;
            } else {
                f14 = 0.0f;
            }
            c2246a.b(f19, f13, f7, c6, g6, f14);
        } else {
            float f20 = f8;
            C2246a c2246a2 = this.mStopLogic;
            float f21 = this.mTransitionLastPosition;
            if (c7 != null && (e8 = c7.f5333l) != null) {
                f9 = e8.f5387z;
            } else {
                f9 = 0.0f;
            }
            if (c7 != null && (e7 = c7.f5333l) != null) {
                f10 = e7.f5360A;
            } else {
                f10 = 0.0f;
            }
            if (c7 != null && (e6 = c7.f5333l) != null) {
                f11 = e6.f5386y;
            } else {
                f11 = 0.0f;
            }
            if (c7 != null && (e4 = c7.f5333l) != null) {
                f12 = e4.f5361B;
            } else {
                f12 = 0.0f;
            }
            if (c7 != null && (e = c7.f5333l) != null) {
                i8 = e.f5362C;
            } else {
                i8 = 0;
            }
            c2246a2.c(f21, f20, f9, f10, f11, f12, i8);
            f13 = f20;
        }
        int i9 = this.mCurrentState;
        this.mTransitionGoalPosition = f13;
        this.mCurrentState = i9;
        this.mInterpolator = this.mStopLogic;
        this.mTransitionInstantly = DEBUG;
        this.mAnimationStartTime = getNanoTime();
        invalidate();
    }

    public void touchSpringTo(float f6, float f7) {
        float f8;
        float f9;
        float f10;
        float f11;
        int i6;
        E e;
        E e4;
        E e6;
        E e7;
        E e8;
        if (this.mScene == null || this.mTransitionLastPosition == f6) {
            return;
        }
        this.mTemporalInterpolator = true;
        this.mAnimationStartTime = getNanoTime();
        this.mTransitionDuration = this.mScene.c() / 1000.0f;
        this.mTransitionGoalPosition = f6;
        this.mInTransition = true;
        C2246a c2246a = this.mStopLogic;
        float f12 = this.mTransitionLastPosition;
        C c6 = this.mScene.f5342c;
        if (c6 != null && (e8 = c6.f5333l) != null) {
            f8 = e8.f5387z;
        } else {
            f8 = 0.0f;
        }
        if (c6 != null && (e7 = c6.f5333l) != null) {
            f9 = e7.f5360A;
        } else {
            f9 = 0.0f;
        }
        if (c6 != null && (e6 = c6.f5333l) != null) {
            f10 = e6.f5386y;
        } else {
            f10 = 0.0f;
        }
        if (c6 != null && (e4 = c6.f5333l) != null) {
            f11 = e4.f5361B;
        } else {
            f11 = 0.0f;
        }
        if (c6 != null && (e = c6.f5333l) != null) {
            i6 = e.f5362C;
        } else {
            i6 = 0;
        }
        c2246a.c(f12, f6, f8, f9, f10, f11, i6);
        int i7 = this.mCurrentState;
        this.mTransitionGoalPosition = f6;
        this.mCurrentState = i7;
        this.mInterpolator = this.mStopLogic;
        this.mTransitionInstantly = DEBUG;
        this.mAnimationStartTime = getNanoTime();
        invalidate();
    }

    public void transitionToEnd() {
        animateTo(1.0f);
        this.mOnComplete = null;
    }

    public void transitionToStart() {
        animateTo(0.0f);
    }

    public void transitionToState(int i6) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new x(this);
            }
            this.mStateCache.f5577d = i6;
            return;
        }
        transitionToState(i6, -1, -1);
    }

    public void updateState(int i6, androidx.constraintlayout.widget.p pVar) {
        D d6 = this.mScene;
        if (d6 != null) {
            d6.f5345h.put(i6, pVar);
        }
        updateState();
        if (this.mCurrentState == i6) {
            pVar.b(this);
        }
    }

    public void updateStateAnimate(int i6, androidx.constraintlayout.widget.p pVar, int i7) {
        if (this.mScene != null && this.mCurrentState == i6) {
            updateState(R.id.view_transition, getConstraintSet(i6));
            setState(R.id.view_transition, -1, -1);
            updateState(i6, pVar);
            C c6 = new C(this.mScene, i6);
            c6.f5329h = Math.max(i7, 8);
            setTransition(c6);
            transitionToEnd();
        }
    }

    public void viewTransition(int i6, View... viewArr) {
        D d6 = this.mScene;
        if (d6 != null) {
            C0031n c0031n = d6.f5355r;
            c0031n.getClass();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) c0031n.f430m;
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                int i8 = i7 + 1;
                G g = (G) arrayList2.get(i7);
                if (g.f5399a == i6) {
                    for (View view : viewArr) {
                        if (g.b(view)) {
                            arrayList.add(view);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        View[] viewArr2 = (View[]) arrayList.toArray(new View[0]);
                        MotionLayout motionLayout = (MotionLayout) c0031n.f429l;
                        int currentState = motionLayout.getCurrentState();
                        if (g.e != 2) {
                            if (currentState == -1) {
                                motionLayout.toString();
                            } else {
                                androidx.constraintlayout.widget.p constraintSet = motionLayout.getConstraintSet(currentState);
                                if (constraintSet != null) {
                                    g.a(c0031n, (MotionLayout) c0031n.f429l, currentState, constraintSet, viewArr2);
                                }
                            }
                        } else {
                            g.a(c0031n, (MotionLayout) c0031n.f429l, currentState, null, viewArr2);
                        }
                        arrayList.clear();
                    }
                }
                i7 = i8;
            }
        }
    }

    public final void w() {
        CopyOnWriteArrayList<y> copyOnWriteArrayList;
        if ((this.mTransitionListener != null || ((copyOnWriteArrayList = this.mTransitionListeners) != null && !copyOnWriteArrayList.isEmpty())) && this.mListenerPosition != this.mTransitionPosition) {
            if (this.mListenerState != -1) {
                y yVar = this.mTransitionListener;
                if (yVar != null) {
                    com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) yVar;
                    if (this.mEndState == R.id.apps_library_end) {
                        nVar.f17736m.setVisibility(0);
                        nVar.f17738o.setVisibility(0);
                        nVar.b0();
                    }
                }
                CopyOnWriteArrayList<y> copyOnWriteArrayList2 = this.mTransitionListeners;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<y> it = copyOnWriteArrayList2.iterator();
                    while (it.hasNext()) {
                        com.luutinhit.launcher6.appslibrary.n nVar2 = (com.luutinhit.launcher6.appslibrary.n) it.next();
                        if (this.mEndState == R.id.apps_library_end) {
                            nVar2.f17736m.setVisibility(0);
                            nVar2.f17738o.setVisibility(0);
                            nVar2.b0();
                        } else {
                            nVar2.getClass();
                        }
                    }
                }
                this.mIsAnimating = true;
            }
            this.mListenerState = -1;
            float f6 = this.mTransitionPosition;
            this.mListenerPosition = f6;
            y yVar2 = this.mTransitionListener;
            if (yVar2 != null) {
                ((com.luutinhit.launcher6.appslibrary.n) yVar2).S(this.mEndState, f6);
            }
            CopyOnWriteArrayList<y> copyOnWriteArrayList3 = this.mTransitionListeners;
            if (copyOnWriteArrayList3 != null) {
                Iterator<y> it2 = copyOnWriteArrayList3.iterator();
                while (it2.hasNext()) {
                    ((com.luutinhit.launcher6.appslibrary.n) it2.next()).S(this.mEndState, this.mTransitionPosition);
                }
            }
            this.mIsAnimating = true;
        }
    }

    public final boolean x(float f6, float f7, View view, MotionEvent motionEvent) {
        boolean z5;
        boolean onTouchEvent;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (x((r3.getLeft() + f6) - view.getScrollX(), (r3.getTop() + f7) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z5 = true;
                    break;
                }
            }
        }
        z5 = DEBUG;
        if (!z5) {
            this.mBoundsCheck.set(f6, f7, (view.getRight() + f6) - view.getLeft(), (view.getBottom() + f7) - view.getTop());
            if (motionEvent.getAction() != 0 || this.mBoundsCheck.contains(motionEvent.getX(), motionEvent.getY())) {
                float f8 = -f6;
                float f9 = -f7;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f8, f9);
                    onTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f8, -f9);
                } else {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(f8, f9);
                    if (this.mInverseMatrix == null) {
                        this.mInverseMatrix = new Matrix();
                    }
                    matrix.invert(this.mInverseMatrix);
                    obtain.transform(this.mInverseMatrix);
                    onTouchEvent = view.onTouchEvent(obtain);
                    obtain.recycle();
                }
                if (onTouchEvent) {
                    return true;
                }
            }
        }
        return z5;
    }

    public final void y(AttributeSet attributeSet) {
        D d6;
        D d7;
        IS_IN_EDIT_MODE = isInEditMode();
        int i6 = -1;
        int i7 = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.t.f5830m);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z5 = true;
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                int i9 = 2;
                if (index == 2) {
                    this.mScene = new D(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.mCurrentState = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.mTransitionGoalPosition = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.mInTransition = true;
                } else if (index == 0) {
                    z5 = obtainStyledAttributes.getBoolean(index, z5);
                } else if (index == 5) {
                    if (this.mDebugPath == 0) {
                        if (!obtainStyledAttributes.getBoolean(index, DEBUG)) {
                            i9 = 0;
                        }
                        this.mDebugPath = i9;
                    }
                } else if (index == 3) {
                    this.mDebugPath = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (!z5) {
                this.mScene = null;
            }
        }
        if (this.mDebugPath != 0 && (d7 = this.mScene) != null) {
            int h6 = d7.h();
            D d8 = this.mScene;
            androidx.constraintlayout.widget.p b2 = d8.b(d8.h());
            com.bumptech.glide.d.u(getContext(), h6);
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (b2.k(childAt.getId()) == null) {
                    com.bumptech.glide.d.v(childAt);
                }
            }
            Integer[] numArr = (Integer[]) b2.g.keySet().toArray(new Integer[0]);
            int length = numArr.length;
            int[] iArr = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                iArr[i11] = numArr[i11].intValue();
            }
            for (int i12 = 0; i12 < length; i12++) {
                int i13 = iArr[i12];
                com.bumptech.glide.d.u(getContext(), i13);
                findViewById(iArr[i12]);
                int i14 = b2.j(i13).e.f5750d;
                int i15 = b2.j(i13).e.f5748c;
            }
            SparseIntArray sparseIntArray = new SparseIntArray();
            SparseIntArray sparseIntArray2 = new SparseIntArray();
            ArrayList arrayList = this.mScene.e;
            int size = arrayList.size();
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                C c6 = (C) obj;
                C c7 = this.mScene.f5342c;
                int i16 = c6.f5327d;
                int i17 = c6.f5326c;
                com.bumptech.glide.d.u(getContext(), i16);
                com.bumptech.glide.d.u(getContext(), i17);
                sparseIntArray.get(i16);
                sparseIntArray2.get(i17);
                sparseIntArray.put(i16, i17);
                sparseIntArray2.put(i17, i16);
                this.mScene.b(i16);
                this.mScene.b(i17);
            }
        }
        if (this.mCurrentState == -1 && (d6 = this.mScene) != null) {
            this.mCurrentState = d6.h();
            this.mBeginState = this.mScene.h();
            C c8 = this.mScene.f5342c;
            if (c8 != null) {
                i6 = c8.f5326c;
            }
            this.mEndState = i6;
        }
    }

    @Override // O.InterfaceC0082o
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        if (this.mUndergoingMotion || i6 != 0 || i7 != 0) {
            iArr[0] = iArr[0] + i8;
            iArr[1] = iArr[1] + i9;
        }
        this.mUndergoingMotion = DEBUG;
    }

    public void transitionToStart(Runnable runnable) {
        animateTo(0.0f);
        this.mOnComplete = runnable;
    }

    public void transitionToEnd(Runnable runnable) {
        animateTo(1.0f);
        this.mOnComplete = runnable;
    }

    public void transitionToState(int i6, int i7) {
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new x(this);
            }
            this.mStateCache.f5577d = i6;
            return;
        }
        transitionToState(i6, -1, -1, i7);
    }

    public void updateState() {
        this.mModel.e(this.mScene.b(this.mBeginState), this.mScene.b(this.mEndState));
        rebuildScene();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i6, int i7, int i8) {
        setState(z.f5579l);
        this.mCurrentState = i6;
        this.mBeginState = -1;
        this.mEndState = -1;
        androidx.constraintlayout.widget.i iVar = this.mConstraintLayoutSpec;
        if (iVar != null) {
            iVar.b(i6, i7, i8);
            return;
        }
        D d6 = this.mScene;
        if (d6 != null) {
            d6.b(i6).b(this);
        }
    }

    public void setProgress(float f6) {
        if (f6 >= 0.0f) {
            int i6 = (f6 > 1.0f ? 1 : (f6 == 1.0f ? 0 : -1));
        }
        if (!isAttachedToWindow()) {
            if (this.mStateCache == null) {
                this.mStateCache = new x(this);
            }
            this.mStateCache.f5574a = f6;
            return;
        }
        z zVar = z.f5581n;
        z zVar2 = z.f5580m;
        if (f6 <= 0.0f) {
            if (this.mTransitionLastPosition == 1.0f && this.mCurrentState == this.mEndState) {
                setState(zVar2);
            }
            this.mCurrentState = this.mBeginState;
            if (this.mTransitionLastPosition == 0.0f) {
                setState(zVar);
            }
        } else if (f6 >= 1.0f) {
            if (this.mTransitionLastPosition == 0.0f && this.mCurrentState == this.mBeginState) {
                setState(zVar2);
            }
            this.mCurrentState = this.mEndState;
            if (this.mTransitionLastPosition == 1.0f) {
                setState(zVar);
            }
        } else {
            this.mCurrentState = -1;
            setState(zVar2);
        }
        if (this.mScene == null) {
            return;
        }
        this.mTransitionInstantly = true;
        this.mTransitionGoalPosition = f6;
        this.mTransitionPosition = f6;
        this.mTransitionLastTime = -1L;
        this.mAnimationStartTime = -1L;
        this.mInterpolator = null;
        this.mInTransition = true;
        invalidate();
    }

    public void transitionToState(int i6, int i7, int i8) {
        transitionToState(i6, i7, i8, -1);
    }

    public void transitionToState(int i6, int i7, int i8, int i9) {
        E1.h hVar;
        D d6 = this.mScene;
        if (d6 != null && (hVar = d6.f5341b) != null) {
            int i10 = this.mCurrentState;
            float f6 = i7;
            float f7 = i8;
            androidx.constraintlayout.widget.v vVar = (androidx.constraintlayout.widget.v) ((SparseArray) hVar.f1071l).get(i6);
            if (vVar == null) {
                i10 = i6;
            } else {
                ArrayList arrayList = vVar.f5844b;
                int i11 = vVar.f5845c;
                if (f6 != -1.0f && f7 != -1.0f) {
                    int size = arrayList.size();
                    androidx.constraintlayout.widget.w wVar = null;
                    int i12 = 0;
                    while (true) {
                        if (i12 < size) {
                            Object obj = arrayList.get(i12);
                            i12++;
                            androidx.constraintlayout.widget.w wVar2 = (androidx.constraintlayout.widget.w) obj;
                            if (wVar2.a(f6, f7)) {
                                if (i10 == wVar2.e) {
                                    break;
                                } else {
                                    wVar = wVar2;
                                }
                            }
                        } else if (wVar != null) {
                            i10 = wVar.e;
                        }
                    }
                } else if (i11 != i10) {
                    int size2 = arrayList.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        Object obj2 = arrayList.get(i13);
                        i13++;
                        if (i10 == ((androidx.constraintlayout.widget.w) obj2).e) {
                            break;
                        }
                    }
                    i10 = i11;
                }
            }
            if (i10 != -1) {
                i6 = i10;
            }
        }
        int i14 = this.mCurrentState;
        if (i14 == i6) {
            return;
        }
        if (this.mBeginState == i6) {
            animateTo(0.0f);
            if (i9 > 0) {
                this.mTransitionDuration = i9 / 1000.0f;
                return;
            }
            return;
        }
        if (this.mEndState == i6) {
            animateTo(1.0f);
            if (i9 > 0) {
                this.mTransitionDuration = i9 / 1000.0f;
                return;
            }
            return;
        }
        this.mEndState = i6;
        if (i14 != -1) {
            setTransition(i14, i6);
            animateTo(1.0f);
            this.mTransitionLastPosition = 0.0f;
            transitionToEnd();
            if (i9 > 0) {
                this.mTransitionDuration = i9 / 1000.0f;
                return;
            }
            return;
        }
        this.mTemporalInterpolator = DEBUG;
        this.mTransitionGoalPosition = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionLastTime = getNanoTime();
        this.mAnimationStartTime = getNanoTime();
        this.mTransitionInstantly = DEBUG;
        this.mInterpolator = null;
        if (i9 == -1) {
            this.mTransitionDuration = this.mScene.c() / 1000.0f;
        }
        this.mBeginState = -1;
        this.mScene.p(-1, this.mEndState);
        SparseArray sparseArray = new SparseArray();
        if (i9 == 0) {
            this.mTransitionDuration = this.mScene.c() / 1000.0f;
        } else if (i9 > 0) {
            this.mTransitionDuration = i9 / 1000.0f;
        }
        int childCount = getChildCount();
        this.mFrameArrayList.clear();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            this.mFrameArrayList.put(childAt, new p(childAt));
            sparseArray.put(childAt.getId(), this.mFrameArrayList.get(childAt));
        }
        this.mInTransition = true;
        this.mModel.e(null, this.mScene.b(i6));
        rebuildScene();
        this.mModel.a();
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = getChildAt(i16);
            p pVar = this.mFrameArrayList.get(childAt2);
            if (pVar != null) {
                A a6 = pVar.f5529f;
                a6.f5307m = 0.0f;
                a6.f5308n = 0.0f;
                a6.d(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                n nVar = pVar.f5530h;
                nVar.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                nVar.b(childAt2);
            }
        }
        int width = getWidth();
        int height = getHeight();
        if (this.mDecoratorsHelpers != null) {
            for (int i17 = 0; i17 < childCount; i17++) {
                p pVar2 = this.mFrameArrayList.get(getChildAt(i17));
                if (pVar2 != null) {
                    this.mScene.f(pVar2);
                }
            }
            Iterator<Object> it = this.mDecoratorsHelpers.iterator();
            if (it.hasNext()) {
                throw AbstractC1854a.m(it);
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                p pVar3 = this.mFrameArrayList.get(getChildAt(i18));
                if (pVar3 != null) {
                    pVar3.h(width, height, getNanoTime());
                }
            }
        } else {
            for (int i19 = 0; i19 < childCount; i19++) {
                p pVar4 = this.mFrameArrayList.get(getChildAt(i19));
                if (pVar4 != null) {
                    this.mScene.f(pVar4);
                    pVar4.h(width, height, getNanoTime());
                }
            }
        }
        C c6 = this.mScene.f5342c;
        float f8 = c6 != null ? c6.f5330i : 0.0f;
        if (f8 != 0.0f) {
            float f9 = Float.MAX_VALUE;
            float f10 = -3.4028235E38f;
            for (int i20 = 0; i20 < childCount; i20++) {
                A a7 = this.mFrameArrayList.get(getChildAt(i20)).g;
                float f11 = a7.f5310p + a7.f5309o;
                f9 = Math.min(f9, f11);
                f10 = Math.max(f10, f11);
            }
            for (int i21 = 0; i21 < childCount; i21++) {
                p pVar5 = this.mFrameArrayList.get(getChildAt(i21));
                A a8 = pVar5.g;
                float f12 = a8.f5309o;
                float f13 = a8.f5310p;
                pVar5.f5536n = 1.0f / (1.0f - f8);
                pVar5.f5535m = f8 - ((((f12 + f13) - f9) * f8) / (f10 - f9));
            }
        }
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mInTransition = true;
        invalidate();
    }

    public void setTransition(int i6) {
        float f6;
        if (this.mScene != null) {
            C transition = getTransition(i6);
            this.mBeginState = transition.f5327d;
            this.mEndState = transition.f5326c;
            if (!isAttachedToWindow()) {
                if (this.mStateCache == null) {
                    this.mStateCache = new x(this);
                }
                x xVar = this.mStateCache;
                xVar.f5576c = this.mBeginState;
                xVar.f5577d = this.mEndState;
                return;
            }
            int i7 = this.mCurrentState;
            if (i7 == this.mBeginState) {
                f6 = 0.0f;
            } else {
                f6 = i7 == this.mEndState ? 1.0f : Float.NaN;
            }
            D d6 = this.mScene;
            d6.f5342c = transition;
            E e = transition.f5333l;
            if (e != null) {
                e.c(d6.f5354q);
            }
            this.mModel.e(this.mScene.b(this.mBeginState), this.mScene.b(this.mEndState));
            rebuildScene();
            if (this.mTransitionLastPosition != f6) {
                if (f6 == 0.0f) {
                    endTrigger(true);
                    this.mScene.b(this.mBeginState).b(this);
                } else if (f6 == 1.0f) {
                    endTrigger(DEBUG);
                    this.mScene.b(this.mEndState).b(this);
                }
            }
            this.mTransitionLastPosition = Float.isNaN(f6) ? 0.0f : f6;
            if (Float.isNaN(f6)) {
                com.bumptech.glide.d.t();
                transitionToStart();
            } else {
                setProgress(f6);
            }
        }
    }

    public void setTransition(C c6) {
        E e;
        D d6 = this.mScene;
        d6.f5342c = c6;
        if (c6 != null && (e = c6.f5333l) != null) {
            e.c(d6.f5354q);
        }
        setState(z.f5579l);
        int i6 = this.mCurrentState;
        C c7 = this.mScene.f5342c;
        if (i6 == (c7 == null ? -1 : c7.f5326c)) {
            this.mTransitionLastPosition = 1.0f;
            this.mTransitionPosition = 1.0f;
            this.mTransitionGoalPosition = 1.0f;
        } else {
            this.mTransitionLastPosition = 0.0f;
            this.mTransitionPosition = 0.0f;
            this.mTransitionGoalPosition = 0.0f;
        }
        this.mTransitionLastTime = (c6.f5339r & 1) != 0 ? -1L : getNanoTime();
        int h6 = this.mScene.h();
        D d7 = this.mScene;
        C c8 = d7.f5342c;
        int i7 = c8 != null ? c8.f5326c : -1;
        if (h6 == this.mBeginState && i7 == this.mEndState) {
            return;
        }
        this.mBeginState = h6;
        this.mEndState = i7;
        d7.p(h6, i7);
        this.mModel.e(this.mScene.b(this.mBeginState), this.mScene.b(this.mEndState));
        u uVar = this.mModel;
        int i8 = this.mBeginState;
        int i9 = this.mEndState;
        uVar.e = i8;
        uVar.f5571f = i9;
        uVar.f();
        rebuildScene();
    }

    public MotionLayout(Context context) {
        super(context, null, 0);
        this.mProgressInterpolator = null;
        this.mLastVelocity = 0.0f;
        this.mBeginState = -1;
        this.mCurrentState = -1;
        this.mEndState = -1;
        this.mLastWidthMeasureSpec = 0;
        this.mLastHeightMeasureSpec = 0;
        this.mInteractionEnabled = true;
        this.mFrameArrayList = new HashMap<>();
        this.mAnimationStartTime = 0L;
        this.mTransitionDuration = 1.0f;
        this.mTransitionPosition = 0.0f;
        this.mTransitionLastPosition = 0.0f;
        this.mTransitionGoalPosition = 0.0f;
        this.mInTransition = DEBUG;
        this.mIndirectTransition = DEBUG;
        this.mDebugPath = 0;
        this.mTemporalInterpolator = DEBUG;
        this.mStopLogic = new C2246a();
        this.mDecelerateLogic = new s(this);
        this.mFirstDown = true;
        this.mUndergoingMotion = DEBUG;
        this.mKeepAnimating = DEBUG;
        this.mOnShowHelpers = null;
        this.mOnHideHelpers = null;
        this.mDecoratorsHelpers = null;
        this.mTransitionListeners = null;
        this.mFrames = 0;
        this.mLastDrawTime = -1L;
        this.mLastFps = 0.0f;
        this.mListenerState = 0;
        this.mListenerPosition = 0.0f;
        this.mIsAnimating = DEBUG;
        this.mMeasureDuringTransition = DEBUG;
        this.mKeyCache = new v.f();
        this.mInLayout = DEBUG;
        this.mOnComplete = null;
        this.mScheduledTransitionTo = null;
        this.mScheduledTransitions = 0;
        this.mInRotation = DEBUG;
        this.mRotatMode = 0;
        this.mPreRotate = new HashMap<>();
        this.mTempRect = new Rect();
        this.mDelayedApply = DEBUG;
        this.mTransitionState = z.f5578k;
        this.mModel = new u(this);
        this.mNeedsFireTransitionCompleted = DEBUG;
        this.mBoundsCheck = new RectF();
        this.mRegionView = null;
        this.mInverseMatrix = null;
        this.mTransitionCompleted = new ArrayList<>();
        y(null);
    }
}
