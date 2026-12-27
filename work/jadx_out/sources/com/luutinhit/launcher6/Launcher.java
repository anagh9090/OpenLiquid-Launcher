package com.luutinhit.launcher6;

import O.C0075h;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.Dialog;
import android.app.WallpaperManager;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.UriPermission;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.provider.Settings;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.TextKeyListener;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Advanceable;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.LD;
import com.google.android.renderscript.R;
import com.google.android.renderscript.Toolkit;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.appslibrary.AppsLibraryBubbleTextView;
import com.luutinhit.launcher6.appslibrary.SearchBoxBackground;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.editscreen.CustomizeGlassCardView;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SlidingUpCustomizeColorIconStyle;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.BatteryWidget2x2;
import com.luutinhit.launcher6.leftpage.widgets.BatteryWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.CalendarWidget;
import com.luutinhit.launcher6.leftpage.widgets.CalendarWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.CountdownWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.CountdownWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.FavoriteContactWidget;
import com.luutinhit.launcher6.leftpage.widgets.MusicWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.MusicWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.WeatherWidget;
import com.luutinhit.launcher6.leftpage.widgets.WeatherWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.WorldClockWidget_4x2;
import com.luutinhit.launcher6.util.AppTransitionOverlayView;
import com.luutinhit.launcher6.util.CustomIconView;
import com.luutinhit.launcher6.util.CustomZoomButton;
import com.luutinhit.launcher6.util.DeleteCircleView;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcher6.widget.view.SlidingUpWidgetsCellAppStyle;
import com.luutinhit.launcherios.notification.NotificationListener;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import h4.C1796c;
import h4.InterfaceC1795b;
import j4.InterfaceC1843a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import k0.AbstractC1854a;
import k4.EnumC1870a;
import l3.C1893f;
import l3.InterfaceC1892e;
import l4.AbstractC1894a;
import m3.C1953a;
import m3.C1954b;
import m3.C1957e;
import m3.C1963k;
import m4.C1964a;
import n4.RunnableC1973a;
import o3.ViewOnClickListenerC1988d;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import p3.RunnableC2009d;
import s3.C2119h;
import t3.C2133c;
import t3.C2136f;
import t3.InterfaceC2134d;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;
import t4.AbstractC2142f;
import w3.AbstractC2180b;
import w3.AbstractC2185g;
import w3.C2198u;
import w3.C2200w;
import w3.RunnableC2201x;
import w3.ViewTreeObserverOnGlobalLayoutListenerC2202y;

/* loaded from: classes.dex */
public class Launcher extends Activity implements View.OnClickListener, View.OnLongClickListener, InterfaceC1597l2, View.OnTouchListener, N2, InterfaceC1665w2, L3.e, InterfaceC2134d, SharedPreferences.OnSharedPreferenceChangeListener, n3.i {
    static final String ACTION_FIRST_LOAD_COMPLETE = "com.luutinhit.launcher6.action.FIRST_LOAD_COMPLETE";
    private static final int ACTIVITY_START_DELAY = 1000;
    static final int APPWIDGET_HOST_ID = 1024;
    private static final float BOUNCE_ANIMATION_TENSION = 1.3f;
    static final boolean DEBUG_DUMP_LOG = false;
    static final boolean DEBUG_RESUME_TIME = false;
    static final boolean DEBUG_STRICT_MODE = false;
    static final boolean DEBUG_WIDGETS = false;
    private static final boolean DISABLE_SYNCHRONOUS_BINDING_CURRENT_PAGE = false;
    static final String DUMP_STATE_PROPERTY = "launcher_dump_state";
    static final boolean ENABLE_DEBUG_INTENTS = false;
    public static final int EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT = 300;
    public static final String EXTRA_WALLPAPER_OFFSET = "com.luutinhit.launcher6.WALLPAPER_OFFSET";
    static final String FIRST_LOAD_COMPLETE = "launcher.first_load_complete";
    static final String FIRST_RUN_ACTIVITY_DISPLAYED = "launcher.first_run_activity_displayed";
    static final String INTENT_EXTRA_IGNORE_LAUNCH_ANIMATION = "com.luutinhit.launcher6.intent.extra.shortcut.INGORE_LAUNCH_ANIMATION";
    static final String INTRO_SCREEN_DISMISSED = "launcher.intro_screen_dismissed";
    static int NEW_APPS_ANIMATION_DELAY = 500;
    private static final int NEW_APPS_ANIMATION_INACTIVE_TIMEOUT_SECONDS = 5;
    private static final int NEW_APPS_PAGE_MOVE_DELAY = 500;
    private static final int ON_ACTIVITY_RESULT_ANIMATION_DELAY = 500;
    static final boolean PROFILE_STARTUP = false;
    private static final String QSB_WIDGET_ID = "qsb_widget_id";
    private static final String QSB_WIDGET_PROVIDER = "qsb_widget_provider";
    private static final int REQUEST_BIND_APPWIDGET = 11;
    private static final int REQUEST_CREATE_APPWIDGET = 5;
    private static final int REQUEST_CREATE_SHORTCUT = 1;
    private static final int REQUEST_PERMISSION_CALL_PHONE = 13;
    private static final int REQUEST_PICK_APPWIDGET = 9;
    private static final int REQUEST_PICK_WALLPAPER = 10;
    private static final int REQUEST_RECONFIGURE_APPWIDGET = 12;
    private static final String RUNTIME_STATE = "launcher.state";
    private static final String RUNTIME_STATE_CURRENT_SCREEN = "launcher.current_screen";
    private static final String RUNTIME_STATE_PENDING_ADD_CELL_X = "launcher.add_cell_x";
    private static final String RUNTIME_STATE_PENDING_ADD_CELL_Y = "launcher.add_cell_y";
    private static final String RUNTIME_STATE_PENDING_ADD_COMPONENT = "launcher.add_component";
    private static final String RUNTIME_STATE_PENDING_ADD_CONTAINER = "launcher.add_container";
    private static final String RUNTIME_STATE_PENDING_ADD_SCREEN = "launcher.add_screen";
    private static final String RUNTIME_STATE_PENDING_ADD_SPAN_X = "launcher.add_span_x";
    private static final String RUNTIME_STATE_PENDING_ADD_SPAN_Y = "launcher.add_span_y";
    private static final String RUNTIME_STATE_PENDING_ADD_WIDGET_ID = "launcher.add_widget_id";
    private static final String RUNTIME_STATE_PENDING_ADD_WIDGET_INFO = "launcher.add_widget_info";
    static final int SCREEN_COUNT = 5;
    static final String TAG = "Launcher";
    public static final String USER_HAS_MIGRATED = "launcher.user_migrated_from_old_data";
    private static WeakReference<Launcher> sActiveLauncherRef;
    private static P1 sPendingAddItem;
    public com.luutinhit.launcher6.appslibrary.n appsLibraryLayout;
    public boolean isDarkMode;
    public boolean isHideNavigation;
    public ViewOnClickListenerC1988d leftPage;
    private CustomZoomButton mAddWidgets;
    private CustomZoomButton mAddWidgetsDone;
    private V1 mAppWidgetHost;
    private com.luutinhit.launcher6.compat.c mAppWidgetManager;
    private long mAutoAdvanceSentTime;
    private final Runnable mBindWidgetModelRunnable;
    private BlurScreenLayout mBlurBackgroundView;
    public BlurWallpaperBackground mBlurWallpaperBackground;
    private InterfaceC1892e mBlurWallpaperListener;
    private C1893f mBlurWallpaperProvider;
    private ViewOnClickListenerC1585i2 mClings;
    private SlidingUpCustomizeColorIconStyle mCustomizeColorApp;
    private final Runnable mDeferredTiltSensorResumeRunnable;
    public C1555b0 mDeviceProfile;
    private C1563d0 mDragController;
    DragLayer mDragLayer;
    private n3.j mEditMenu;
    private I3.j mEditWidgetLabelDialog;
    private BlurScreenLayout mFloatingBackgroundView;
    private SharedPreferencesOnSharedPreferenceChangeListenerC2135e mFloatingMenu;
    FocusIndicatorView mFocusHandler;
    private View.OnTouchListener mHapticFeedbackTouchListener;
    private w3.C mHighlightTiltSensorManager;
    private Hotseat mHotseat;
    private X0 mIconCache;
    private LayoutInflater mInflater;
    private boolean mIsSafeModeEnabled;
    private InterfaceC1569e2 mLauncherCallbacks;
    private LauncherRootView mLauncherView;
    private C1957e mLiquidGlassBackdropManager;
    private LauncherModel mModel;
    private boolean mMoveToDefaultScreenFromNewIntent;
    private K3.a mNotificationChangedListener;
    private boolean mOnResumeNeedsLoad;
    private MessageQueue.IdleHandler mOverlayPipelineWarmupIdleHandler;
    private ViewGroup mOverviewPanel;
    private View mPageIndicators;
    private C1561c2 mPendingAddWidgetInfo;
    private ArrayList<C1558c> mPendingSearchApps;
    private Rect mPendingSearchBarBounds;
    private PowerManager mPowerManager;
    private AppWidgetHostView mQsb;
    private boolean mRestoring;
    private Bundle mSavedState;
    private SearchViewLayout mSearchView;
    private SharedPreferences mSharedPrefs;
    D2 mStateTransitionAnimation;
    private Y2 mStats;
    private w3.k0 mTinyDB;
    ArrayList<C1558c> mTmpAppsList;
    private Handler mUiHandler;
    private Vibrator mVibrator;
    private boolean mWaitingForResult;
    private BubbleTextView mWaitingForResume;
    public View mWeightWatcher;
    public SlidingUpWidgetsCellAppStyle mWidgetsAppStyle;
    private View mWidgetsButton;
    C2119h mWidgetsModel;
    WidgetsContainerView mWidgetsView;
    private Handler mWorkerHandler;
    Workspace mWorkspace;
    public w3.W pullDetector;
    public int screenHeight;
    public int screenWidth;
    private static w3.Q sFolders = new LongSparseArray();
    static final ArrayList<String> sDumpLogs = new ArrayList<>();
    static Date sDateStamp = new Date();
    static DateFormat sDateFormat = DateFormat.getDateTimeInstance(3, 3);
    public static volatile boolean isUseLiquidGlass = false;
    Q1 mState = Q1.f17308l;
    private final BroadcastReceiver mCloseSystemDialogsReceiver = new CloseSystemDialogsIntentReceiver();
    private boolean mIsDuplicateInstance = false;
    private final int MSG_NOTIFICATION_CLEAR_ALL = 0;
    private final int MSG_NOTIFICATION_FULL_REFRESH = 1;
    private final int MSG_SAVE_HISTORY_BACKGROUND = 3;
    private final Handler.Callback mWorkerCallback = new A1(this, 1);
    private final Handler.Callback mUiCallback = new Handler.Callback() { // from class: com.luutinhit.launcher6.v1
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i6 = 4;
            String str = Launcher.USER_HAS_MIGRATED;
            Launcher launcher = Launcher.this;
            launcher.getClass();
            if (message != null) {
                try {
                    int i7 = message.what;
                    if (i7 == 0 || i7 == 1) {
                        Workspace workspace = launcher.mWorkspace;
                        workspace.h1(true, new com.bumptech.glide.manager.d(i6));
                        workspace.h1(false, new com.bumptech.glide.manager.e(i6));
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            return true;
        }
    };
    private boolean mIsListening = false;
    Q2 mPendingAddInfo = new AbstractC1584i1();
    private int mPendingAddWidgetId = -1;
    private final int[] mTmpAddItemCellCoordinates = new int[2];
    private boolean mAutoAdvanceRunning = false;
    private Q1 mOnResumeState = Q1.f17307k;
    private SpannableStringBuilder mDefaultKeySsb = null;
    boolean mWorkspaceLoading = true;
    private boolean mPaused = true;
    private final ArrayList<Runnable> mBindOnResumeCallbacks = new ArrayList<>();
    private final ArrayList<Runnable> mOnResumeCallbacks = new ArrayList<>();
    boolean mUserPresent = true;
    private boolean mVisible = false;
    private boolean mHasFocus = false;
    private boolean mAttached = false;
    private final int ADVANCE_MSG = 1;
    private final int SCREEN_OFF = 2;
    private final int mAdvanceInterval = 20000;
    private final int mAdvanceStagger = 250;
    private long mAutoAdvanceTimeLeft = -1;
    HashMap<View, AppWidgetProviderInfo> mWidgetsToAdvance = new HashMap<>();
    private final int mRestoreScreenOrientationDelay = 500;
    private final ArrayList<Integer> mSynchronouslyBoundPages = new ArrayList<>();
    private boolean mIsShaking = false;
    public boolean showingFloatingMenu = false;
    public boolean showingEditMenu = false;
    public boolean autoRearrange = false;
    public boolean isRuntimeRenderSupport = false;
    public boolean isRenderEffectSupport = false;
    public boolean isRTL = false;
    private boolean mApplyingDarkModeInternal = false;
    private int mStyleSyncSeq = 0;
    private int mDarkModeSyncSeq = 0;
    public boolean isUnlockAnim = true;
    public boolean isOpenCloseAnim = true;
    public boolean isShowAppsLibraryGuide = true;
    Runnable mBuildLayersRunnable = new RunnableC1664w1(this, 2);
    private boolean mRotationEnabled = false;
    private boolean mPendingGeometryRecreate = false;
    private final Runnable mGeometryRecreateRunnable = new RunnableC1625m1(this, 3);
    private final Runnable mUpdateOrientationRunnable = new RunnableC1664w1(this, 9);
    public int mIconTextColor = -1;
    private int mLastResumedOrientation = 0;
    private boolean mDeferredWidgetResumeIncludeVisiblePage = false;
    private boolean mDeferredWidgetResumeSkipLeftPage = false;
    private int mDeferredWidgetResumeCurrentPage = -1;
    private final Runnable mDeferredWidgetResumeRunnable = new RunnableC1664w1(this, 0);
    private final BroadcastReceiver mReceiver = new AnonymousClass11();
    final Handler mHandler = new Handler(new A1(this, 0));
    private D3.s mDigitalClockConfigOverlay = null;
    private final Runnable mBindAllApplicationsRunnable = new RunnableC1664w1(this, 3);
    private int mAppliedHideNavState = -1;
    private final w3.l0 mTinyDBChange = new w3.l0();

    /* renamed from: com.luutinhit.launcher6.Launcher$11 */
    /* loaded from: classes.dex */
    public class AnonymousClass11 extends BroadcastReceiver {
        public AnonymousClass11() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean z5;
            boolean L5;
            Folder openFolder;
            int i6;
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                Launcher.this.mHandler.sendMessage(Launcher.this.mHandler.obtainMessage(2));
                return;
            }
            if ("android.intent.action.USER_PRESENT".equals(action)) {
                Launcher launcher = Launcher.this;
                launcher.mUserPresent = true;
                launcher.updateAutoAdvanceState();
                Launcher.this.applyNavigationBarVisibility(true);
                Launcher.this.syncAutoDarkModeIfNeeded();
                if (Launcher.this.mLauncherCallbacks != null) {
                    Launcher.this.mLauncherCallbacks.s();
                    return;
                }
                return;
            }
            if (!"android.intent.action.TIME_TICK".equals(action) && !"android.intent.action.TIME_SET".equals(action) && !"android.intent.action.TIMEZONE_CHANGED".equals(action)) {
                if ("com.luutinhit.launcherios.ACTION_SET_BACKGROUND".equals(action)) {
                    Launcher.this.mBlurWallpaperProvider.y();
                    return;
                }
                if ("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE".equals(action)) {
                    try {
                        LauncherModel.f17129K = Launcher.getCombinedHiddenAndProtectedApps(Launcher.this.mTinyDB);
                        com.luutinhit.launcher6.appslibrary.n nVar = Launcher.this.appsLibraryLayout;
                        if (nVar != null) {
                            nVar.V();
                        }
                        if (Launcher.this.mSearchView != null && Launcher.this.mPendingSearchApps != null) {
                            Launcher.this.mSearchView.I(Launcher.this.mPendingSearchApps);
                        }
                        AppSuggestionsWidget.Q0();
                        return;
                    } catch (Throwable th) {
                        th.getMessage();
                        return;
                    }
                }
                if ("com.luutinhit.launcherios.ACTION_RELOAD_WIDGET".equals(action)) {
                    Workspace workspace = Launcher.this.mWorkspace;
                    if (workspace != null) {
                        workspace.getCustomContentCallbacks().getClass();
                        return;
                    }
                    return;
                }
                if ("com.luutinhit.launcherios.ACTION_FORCE_RELOAD_LAUNCHER".equals(action)) {
                    Launcher.this.getHotseat().getLayout().getShortcutsAndWidgets().removeAllViews();
                    LauncherModel launcherModel = Launcher.this.mModel;
                    launcherModel.y(true);
                    InterfaceC1597l2 m5 = launcherModel.m();
                    if (m5 != null && !m5.setLoadOnResume()) {
                        launcherModel.C(-1001, 0);
                        return;
                    }
                    return;
                }
                if ("com.luutinhit.launcherios.ACTION_WEATHER_CACHE_UPDATED".equals(action)) {
                    com.luutinhit.weather.network.n.z(Launcher.this, intent);
                    Launcher.this.syncAutoDarkModeIfNeeded();
                    return;
                }
                if ("com.luutinhit.launcherios.ACTION_WEATHER_CONFIG_CHANGED".equals(action)) {
                    String stringExtra = intent.getStringExtra("extra_pref_key");
                    String stringExtra2 = intent.getStringExtra("extra_pref_value");
                    if (!TextUtils.isEmpty(stringExtra) && stringExtra2 != null) {
                        e5.b.x(Launcher.this).edit().putString(stringExtra, stringExtra2).apply();
                        return;
                    }
                    return;
                }
                if ("com.luutinhit.launcher.ACTION_RATING_STATUS_UPDATED".equals(action)) {
                    if (Launcher.this.mTinyDB != null) {
                        Launcher.this.mTinyDB.g("not_show_exit_dialog", true);
                        return;
                    }
                    return;
                }
                if ("com.luutinhit.SCREEN_UNLOCK".equals(action)) {
                    Launcher.this.applyNavigationBarVisibility(true);
                    if (Launcher.this.mLauncherCallbacks != null) {
                        Launcher.this.mLauncherCallbacks.l();
                        return;
                    }
                    return;
                }
                if ("com.luutinhit.launcherios.ACTION_THEME_STUDIO_APPLIED".equals(action)) {
                    try {
                        if (w3.j0.a(Launcher.this, intent)) {
                            Bundle bundleExtra = intent.getBundleExtra("extra_canonical_prefs_bundle");
                            int i7 = com.luutinhit.launcher6.ioslauncher.j.f18401d;
                            if (bundleExtra != null && bundleExtra.containsKey("preference_icon_corner_radius_percent")) {
                                i6 = bundleExtra.getInt("preference_icon_corner_radius_percent", i7);
                            } else {
                                i6 = i7;
                            }
                            if (i6 != i7 && Launcher.this.mIconCache != null) {
                                Launcher.this.mIconCache.D();
                            }
                            f3.D(Launcher.this);
                            return;
                        }
                        int i8 = com.luutinhit.launcher6.ioslauncher.j.f18401d;
                        w3.P.i(Launcher.this);
                        if (com.luutinhit.launcher6.ioslauncher.j.f18401d != i8) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        SharedPreferences x2 = e5.b.x(Launcher.this);
                        if (x2.contains("preference_liquid_glass")) {
                            L5 = x2.getBoolean("preference_liquid_glass", false);
                        } else {
                            L5 = com.bumptech.glide.e.L(Launcher.this);
                        }
                        Launcher.isUseLiquidGlass = L5;
                        com.luutinhit.launcher6.leftpage.widgets.r.j(x2.getBoolean("preference_weather_widget_liquid_glass", Launcher.isUseLiquidGlass));
                        if (Launcher.this.mBlurWallpaperProvider != null) {
                            Launcher.this.mBlurWallpaperProvider.B();
                            Launcher.this.mBlurWallpaperProvider.y();
                        }
                        int i9 = x2.getInt("color_icon_style", 1);
                        int i10 = x2.getInt("color_tinted_app", -10508056);
                        int i11 = x2.getInt("color_tinted_hue_pos", 148);
                        int i12 = x2.getInt("color_tinted_sat_pos", 88);
                        boolean z6 = x2.getBoolean("dark_mode_auto", false);
                        w3.M.l(Launcher.this);
                        w3.M.R(Launcher.this, z6);
                        w3.M.S(i9, i10, i11, i12);
                        Launcher.this.syncCustomContentPagesLive();
                        boolean z7 = w3.P.f24692b.f24677b;
                        Workspace workspace2 = Launcher.this.mWorkspace;
                        if (workspace2 != null) {
                            int childCount = workspace2.getChildCount();
                            for (int i13 = 0; i13 < childCount; i13++) {
                                View childAt = Launcher.this.mWorkspace.getChildAt(i13);
                                if (childAt instanceof CellLayout) {
                                    ((CellLayout) childAt).setShowIconLabels(z7);
                                }
                            }
                        }
                        Launcher launcher2 = Launcher.this;
                        C1555b0 c1555b0 = launcher2.mDeviceProfile;
                        if (c1555b0 != null) {
                            int max = Math.max(1, Math.round((w3.P.f24692b.f24678c / 100.0f) * (c1555b0.f17776G / 5.0f)));
                            if (max != c1555b0.f17777H) {
                                c1555b0.f17777H = max;
                                c1555b0.f17778I = (int) C1555b0.a(launcher2.getResources(), c1555b0.f17777H);
                                Launcher.O(Launcher.this.mWorkspace, r9.mDeviceProfile.f17777H);
                                Launcher.O(Launcher.this.mHotseat, Launcher.this.mDeviceProfile.f17777H);
                                Workspace workspace3 = Launcher.this.mWorkspace;
                                if (workspace3 != null && (openFolder = workspace3.getOpenFolder()) != null) {
                                    Launcher.O(openFolder, Launcher.this.mDeviceProfile.f17777H);
                                }
                            }
                        }
                        boolean z8 = w3.P.f24692b.f24680f;
                        boolean z9 = x2.getBoolean("iphone_8_style", false);
                        if (Launcher.this.mHotseat != null) {
                            Launcher.this.mHotseat.setIphone8Style(z9);
                            Launcher.this.mHotseat.setDockHidden(z8);
                            Launcher.this.mHotseat.i0();
                        }
                        w3.G.u();
                        if (!w3.P.f24692b.f24679d) {
                            Launcher.this.updateIconTextColor(w3.P.f24692b.e);
                        } else if (Launcher.this.mBlurWallpaperProvider != null) {
                            Launcher.this.mBlurWallpaperProvider.t();
                        }
                        if (z5 && Launcher.this.mModel != null) {
                            LauncherModel launcherModel2 = Launcher.this.mModel;
                            RunnableC1668x1 runnableC1668x1 = new RunnableC1668x1(0, this);
                            launcherModel2.getClass();
                            LauncherModel.A(new RunnableC1648s1(4, launcherModel2, runnableC1668x1));
                            return;
                        }
                        Launcher.this.syncAllSurfacesLiquidGlassState();
                        Launcher.L(Launcher.this);
                        return;
                    } catch (Throwable th2) {
                        th2.getMessage();
                        return;
                    }
                }
                return;
            }
            if ("android.intent.action.TIMEZONE_CHANGED".equals(action)) {
                com.luutinhit.weather.network.n.s();
            }
            Launcher.this.syncAutoDarkModeIfNeeded();
        }
    }

    /* loaded from: classes.dex */
    public class CloseSystemDialogsIntentReceiver extends BroadcastReceiver {
        public CloseSystemDialogsIntentReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Objects.toString(context);
            Objects.toString(intent);
            Launcher.this.closeSystemDialogs();
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.luutinhit.launcher6.i1, com.luutinhit.launcher6.Q2] */
    public Launcher() {
        int i6 = 4;
        this.mBindWidgetModelRunnable = new RunnableC1664w1(this, i6);
        this.mDeferredTiltSensorResumeRunnable = new RunnableC1625m1(this, i6);
    }

    public static void L(Launcher launcher) {
        try {
            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_THEME_STUDIO_APPLY_DONE");
            intent.setPackage(launcher.getPackageName());
            launcher.sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    public static void M(Launcher launcher, String str) {
        if (str != null && launcher.mModel != null) {
            ArrayList arrayList = LauncherModel.f17125G;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
                if (abstractC1584i1 != null && (abstractC1584i1 instanceof W2)) {
                    W2 w22 = (W2) abstractC1584i1;
                    if (w22.g() != null && w22.g().getPackageName().equals(str)) {
                        w22.f18369w++;
                    } else if (str.equals("com.android.server.telecom") && w22.g() != null && (w22.g().toString().toLowerCase().contains("dialer") || w22.g().toString().toLowerCase().contains("dialtacts"))) {
                        w22.f18369w++;
                    }
                } else if (abstractC1584i1 instanceof P0) {
                    ArrayList arrayList2 = ((P0) abstractC1584i1).f17265B;
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList2.get(i7);
                        i7++;
                        W2 w23 = (W2) obj2;
                        if (w23.g() != null && w23.g().getPackageName().equals(str)) {
                            w23.f18369w++;
                            abstractC1584i1.f18369w++;
                        } else if (str.equals("com.android.server.telecom") && w23.g() != null && (w23.g().toString().toLowerCase().contains("dialer") || w23.g().toString().toLowerCase().contains("dialtacts"))) {
                            w23.f18369w++;
                            abstractC1584i1.f18369w++;
                        }
                    }
                }
            }
        }
    }

    public static void O(View view, float f6) {
        if (view != null) {
            if (view instanceof BubbleTextView) {
                ((BubbleTextView) view).h1.setTextSize(0, f6);
                return;
            }
            if (view instanceof FolderIcon) {
                BubbleTextView bubbleTextView = ((FolderIcon) view).f16892W0;
                if (bubbleTextView != null) {
                    bubbleTextView.h1.setTextSize(0, f6);
                    return;
                }
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    O(viewGroup.getChildAt(i6), f6);
                }
            }
        }
    }

    public static void V(V2 v22) {
        if (v22 != null) {
            int childCount = v22.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = v22.getChildAt(i6);
                if (childAt instanceof C1553a2) {
                    W(childAt);
                }
            }
        }
    }

    public static void W(View view) {
        if (view != null) {
            if (view instanceof D3.y) {
                ((D3.y) view).j0(true);
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    W(viewGroup.getChildAt(i6));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.luutinhit.launcher6.P1] */
    public static P1 Y(int i6, Intent intent, int i7, AbstractC1584i1 abstractC1584i1) {
        Objects.toString(intent);
        Objects.toString(abstractC1584i1);
        ?? obj = new Object();
        obj.f17268a = i6;
        obj.f17269b = intent;
        obj.f17270c = abstractC1584i1.f18359m;
        obj.f17271d = abstractC1584i1.f18360n;
        obj.e = abstractC1584i1.f18361o;
        obj.f17272f = abstractC1584i1.f18362p;
        obj.g = i7;
        return obj;
    }

    public static void a(Launcher launcher, float f6) {
        if (!launcher.mPaused && !launcher.isFinishing() && !launcher.isDestroyed()) {
            boolean z5 = launcher.mIsShaking;
            if (z5) {
                w3.C c6 = launcher.mHighlightTiltSensorManager;
                if (c6 != null) {
                    c6.f();
                    return;
                }
                return;
            }
            if (!z5 && !launcher.showingFloatingMenu && !launcher.showingEditMenu && launcher.mState == Q1.f17308l) {
                D2 d22 = launcher.mStateTransitionAnimation;
                if (d22 == null || (!d22.f16693q && !d22.f16690n && !d22.l())) {
                    C1563d0 c1563d0 = launcher.mDragController;
                    if (c1563d0 == null || !c1563d0.f17973f) {
                        Workspace workspace = launcher.mWorkspace;
                        if (workspace != null) {
                            if (!workspace.S()) {
                                launcher.mWorkspace.getClass();
                                if (launcher.mWorkspace.getOpenFolder() != null) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (!launcher.isOpeningSearchView()) {
                            SearchViewLayout searchViewLayout = launcher.mSearchView;
                            if (searchViewLayout == null || !searchViewLayout.H()) {
                                WidgetsContainerView widgetsContainerView = launcher.mWidgetsView;
                                if (widgetsContainerView == null || !widgetsContainerView.isAttachedToWindow() || launcher.mWidgetsView.getVisibility() != 0) {
                                    SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle = launcher.mWidgetsAppStyle;
                                    if (slidingUpWidgetsCellAppStyle == null || !slidingUpWidgetsCellAppStyle.isAttachedToWindow() || launcher.mWidgetsAppStyle.getVisibility() != 0) {
                                        SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = launcher.mCustomizeColorApp;
                                        if (slidingUpCustomizeColorIconStyle == null || !slidingUpCustomizeColorIconStyle.isAttachedToWindow() || launcher.mCustomizeColorApp.getVisibility() != 0) {
                                            D3.s sVar = launcher.mDigitalClockConfigOverlay;
                                            if (sVar == null || !sVar.isAttachedToWindow() || launcher.mDigitalClockConfigOverlay.getVisibility() != 0) {
                                                if (launcher.mPowerManager == null) {
                                                    launcher.mPowerManager = (PowerManager) launcher.getApplicationContext().getSystemService("power");
                                                }
                                                PowerManager powerManager = launcher.mPowerManager;
                                                if (powerManager == null || !powerManager.isPowerSaveMode()) {
                                                    boolean z6 = w3.P.f24691a;
                                                    float f7 = f6 % 360.0f;
                                                    if (f7 < 0.0f) {
                                                        f7 += 360.0f;
                                                    }
                                                    w3.P.f24693c = f7;
                                                    LiquidGlassView.e0(launcher.mDragLayer, f6);
                                                    SearchViewLayout searchViewLayout2 = launcher.mSearchView;
                                                    if (searchViewLayout2 != null && searchViewLayout2.getVisibility() == 0) {
                                                        LiquidGlassView.e0(launcher.mSearchView, f6);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void addDumpLog(String str, String str2, Exception exc, boolean z5) {
    }

    public static /* synthetic */ void b(Launcher launcher) {
        launcher.mPendingGeometryRecreate = false;
        if (!launcher.isFinishing() && !launcher.isDestroyed()) {
            launcher.recreate();
        }
    }

    public static void dumpDebugLogsToConsole() {
    }

    public static /* synthetic */ void e(Launcher launcher) {
        DragLayer dragLayer;
        launcher.mOverlayPipelineWarmupIdleHandler = null;
        if (!launcher.mIsDuplicateInstance && !launcher.isDestroyed() && !launcher.isFinishing() && (dragLayer = launcher.mDragLayer) != null) {
            dragLayer.startOverlayShaderWarmup(isUseLiquidGlass);
        }
    }

    public static void e0(View view) {
        int i6;
        if (view != null) {
            if (view instanceof D3.d) {
                ((D3.d) view).C0();
                return;
            }
            if (view instanceof FolderIcon) {
                FolderIcon folderIcon = (FolderIcon) view;
                if (folderIcon.f16887Q0 != null) {
                    if (isUseLiquidGlass && w3.P.f24692b.f24683j == 0) {
                        folderIcon.setCornerRadiusFraction(com.luutinhit.launcher6.ioslauncher.j.f18400c);
                        folderIcon.setRefractionHeightFraction(0.45f);
                        folderIcon.setRefractionAmountFraction(0.45f);
                        folderIcon.setGlassEnabled(true);
                        if (folderIcon.f16887Q0.getLiquidGlassBackdropManager() != null) {
                            folderIcon.setBackdropManager(folderIcon.f16887Q0.getLiquidGlassBackdropManager());
                        }
                        BubbleTextView bubbleTextView = folderIcon.f16892W0;
                        if (bubbleTextView != null && bubbleTextView.getIconView() != null) {
                            folderIcon.f16892W0.getIconView().setBackground(null);
                        }
                        Folder folder = folderIcon.f16888R0;
                        if (folder != null) {
                            folder.setFolderBackgroundBitmap(folderIcon.getBlurGlassWallpaper());
                        }
                        folderIcon.G();
                    } else {
                        folderIcon.setGlassEnabled(false);
                        BubbleTextView bubbleTextView2 = folderIcon.f16892W0;
                        if (bubbleTextView2 != null && bubbleTextView2.getIconView() != null) {
                            folderIcon.f16892W0.getIconView().g();
                        }
                        Folder folder2 = folderIcon.f16888R0;
                        if (folder2 != null) {
                            if (folderIcon.f16887Q0.isDarkMode) {
                                i6 = R.drawable.folder_background_dark;
                            } else {
                                i6 = R.drawable.folder_background;
                            }
                            folder2.setFolderBackgroundResource(i6);
                        }
                    }
                    folderIcon.L();
                    folderIcon.invalidate();
                    return;
                }
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    e0(viewGroup.getChildAt(i7));
                }
            }
        }
    }

    public static /* synthetic */ void f(Launcher launcher, Pair pair) {
        try {
            ArrayList e = launcher.mTinyDB.e("list_hidden_apps");
            String flattenToString = ((ComponentName) pair.first).flattenToString();
            if (!e.contains(flattenToString)) {
                e.add(flattenToString);
                launcher.mTinyDB.j("list_hidden_apps", e);
            }
            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
            intent.putExtra("HIDDEN_APPS_UPDATED", new String[0]);
            intent.putExtra("HIDDEN_APPS_REMOVED", new String[]{flattenToString});
            launcher.sendBroadcast(intent);
            Toast.makeText(launcher, R.string.app_hidden_from_workspace, 0).show();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static Launcher getActiveInstance() {
        WeakReference<Launcher> weakReference = sActiveLauncherRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static Pair<ComponentName, Integer> getAppInfoFlags(Object obj) {
        Objects.toString(obj);
        if (obj instanceof C1558c) {
            C1558c c1558c = (C1558c) obj;
            return Pair.create(c1558c.f17842E, Integer.valueOf(c1558c.f17844G));
        }
        if (obj instanceof W2) {
            W2 w22 = (W2) obj;
            ComponentName g = w22.g();
            if (w22.f18358l == 0 && g != null) {
                return Pair.create(g, Integer.valueOf(w22.f17437K));
            }
            return null;
        }
        return null;
    }

    public static Set<String> getCombinedHiddenAndProtectedApps(w3.k0 k0Var) {
        HashSet hashSet = new HashSet();
        if (k0Var != null) {
            Iterator it = k0Var.d("list_hidden_apps").iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            Iterator it2 = k0Var.d("list_protected_apps").iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (!TextUtils.isEmpty(str2)) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    public static S getCustomAppWidget(String str) {
        if (str == null) {
            HashMap hashMap = U.f17372a;
            return null;
        }
        HashMap hashMap2 = U.f17372a;
        S s4 = (S) hashMap2.get(str);
        if (s4 != null) {
            return s4;
        }
        if (str.contains("/")) {
            str = str.substring(str.indexOf(47) + 1);
            S s5 = (S) hashMap2.get(str);
            if (s5 != null) {
                return s5;
            }
        }
        if (str.contains("WorldClock")) {
            return (S) hashMap2.get(WorldClockWidget_4x2.class.getName());
        }
        if (str.contains("AnalogClock")) {
            return (S) hashMap2.get(AnalogClockWidget_2x2.class.getName());
        }
        if (str.contains("DigitalClock")) {
            return (S) hashMap2.get(DigitalClockWidget_2x2.class.getName());
        }
        if (!str.contains("BatteryWidget_4x2") && !str.contains("Battery_4x2")) {
            if (str.contains("Battery")) {
                return (S) hashMap2.get(BatteryWidget2x2.class.getName());
            }
            if (str.contains("WeatherWidget_2x2")) {
                return (S) hashMap2.get(WeatherWidget_2x2.class.getName());
            }
            if (str.contains("Weather")) {
                return (S) hashMap2.get(WeatherWidget.class.getName());
            }
            if (str.contains("CalendarWidget_2x2")) {
                return (S) hashMap2.get(CalendarWidget_2x2.class.getName());
            }
            if (!str.endsWith(".CalendarWidget") && !str.equals("CalendarWidget") && !str.contains("CalendarWidget_4x2") && !str.contains("Calendar_4x2")) {
                if (str.contains("Calendar")) {
                    return (S) hashMap2.get(CalendarWidget_2x2.class.getName());
                }
                if (!str.contains("FavoriteContact") && !str.contains("Contact")) {
                    if (!str.contains("PhotoWidget_4x2") && !str.contains("PictureWidget_4x2") && !str.contains("Photo_4x2")) {
                        if (!str.contains("Photo") && !str.contains("Picture")) {
                            if (str.contains("MusicWidget_4x2")) {
                                return (S) hashMap2.get(MusicWidget_4x2.class.getName());
                            }
                            if (str.contains("Music")) {
                                return (S) hashMap2.get(MusicWidget_2x2.class.getName());
                            }
                            if (str.contains("NotesWidget_4x2")) {
                                return (S) hashMap2.get(NotesWidget_4x2.class.getName());
                            }
                            if (str.contains("Notes")) {
                                return (S) hashMap2.get(NotesWidget_2x2.class.getName());
                            }
                            if (str.contains("CountdownWidget_4x2")) {
                                return (S) hashMap2.get(CountdownWidget_4x2.class.getName());
                            }
                            if (str.contains("Countdown")) {
                                return (S) hashMap2.get(CountdownWidget_2x2.class.getName());
                            }
                            if (!str.contains("AppSuggestionsWidget_2x2") && !str.contains("Suggestions_2x2")) {
                                if (!str.contains("AppSuggestions") && !str.contains("Suggestions")) {
                                    if (!str.contains("Launcher$")) {
                                        return null;
                                    }
                                    return (S) hashMap2.get(DigitalClockWidget_2x2.class.getName());
                                }
                                return (S) hashMap2.get(AppSuggestionsWidget.class.getName());
                            }
                            return (S) hashMap2.get(AppSuggestionsWidget_2x2.class.getName());
                        }
                        return (S) hashMap2.get(PhotoWidget_2x2.class.getName());
                    }
                    return (S) hashMap2.get(PhotoWidget_4x2.class.getName());
                }
                return (S) hashMap2.get(FavoriteContactWidget.class.getName());
            }
            return (S) hashMap2.get(CalendarWidget.class.getName());
        }
        return (S) hashMap2.get(BatteryWidget_4x2.class.getName());
    }

    public static List<View> getFolderContents(View view) {
        Objects.toString(view);
        if (view instanceof FolderIcon) {
            return ((FolderIcon) view).getFolder().getItemsInReadingOrder();
        }
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ void h(Launcher launcher, com.luutinhit.launcher6.appslibrary.n nVar, ArrayList arrayList) {
        if (!launcher.isFinishing() && !launcher.isDestroyed() && launcher.appsLibraryLayout == nVar) {
            if (!arrayList.isEmpty()) {
                nVar.setApps(arrayList);
                return;
            }
            ArrayList<C1558c> arrayList2 = launcher.mPendingSearchApps;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                nVar.setApps(new ArrayList<>(launcher.mPendingSearchApps));
            }
        }
    }

    public static void j(Launcher launcher, Bitmap bitmap, int i6, int i7) {
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = launcher.mFloatingMenu;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e != null) {
            if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24153P0 && sharedPreferencesOnSharedPreferenceChangeListenerC2135e.B() && w3.P.f() && !bitmap.isRecycled()) {
                Launcher launcher2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
                int[] iArr = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24174o1;
                if (launcher2 != null && launcher2.getDragLayer() != null) {
                    launcher2.getDragLayer().getLocationOnScreen(iArr);
                }
                Bitmap bitmap2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24177r1;
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24177r1 = bitmap;
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setBackdropManager(null);
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.R(bitmap, iArr[0], iArr[1], false, i6, i7);
                if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                C2133c c2133c = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24178s1;
                if (c2133c != null) {
                    SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = c2133c.f24127F;
                    if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.B()) {
                        boolean z5 = c2133c.f24139n;
                        int[] iArr2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24174o1;
                        if (z5) {
                            float max = Math.max(0.05f, sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.getScaleX());
                            float max2 = Math.max(0.05f, sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.getScaleY());
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.c0(w3.a0.a(1.0f, max, c2133c.f24144s * c2133c.f24142q, iArr2[0] + sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24171k1), w3.a0.a(1.0f, max2, c2133c.f24145t * c2133c.f24143r, sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.getTranslationY() + iArr2[1] + sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24172l1), max, max2);
                            return;
                        }
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.c0(sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.getTranslationX() + iArr2[0] + sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24171k1, sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.getTranslationY() + iArr2[1] + sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24172l1, 1.0f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
                return;
            }
            return;
        }
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public static /* synthetic */ void q(Launcher launcher) {
        if (!launcher.mPaused && !launcher.isFinishing() && !launcher.isDestroyed()) {
            launcher.f0(true);
        }
    }

    public static /* synthetic */ void r(Launcher launcher) {
        if (!launcher.isDestroyed() && launcher.mDigitalClockConfigOverlay == null) {
            launcher.mDigitalClockConfigOverlay = new D3.s(launcher);
        }
    }

    public static void refreshIconStyleOnActiveInstance() {
        Launcher activeInstance = getActiveInstance();
        if (activeInstance != null && !activeInstance.isFinishing() && !activeInstance.isDestroyed()) {
            activeInstance.applyIconStyleToVisibleScreen();
            activeInstance.applyIconStyleToAllSurfacesSmooth();
        }
    }

    public static void s(Context context, String str, X0 x02, WeakReference weakReference) {
        SearchViewLayout searchViewLayout;
        try {
            AbstractC2185g.e(context, str);
            if (x02 != null) {
                x02.V(str);
            }
            AppSuggestionsWidget.R0();
            Launcher launcher = (Launcher) weakReference.get();
            if (launcher != null && !launcher.isDestroyed() && (searchViewLayout = launcher.mSearchView) != null) {
                try {
                    new CallableC1990a(new B3.m(1, searchViewLayout, str)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new f5.h(11, searchViewLayout), g4.b.a(), 0));
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th) {
                    com.bumptech.glide.d.h0(th);
                    NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                    nullPointerException.initCause(th);
                    throw nullPointerException;
                }
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public final void N(C1557b2 c1557b2, C1561c2 c1561c2, boolean z5) {
        int i6;
        c1557b2.f17838G.setTag(c1557b2);
        if (!c1557b2.f17837F) {
            ViewOnKeyListenerC1570f.d(c1557b2.f18363q, c1557b2.f18364r, c1557b2.f17838G, this);
            c1557b2.f17837F = true;
        }
        c1557b2.f17838G.setFocusable(true);
        c1557b2.f17838G.setOnFocusChangeListener(this.mFocusHandler);
        Workspace workspace = this.mWorkspace;
        AppWidgetHostView appWidgetHostView = c1557b2.f17838G;
        long j6 = c1557b2.f18359m;
        long j7 = c1557b2.f18360n;
        int i7 = c1557b2.f18361o;
        int i8 = c1557b2.f18362p;
        int i9 = c1557b2.f18363q;
        int i10 = c1557b2.f18364r;
        workspace.getClass();
        Objects.toString(appWidgetHostView);
        workspace.x0(appWidgetHostView, j6, j7, i7, i8, i9, i10, z5, false);
        if (!c1557b2.g()) {
            AppWidgetHostView appWidgetHostView2 = c1557b2.f17838G;
            if (c1561c2 != null && (i6 = ((AppWidgetProviderInfo) c1561c2).autoAdvanceViewId) != -1) {
                KeyEvent.Callback findViewById = appWidgetHostView2.findViewById(i6);
                if (findViewById instanceof Advanceable) {
                    this.mWidgetsToAdvance.put(appWidgetHostView2, c1561c2);
                    ((Advanceable) findViewById).fyiWillBeAdvancedByHostKThx();
                    updateAutoAdvanceState();
                }
            }
        }
    }

    public final long P(P1 p12) {
        W2 b2;
        ComponentName componentName;
        boolean z5;
        boolean p5;
        Objects.toString(p12);
        long j6 = p12.f17271d;
        if (p12.f17270c == -100 && this.mWorkspace.W0(j6) == null) {
            this.mWorkspace.w0();
            j6 = this.mWorkspace.F0();
        }
        long j7 = j6;
        int i6 = p12.f17268a;
        if (i6 != 1) {
            if (i6 != 5) {
                if (i6 == 12) {
                    C1553a2 X02 = this.mWorkspace.X0(p12.g);
                    if (X02 != null && (X02 instanceof R2)) {
                        C1557b2 c1557b2 = (C1557b2) X02.getTag();
                        c1557b2.f17835D = 0;
                        this.mWorkspace.l1();
                        LauncherModel.G(this, c1557b2);
                    }
                }
            } else {
                completeAddAppWidget(p12.g, p12.f17270c, j7, null, null);
            }
        } else {
            Intent intent = p12.f17269b;
            long j8 = p12.f17270c;
            int i7 = p12.e;
            int i8 = p12.f17272f;
            Objects.toString(intent);
            int[] iArr = this.mTmpAddItemCellCoordinates;
            this.mPendingAddInfo.getClass();
            CellLayout cellLayout = getCellLayout(j8, j7);
            C1568e1 a6 = InstallShortcutReceiver.a(this, intent);
            if (a6 == null) {
                b2 = null;
            } else {
                b2 = a6.b();
            }
            if (b2 != null && (componentName = this.mPendingAddInfo.f17314B) != null) {
                if (!w3.j0.p(this, b2.f17428B, componentName.getPackageName())) {
                    b2.f17428B.toUri(0);
                } else {
                    View createShortcut = createShortcut(b2);
                    if (getWorkspace().getCurrentCellLayout().f16637M.e(i7, i8) == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (i7 >= 0 && i8 >= 0 && z5) {
                        iArr[0] = i7;
                        iArr[1] = i8;
                        if (!this.mWorkspace.I0(createShortcut, j8, cellLayout, iArr, 0.0f, true, null, null)) {
                            C1636p0 c1636p0 = new C1636p0();
                            c1636p0.g = b2;
                            boolean y02 = this.mWorkspace.y0(createShortcut, cellLayout, iArr, 0.0f, c1636p0, true);
                            cellLayout = cellLayout;
                            iArr = iArr;
                            if (!y02) {
                                p5 = true;
                            }
                        }
                    } else {
                        p5 = cellLayout.p(1, 1, iArr);
                    }
                    if (!p5) {
                        showOutOfSpaceMessage(isHotseatLayout(cellLayout));
                    } else {
                        LauncherModel.c(this, b2, j8, j7, iArr[0], iArr[1]);
                        if (!this.mRestoring) {
                            Workspace workspace = this.mWorkspace;
                            int i9 = iArr[0];
                            int i10 = iArr[1];
                            boolean isWorkspaceLocked = isWorkspaceLocked();
                            workspace.getClass();
                            Objects.toString(createShortcut);
                            workspace.x0(createShortcut, j8, j7, i9, i10, 1, 1, isWorkspaceLocked, false);
                            j7 = j7;
                        }
                    }
                }
            }
        }
        Z();
        return j7;
    }

    public final void R(C1557b2 c1557b2) {
        ComponentName componentName;
        int i6;
        Objects.toString(c1557b2);
        V1 appWidgetHost = getAppWidgetHost();
        if (appWidgetHost != null && !c1557b2.g() && (c1557b2.f17835D & 1) == 0) {
            new AsyncTaskC1574g(1, appWidgetHost, c1557b2).executeOnExecutor(f3.f18262o, new Void[0]);
        }
        LauncherModel.f(this, c1557b2);
        if (this.mTinyDB != null) {
            if (c1557b2.g()) {
                i6 = (int) c1557b2.f18357k;
            } else {
                i6 = c1557b2.f17833B;
            }
            w3.k0 k0Var = this.mTinyDB;
            boolean g = c1557b2.g();
            if (i6 <= 0) {
                k0Var.getClass();
            } else {
                k0Var.f24797a.edit().remove(w3.k0.a(i6, g)).apply();
            }
        }
        if (c1557b2.g() && c1557b2.f18357k > 0 && (componentName = c1557b2.f17834C) != null) {
            String className = componentName.getClassName();
            int i7 = (int) c1557b2.f18357k;
            if (!PhotoWidget_2x2.class.getName().equals(className) && !PhotoWidget_4x2.class.getName().equals(className)) {
                if (!NotesWidget_2x2.class.getName().equals(className) && !NotesWidget_4x2.class.getName().equals(className)) {
                    if (!CountdownWidget_2x2.class.getName().equals(className) && !CountdownWidget_4x2.class.getName().equals(className)) {
                        if (WorldClockWidget_4x2.class.getName().equals(className)) {
                            com.luutinhit.launcher6.leftpage.widgets.m0.a(this, i7);
                            return;
                        }
                        return;
                    }
                    com.luutinhit.launcher6.leftpage.widgets.D.d(this, i7);
                    return;
                }
                com.luutinhit.launcher6.leftpage.widgets.W.b(this, i7);
                return;
            }
            PhotoWidget.J0(this, i7);
        }
    }

    public final void S(int i6, ArrayList arrayList) {
        if (i6 == this.mStyleSyncSeq && !isFinishing() && !isDestroyed()) {
            View view = this.mDragLayer;
            if (view == null) {
                if (getWindow() != null) {
                    view = getWindow().getDecorView();
                } else {
                    view = null;
                }
            }
            View view2 = view;
            if (view2 == null) {
                applyIconStyleToAllSurfaces();
            } else {
                view2.postOnAnimation(new J1(this, i6, new int[]{0}, arrayList, arrayList.size(), view2));
            }
        }
    }

    public final void T() {
        if (this.mAppWidgetHost == null && !isDestroyed()) {
            this.mAppWidgetHost = new V1(this);
        }
    }

    public final void U() {
        if (!closeWidgetConfigOverlay(true)) {
            if (isCustomizeColorAppVisible()) {
                SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.mCustomizeColorApp;
                A3.e panelState = slidingUpCustomizeColorIconStyle.getPanelState();
                A3.e eVar = A3.e.f100l;
                if (panelState != eVar) {
                    slidingUpCustomizeColorIconStyle.setPanelState(eVar);
                    return;
                } else {
                    slidingUpCustomizeColorIconStyle.z();
                    return;
                }
            }
            InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
            if (interfaceC1569e2 != null) {
                interfaceC1569e2.g();
            }
            C1563d0 c1563d0 = this.mDragController;
            if (c1563d0 != null && c1563d0.f17973f) {
                c1563d0.a();
                return;
            }
            if (isOpeningFloatingMenu()) {
                closeFloatingMenu();
                return;
            }
            BlurScreenLayout blurScreenLayout = this.mBlurBackgroundView;
            if (blurScreenLayout != null && blurScreenLayout.t()) {
                this.mBlurBackgroundView.r(0, false);
            }
            BlurScreenLayout blurScreenLayout2 = this.mFloatingBackgroundView;
            if (blurScreenLayout2 != null && blurScreenLayout2.t()) {
                this.mFloatingBackgroundView.r(0, true);
            }
            SearchViewLayout searchViewLayout = this.mSearchView;
            if (searchViewLayout != null && searchViewLayout.H()) {
                this.mSearchView.y();
            }
            if (isOpeningEditMenu()) {
                closeEditMenu();
            }
            if (isAppsViewVisible()) {
                showWorkspace(true);
                return;
            }
            if (isWidgetsViewVisible()) {
                closeWidgetViewWithAnimation();
                return;
            }
            Workspace workspace = this.mWorkspace;
            if (workspace != null && workspace.d1()) {
                showWorkspace(true);
                return;
            }
            Workspace workspace2 = this.mWorkspace;
            if (workspace2 != null && workspace2.getOpenFolder() != null) {
                Folder openFolder = this.mWorkspace.getOpenFolder();
                if (openFolder.f16855a0) {
                    openFolder.O();
                    return;
                } else {
                    closeFolder();
                    return;
                }
            }
            Workspace workspace3 = this.mWorkspace;
            if (workspace3 != null) {
                workspace3.f17487b1.getDragLayer().clearAllResizeFrames();
                Workspace workspace4 = this.mWorkspace;
                if (!workspace4.f17231c0 && workspace4.f17220O == 0) {
                    workspace4.n0(workspace4.f17254s);
                }
                cancelShakingAnimation();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(boolean z5) {
        boolean z6;
        boolean z7;
        ViewOnClickListenerC1988d viewOnClickListenerC1988d;
        boolean z8 = false;
        if (!z5) {
            try {
                if (this.leftPage != null && this.mWorkspace != null && isOpeningLeftPage()) {
                    Workspace workspace = this.mWorkspace;
                    if (!workspace.e1() && !workspace.f1()) {
                        z6 = false;
                        if (z6 && this.mWorkspace.getCustomContentCallbacks() != null) {
                            this.mWorkspace.getCustomContentCallbacks().g(true);
                            z5 = true;
                        }
                    }
                    z6 = true;
                    if (z6) {
                        this.mWorkspace.getCustomContentCallbacks().g(true);
                        z5 = true;
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        Workspace workspace2 = this.mWorkspace;
        if (workspace2 == null) {
            if (!z5 && (viewOnClickListenerC1988d = this.leftPage) != null) {
                W(viewOnClickListenerC1988d);
                return;
            }
            return;
        }
        int currentPage = workspace2.getCurrentPage();
        D2 d22 = this.mStateTransitionAnimation;
        if (d22 != null) {
            if (!d22.f16689m && !d22.f16690n && !d22.f16693q && !d22.l()) {
                z7 = false;
                if (z7) {
                    z8 = true;
                }
            }
            z7 = true;
            if (z7) {
            }
        }
        if (!z8) {
            View childAt = this.mWorkspace.getChildAt(currentPage);
            if (childAt instanceof CellLayout) {
                V(((CellLayout) childAt).getShortcutsAndWidgets());
            }
        }
        this.mDeferredWidgetResumeCurrentPage = currentPage;
        this.mDeferredWidgetResumeIncludeVisiblePage = z8;
        this.mDeferredWidgetResumeSkipLeftPage = z5;
        View view = this.mDragLayer;
        if (view == null) {
            view = this.mWorkspace;
        }
        view.removeCallbacks(this.mDeferredWidgetResumeRunnable);
        if (z8) {
            view.postDelayed(this.mDeferredWidgetResumeRunnable, 280L);
        } else {
            view.postOnAnimation(this.mDeferredWidgetResumeRunnable);
        }
    }

    public final void Z() {
        Q2 q22 = this.mPendingAddInfo;
        q22.f18359m = -1L;
        q22.f18360n = -1L;
        q22.f18362p = -1;
        q22.f18361o = -1;
        q22.f18364r = -1;
        q22.f18363q = -1;
        q22.f18366t = 1;
        q22.f18365s = 1;
        q22.f17314B = null;
    }

    public final void a0(boolean z5) {
        try {
            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
            intent.setPackage(getPackageName());
            intent.putExtra("dark_mode", z5);
            sendBroadcast(intent);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void addAppWidgetFromDropImpl(int i6, AbstractC1584i1 abstractC1584i1, AppWidgetHostView appWidgetHostView, C1561c2 c1561c2) {
        addAppWidgetImpl(i6, abstractC1584i1, appWidgetHostView, c1561c2, 0);
    }

    public void addAppWidgetImpl(int i6, AbstractC1584i1 abstractC1584i1, AppWidgetHostView appWidgetHostView, C1561c2 c1561c2, int i7) {
        if (((AppWidgetProviderInfo) c1561c2).configure != null) {
            this.mPendingAddWidgetInfo = c1561c2;
            this.mPendingAddWidgetId = i6;
            this.mAppWidgetManager.l(c1561c2, i6, this, this.mAppWidgetHost, 5);
        } else {
            RunnableC1664w1 runnableC1664w1 = new RunnableC1664w1(this, 6);
            completeAddAppWidget(i6, abstractC1584i1.f18359m, abstractC1584i1.f18360n, appWidgetHostView, c1561c2);
            this.mWorkspace.o1(true, runnableC1664w1, i7, false);
        }
    }

    public FolderIcon addFolder(CellLayout cellLayout, long j6, long j7, int i6, int i7) {
        Objects.toString(cellLayout);
        P0 p02 = new P0();
        p02.f18371y = getText(R.string.folder_name);
        LauncherModel.c(this, p02, j6, j7, i6, i7);
        sFolders.put(p02.f18357k, p02);
        FolderIcon m02 = FolderIcon.m0(this, cellLayout, p02, this.mIconCache);
        Workspace workspace = this.mWorkspace;
        boolean isWorkspaceLocked = isWorkspaceLocked();
        workspace.getClass();
        Objects.toString(m02);
        workspace.x0(m02, j6, j7, i6, i7, 1, 1, isWorkspaceLocked, false);
        this.mWorkspace.U0(m02).getShortcutsAndWidgets().g(m02);
        return m02;
    }

    public void addOnResumeCallback(Runnable runnable) {
        Objects.toString(runnable);
        this.mOnResumeCallbacks.add(runnable);
    }

    public void addPendingItem(Q2 q22, long j6, long j7, int[] iArr, int i6, int i7) {
        Parcelable parcelable;
        Objects.toString(q22);
        int i8 = q22.f18358l;
        if (i8 != 1) {
            if (i8 != 4 && i8 != 5) {
                throw new IllegalStateException("Unknown item type: " + q22.f18358l);
            }
            int[] iArr2 = {i6, i7};
            B3.c cVar = (B3.c) q22;
            Z();
            Q2 q23 = this.mPendingAddInfo;
            cVar.f18359m = j6;
            q23.f18359m = j6;
            cVar.f18360n = j7;
            q23.f18360n = j7;
            q23.f18365s = cVar.f18365s;
            q23.f18366t = cVar.f18366t;
            if (iArr != null) {
                q23.f18361o = iArr[0];
                q23.f18362p = iArr[1];
            }
            q23.f18363q = iArr2[0];
            q23.f18364r = iArr2[1];
            AppWidgetHostView appWidgetHostView = cVar.f539E;
            C1561c2 c1561c2 = cVar.f538D;
            if (appWidgetHostView != null) {
                getDragLayer().removeView(appWidgetHostView);
                addAppWidgetFromDropImpl(appWidgetHostView.getAppWidgetId(), cVar, appWidgetHostView, c1561c2);
                cVar.f539E = null;
                return;
            }
            if (c1561c2 != null && c1561c2.f17849k) {
                addAppWidgetFromDropImpl(-100, cVar, null, c1561c2);
                return;
            }
            int allocateAppWidgetId = getAppWidgetHost().allocateAppWidgetId();
            if (this.mAppWidgetManager.a(allocateAppWidgetId, c1561c2, cVar.f540F)) {
                addAppWidgetFromDropImpl(allocateAppWidgetId, cVar, null, c1561c2);
                return;
            }
            this.mPendingAddWidgetInfo = c1561c2;
            Intent intent = new Intent("android.appwidget.action.APPWIDGET_BIND");
            intent.putExtra("appWidgetId", allocateAppWidgetId);
            intent.putExtra("appWidgetProvider", cVar.f17314B);
            com.luutinhit.launcher6.compat.q h6 = this.mAppWidgetManager.h(this.mPendingAddWidgetInfo);
            h6.getClass();
            if (f3.f18258k && (parcelable = h6.f17880a) != null) {
                intent.putExtra("appWidgetProviderProfile", parcelable);
            }
            startActivityForResult(intent, 11);
            return;
        }
        ComponentName componentName = q22.f17314B;
        Objects.toString(componentName);
        Z();
        Q2 q24 = this.mPendingAddInfo;
        q24.f18359m = j6;
        q24.f18360n = j7;
        q24.f17314B = componentName;
        if (iArr != null) {
            q24.f18361o = iArr[0];
            q24.f18362p = iArr[1];
        }
        Intent intent2 = new Intent("android.intent.action.CREATE_SHORTCUT");
        intent2.setComponent(componentName);
        f3.I(this, intent2, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addToCustomContentPage(View view, N1 n12, String str, int i6) {
        long j6;
        Objects.toString(view);
        Objects.toString(n12);
        Workspace workspace = this.mWorkspace;
        workspace.getClass();
        if (i6 == 0) {
            j6 = -301;
        } else {
            j6 = -302;
        }
        CellLayout W02 = workspace.W0(j6);
        if (W02 != null && workspace.T0(j6) >= 0) {
            L l2 = new L(0, 0, W02.getCountX(), W02.getCountY());
            l2.f17106j = false;
            l2.f17105i = true;
            if (view instanceof InterfaceC1564d1) {
                ((InterfaceC1564d1) view).setInsets(workspace.f17255s0);
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            W02.removeAllViews();
            view.setFocusable(true);
            view.setOnKeyListener(new S0(0));
            view.setOnFocusChangeListener(workspace.f17487b1.mFocusHandler.getHideIndicatorOnFocusListener());
            W02.a(view, 0, 0, l2, true);
            if (i6 == 0) {
                workspace.f17481W0 = str;
                workspace.f17473R0 = n12;
            } else {
                workspace.f17483X0 = str;
                workspace.f17474S0 = n12;
            }
            workspace.f17479V0 = -1.0f;
        }
    }

    public void applyDarkModeSmooth(boolean z5, boolean z6) {
        boolean z7;
        com.luutinhit.launcher6.appslibrary.n nVar;
        ViewOnClickListenerC1988d viewOnClickListenerC1988d;
        boolean z8;
        int i6;
        ViewOnClickListenerC1988d viewOnClickListenerC1988d2;
        SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle;
        boolean z9 = true;
        int i7 = this.mDarkModeSyncSeq + 1;
        this.mDarkModeSyncSeq = i7;
        this.isDarkMode = z5;
        w3.k0 k0Var = this.mTinyDB;
        if (k0Var != null && k0Var.b("dark_mode") != z5) {
            this.mApplyingDarkModeInternal = true;
            try {
                this.mTinyDB.g("dark_mode", z5);
            } finally {
                this.mApplyingDarkModeInternal = false;
            }
        }
        updateEditActionButtonsTheme();
        if (!z6 && (slidingUpCustomizeColorIconStyle = this.mCustomizeColorApp) != null) {
            slidingUpCustomizeColorIconStyle.setDarkMode(this.isDarkMode);
        }
        boolean isOpeningLeftPage = isOpeningLeftPage();
        if (isOpeningLeftPage && (viewOnClickListenerC1988d2 = this.leftPage) != null) {
            viewOnClickListenerC1988d2.setDarkMode(this.isDarkMode);
        }
        com.luutinhit.launcher6.appslibrary.n nVar2 = this.appsLibraryLayout;
        if (nVar2 != null && nVar2.getVisibility() == 0 && this.appsLibraryLayout.getAlpha() > 0.01f) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            this.appsLibraryLayout.setDarkMode(this.isDarkMode);
        }
        if (!z6) {
            if (w3.M.f24657p) {
                w3.M.R(this, false);
                z8 = true;
            } else {
                z8 = false;
            }
            int i8 = w3.M.f24655o;
            if (i8 != 3) {
                if (i8 != 2 && i8 != (i6 = !this.isDarkMode ? 1 : 0)) {
                    w3.M.O(this, i6, w3.M.f24661r, w3.M.f24668v, w3.M.f24669w);
                } else {
                    z9 = z8;
                }
            }
        } else {
            z9 = false;
        }
        w3.l0 l0Var = this.mTinyDBChange;
        boolean z10 = this.isDarkMode;
        Iterator it = l0Var.f24798a.iterator();
        while (it.hasNext()) {
            w3.X x2 = (w3.X) ((WeakReference) it.next()).get();
            if (x2 != null) {
                x2.b(z10);
            } else {
                it.remove();
            }
        }
        if (z9) {
            applyIconStyleToVisibleScreen();
            applyIconStyleToAllSurfacesSmooth();
        }
        View view = this.mDragLayer;
        if (view == null) {
            if (getWindow() != null) {
                view = getWindow().getDecorView();
            } else {
                view = null;
            }
        }
        View view2 = view;
        if (view2 == null) {
            if (!isOpeningLeftPage && (viewOnClickListenerC1988d = this.leftPage) != null) {
                viewOnClickListenerC1988d.setDarkMode(this.isDarkMode);
            }
            if (!z7 && (nVar = this.appsLibraryLayout) != null) {
                nVar.setDarkMode(this.isDarkMode);
            }
            WidgetsContainerView widgetsContainerView = this.mWidgetsView;
            if (widgetsContainerView != null) {
                widgetsContainerView.setDarkMode(this.isDarkMode);
            }
            SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle = this.mWidgetsAppStyle;
            if (slidingUpWidgetsCellAppStyle != null) {
                slidingUpWidgetsCellAppStyle.setDarkMode(this.isDarkMode);
            }
            n3.j jVar = this.mEditMenu;
            if (jVar != null) {
                jVar.setDarkMode(this.isDarkMode);
            }
            if (z6) {
                a0(z5);
                return;
            }
            return;
        }
        view2.postOnAnimation(new K1(this, i7, new int[]{0}, isOpeningLeftPage, view2, z7, z6, z5));
    }

    public void applyIconStyleToAllSurfaces() {
        try {
            Workspace workspace = this.mWorkspace;
            if (workspace != null) {
                ArrayList<V2> allShortcutAndWidgetContainers = workspace.getAllShortcutAndWidgetContainers();
                for (int i6 = 0; i6 < allShortcutAndWidgetContainers.size(); i6++) {
                    V2 v22 = allShortcutAndWidgetContainers.get(i6);
                    if (v22 != null) {
                        v22.m();
                    }
                }
                Folder openFolder = this.mWorkspace.getOpenFolder();
                if (openFolder != null) {
                    openFolder.W();
                }
            }
            AppSuggestionsWidget.T0();
            com.luutinhit.launcher6.appslibrary.n nVar = this.appsLibraryLayout;
            if (nVar != null) {
                nVar.W();
            }
            SearchViewLayout searchViewLayout = this.mSearchView;
            if (searchViewLayout != null) {
                searchViewLayout.K();
            }
            WidgetsContainerView widgetsContainerView = this.mWidgetsView;
            if (widgetsContainerView != null) {
                widgetsContainerView.y();
            }
            w3.M.h();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:2:0x0000, B:4:0x0011, B:6:0x001d, B:7:0x0028, B:9:0x002c, B:11:0x0032, B:12:0x003c, B:14:0x0046, B:15:0x004b, B:17:0x0051, B:21:0x005d, B:23:0x0060, B:30:0x0067, B:32:0x006d, B:33:0x0072, B:35:0x0078, B:37:0x0084, B:46:0x00e9, B:48:0x0099, B:50:0x009f, B:52:0x00a5, B:53:0x00aa, B:55:0x00b0, B:57:0x00bc, B:59:0x00cb, B:62:0x00d2, B:64:0x00dd), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b0 A[Catch: all -> 0x0024, LOOP:2: B:53:0x00aa->B:55:0x00b0, LOOP_END, TryCatch #0 {all -> 0x0024, blocks: (B:2:0x0000, B:4:0x0011, B:6:0x001d, B:7:0x0028, B:9:0x002c, B:11:0x0032, B:12:0x003c, B:14:0x0046, B:15:0x004b, B:17:0x0051, B:21:0x005d, B:23:0x0060, B:30:0x0067, B:32:0x006d, B:33:0x0072, B:35:0x0078, B:37:0x0084, B:46:0x00e9, B:48:0x0099, B:50:0x009f, B:52:0x00a5, B:53:0x00aa, B:55:0x00b0, B:57:0x00bc, B:59:0x00cb, B:62:0x00d2, B:64:0x00dd), top: B:1:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void applyIconStyleToAllSurfacesSmooth() {
        V2 v22;
        Hotseat hotseat;
        ArrayList arrayList;
        Workspace workspace;
        int i6;
        ArrayList arrayList2;
        boolean z5;
        RunnableC1644r1 runnableC1644r1;
        try {
            int i7 = this.mStyleSyncSeq + 1;
            this.mStyleSyncSeq = i7;
            int u4 = w3.M.u();
            int i8 = w3.M.f24670x;
            Workspace workspace2 = this.mWorkspace;
            V2 v23 = null;
            if (workspace2 != null) {
                View childAt = workspace2.getChildAt(workspace2.getCurrentPage());
                if (childAt instanceof CellLayout) {
                    v22 = ((CellLayout) childAt).getShortcutsAndWidgets();
                    hotseat = this.mHotseat;
                    if (hotseat != null && hotseat.getLayout() != null) {
                        v23 = this.mHotseat.getLayout().getShortcutsAndWidgets();
                    }
                    arrayList = new ArrayList();
                    workspace = this.mWorkspace;
                    i6 = 0;
                    if (workspace != null) {
                        ArrayList<V2> allShortcutAndWidgetContainers = workspace.getAllShortcutAndWidgetContainers();
                        for (int i9 = 0; i9 < allShortcutAndWidgetContainers.size(); i9++) {
                            V2 v24 = allShortcutAndWidgetContainers.get(i9);
                            if (v24 != null && v24 != v22 && v24 != v23) {
                                arrayList.add(v24);
                            }
                        }
                    }
                    if (u4 != 0 && !arrayList.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList(64);
                        while (i6 < arrayList.size()) {
                            ((V2) arrayList.get(i6)).b(arrayList3);
                            i6++;
                        }
                        w3.M.P(i8, new RunnableC1644r1(this, i7, arrayList, 0), arrayList3, isUseLiquidGlass);
                        return;
                    }
                    if (u4 != 3) {
                        if (u4 != 2) {
                        }
                        S(i7, arrayList);
                    }
                    if (AbstractC2180b.q() && !arrayList.isEmpty()) {
                        arrayList2 = new ArrayList(64);
                        while (i6 < arrayList.size()) {
                            ((V2) arrayList.get(i6)).b(arrayList2);
                            i6++;
                        }
                        z5 = this.isDarkMode;
                        runnableC1644r1 = new RunnableC1644r1(this, i7, arrayList, 1);
                        if (AbstractC2180b.q() && !arrayList2.isEmpty()) {
                            w3.M.f24644i0.execute(new RunnableC1650t(arrayList2, i8, u4, z5, runnableC1644r1));
                            return;
                        }
                        w3.M.f24642h0.post(new w3.I(i8, runnableC1644r1, 0));
                        return;
                    }
                    S(i7, arrayList);
                }
            }
            v22 = null;
            hotseat = this.mHotseat;
            if (hotseat != null) {
                v23 = this.mHotseat.getLayout().getShortcutsAndWidgets();
            }
            arrayList = new ArrayList();
            workspace = this.mWorkspace;
            i6 = 0;
            if (workspace != null) {
            }
            if (u4 != 0) {
            }
            if (u4 != 3) {
            }
            if (AbstractC2180b.q()) {
                arrayList2 = new ArrayList(64);
                while (i6 < arrayList.size()) {
                }
                z5 = this.isDarkMode;
                runnableC1644r1 = new RunnableC1644r1(this, i7, arrayList, 1);
                if (AbstractC2180b.q()) {
                    w3.M.f24644i0.execute(new RunnableC1650t(arrayList2, i8, u4, z5, runnableC1644r1));
                    return;
                }
                w3.M.f24642h0.post(new w3.I(i8, runnableC1644r1, 0));
                return;
            }
            S(i7, arrayList);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void applyIconStyleToVisibleScreen() {
        try {
            boolean K5 = w3.M.K();
            Workspace workspace = this.mWorkspace;
            if (workspace != null) {
                if (K5) {
                    workspace.v1(false);
                }
                ArrayList<V2> allShortcutAndWidgetContainers = this.mWorkspace.getAllShortcutAndWidgetContainers();
                for (int i6 = 0; i6 < allShortcutAndWidgetContainers.size(); i6++) {
                    V2 v22 = allShortcutAndWidgetContainers.get(i6);
                    if (v22 != null) {
                        if (K5) {
                            ViewParent parent = v22.getParent();
                            if (parent instanceof CellLayout) {
                                ((CellLayout) parent).o(false);
                            }
                        }
                        v22.m();
                    }
                }
                Folder openFolder = this.mWorkspace.getOpenFolder();
                if (openFolder != null) {
                    openFolder.W();
                }
            }
            Hotseat hotseat = this.mHotseat;
            if (hotseat != null && hotseat.getLayout() != null) {
                if (K5) {
                    this.mHotseat.getLayout().o(false);
                }
                if (this.mHotseat.getLayout().getShortcutsAndWidgets() != null) {
                    this.mHotseat.getLayout().getShortcutsAndWidgets().m();
                }
            }
            AppSuggestionsWidget.T0();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void applyNavigationBarVisibility(boolean z5) {
        int i6;
        O.q0 q0Var;
        WindowInsets rootWindowInsets;
        int navigationBars;
        boolean isVisible;
        Window window = getWindow();
        if (window != null) {
            boolean z6 = this.isHideNavigation;
            if (Build.VERSION.SDK_INT >= 30) {
                View decorView = window.getDecorView();
                if (!z5 && this.mAppliedHideNavState == z6) {
                    if (z6) {
                        rootWindowInsets = decorView.getRootWindowInsets();
                        if (rootWindowInsets != null) {
                            navigationBars = WindowInsets.Type.navigationBars();
                            isVisible = rootWindowInsets.isVisible(navigationBars);
                            if (!isVisible) {
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                }
                f5.h hVar = new f5.h(decorView);
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 35) {
                    q0Var = new O.q0(window, hVar, 1);
                } else if (i7 >= 30) {
                    q0Var = new O.q0(window, hVar, 1);
                } else if (i7 >= 26) {
                    q0Var = new O.q0(window, hVar, 0);
                } else if (i7 >= 23) {
                    q0Var = new O.q0(window, hVar, 0);
                } else {
                    q0Var = new O.q0(window, hVar, 0);
                }
                q0Var.b0();
                if (this.isHideNavigation) {
                    q0Var.C();
                } else {
                    q0Var.d0();
                }
                this.mAppliedHideNavState = z6 ? 1 : 0;
                return;
            }
            View decorView2 = window.getDecorView();
            int systemUiVisibility = decorView2.getSystemUiVisibility();
            int i8 = systemUiVisibility | 1792;
            boolean z7 = this.isHideNavigation;
            if (z7) {
                i6 = systemUiVisibility | 5890;
            } else {
                i6 = i8 & (-4099);
            }
            if (!z5 && i6 == systemUiVisibility && this.mAppliedHideNavState == z6) {
                return;
            }
            if (z5 && z7 && i6 == systemUiVisibility) {
                decorView2.setSystemUiVisibility(i6 & (-3));
            }
            decorView2.setSystemUiVisibility(i6);
            this.mAppliedHideNavState = z6 ? 1 : 0;
        }
    }

    public final void b0(boolean z5) {
        boolean isWorkspaceLocked = isWorkspaceLocked();
        this.mWaitingForResult = z5;
        if (isWorkspaceLocked != isWorkspaceLocked()) {
            onWorkspaceLockedChanged();
        }
    }

    public void bindAddScreens(ArrayList<Long> arrayList) {
        Objects.toString(arrayList);
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            Workspace workspace = this.mWorkspace;
            long longValue = arrayList.get(i6).longValue();
            ArrayList arrayList2 = workspace.f17457I0;
            int indexOf = arrayList2.indexOf(-201L);
            if (indexOf < 0) {
                indexOf = arrayList2.indexOf(-302L);
            }
            if (indexOf < 0) {
                indexOf = arrayList2.size();
            }
            workspace.b1(indexOf, longValue);
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindAllApplications(ArrayList<C1558c> arrayList) {
        Objects.toString(arrayList);
        if (waitUntilResume(this.mBindAllApplicationsRunnable, true)) {
            this.mTmpAppsList = arrayList;
            return;
        }
        this.mPendingSearchApps = arrayList;
        SearchViewLayout searchViewLayout = this.mSearchView;
        if (searchViewLayout != null) {
            searchViewLayout.I(arrayList);
        }
        LauncherModel launcherModel = this.mModel;
        if (launcherModel != null) {
            launcherModel.b(this, arrayList);
        }
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.bindAllApplications(arrayList);
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindAppInfosRemoved(ArrayList<C1558c> arrayList) {
        com.luutinhit.launcher6.appslibrary.n nVar;
        com.luutinhit.launcher6.appslibrary.e eVar;
        Objects.toString(arrayList);
        if (!g0(new H1(this, arrayList, 2)) && (nVar = this.appsLibraryLayout) != null && arrayList != null && !arrayList.isEmpty()) {
            synchronized (nVar.f17740q) {
                nVar.f17740q.removeAll(arrayList);
            }
            if (nVar.f17739p.size() == 14) {
                int size = arrayList.size();
                boolean z5 = false;
                boolean z6 = false;
                int i6 = 0;
                while (i6 < size) {
                    C1558c c1558c = arrayList.get(i6);
                    i6++;
                    C1558c c1558c2 = c1558c;
                    if (c1558c2 != null) {
                        for (int i7 = 0; i7 < nVar.f17739p.size(); i7++) {
                            j3.b bVar = (j3.b) nVar.f17739p.get(i7);
                            if (bVar != null && bVar.f21893b.remove(c1558c2)) {
                                nVar.f17737n.g(i7);
                                z6 = true;
                            }
                        }
                    }
                }
                if (z6 && (eVar = nVar.f17728K) != null) {
                    ArrayList arrayList2 = nVar.f17739p;
                    Launcher launcher = nVar.f17734k;
                    if (launcher != null && launcher.isDarkMode) {
                        z5 = true;
                    }
                    eVar.i(arrayList2, z5, isUseLiquidGlass);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0155, code lost:
    
        if (r3 != false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0157, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02ec A[Catch: all -> 0x0318, TryCatch #1 {all -> 0x0318, blocks: (B:10:0x0025, B:12:0x002f, B:15:0x004c, B:17:0x005b, B:19:0x005f, B:21:0x0069, B:23:0x0075, B:25:0x007d, B:27:0x008d, B:29:0x009b, B:31:0x00a9, B:33:0x00b7, B:35:0x00c5, B:37:0x00d3, B:39:0x00e1, B:41:0x00ef, B:43:0x00fd, B:45:0x010b, B:47:0x0119, B:49:0x0127, B:51:0x0135, B:53:0x0143, B:61:0x0248, B:65:0x0250, B:69:0x0263, B:73:0x0269, B:75:0x0290, B:77:0x02a5, B:80:0x02ac, B:81:0x02b8, B:83:0x02be, B:85:0x02c2, B:86:0x02cd, B:90:0x02d4, B:95:0x02db, B:97:0x02e1, B:98:0x02e5, B:102:0x02ec, B:104:0x02e3, B:105:0x02fa, B:108:0x015e, B:110:0x0162, B:111:0x0168, B:113:0x016e, B:115:0x0172, B:117:0x017c, B:119:0x0188, B:121:0x0198, B:123:0x019c, B:125:0x01a0, B:127:0x01a4, B:129:0x01b3, B:131:0x01b7, B:133:0x01bf, B:135:0x01d0, B:137:0x01e1, B:138:0x01ea, B:140:0x0216, B:151:0x0226, B:152:0x0231, B:154:0x023b, B:156:0x023f), top: B:9:0x0025 }] */
    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void bindAppWidget(final C1557b2 c1557b2) {
        long j6;
        C1561c2 c1561c2;
        ComponentName componentName;
        String str;
        V1 v12;
        ComponentName componentName2;
        ComponentName componentName3;
        int i6;
        AppWidgetHostView b2;
        ComponentName componentName4;
        if (c1557b2 != null && !isDestroyed() && !isFinishing() && !g0(new RunnableC1672y1(9, this, c1557b2))) {
            try {
                T();
                boolean z5 = true;
                if (this.mIsSafeModeEnabled) {
                    R2 r22 = new R2(this, c1557b2, true);
                    r22.s(this.mIconCache);
                    c1557b2.f17838G = r22;
                    r22.updateAppWidget(null);
                    c1557b2.f17838G.setOnClickListener(this);
                    N(c1557b2, null, false);
                    this.mWorkspace.requestLayout();
                    return;
                }
                boolean f6 = c1557b2.f(2);
                boolean f7 = c1557b2.f(1);
                if (!c1557b2.g() && ((componentName4 = c1557b2.f17834C) == null || (getCustomAppWidget(componentName4.getClassName()) == null && getCustomAppWidget(c1557b2.f17834C.flattenToString()) == null && (c1557b2.f17834C.getPackageName() == null || ((!c1557b2.f17834C.getPackageName().equals(getPackageName()) && !c1557b2.f17834C.getPackageName().startsWith("com.luutinhit.")) || (!c1557b2.f17834C.getClassName().contains("DigitalClock") && !c1557b2.f17834C.getClassName().contains("AnalogClock") && !c1557b2.f17834C.getClassName().contains("Battery") && !c1557b2.f17834C.getClassName().contains("Weather") && !c1557b2.f17834C.getClassName().contains("Calendar") && !c1557b2.f17834C.getClassName().contains("Contact") && !c1557b2.f17834C.getClassName().contains("Photo") && !c1557b2.f17834C.getClassName().contains("Picture") && !c1557b2.f17834C.getClassName().contains("Music") && !c1557b2.f17834C.getClassName().contains("Notes") && !c1557b2.f17834C.getClassName().contains("Countdown") && !c1557b2.f17834C.getClassName().contains("WorldClock") && !c1557b2.f17834C.getClassName().contains("Launcher$"))))))) {
                    z5 = false;
                }
                if (z5) {
                    ComponentName componentName5 = c1557b2.f17834C;
                    if (componentName5 != null) {
                        str = componentName5.getClassName();
                    } else {
                        str = null;
                    }
                    S customAppWidget = getCustomAppWidget(str);
                    if (customAppWidget == null && (componentName3 = c1557b2.f17834C) != null) {
                        customAppWidget = getCustomAppWidget(componentName3.flattenToString());
                    }
                    if (customAppWidget == null) {
                        customAppWidget = getCustomAppWidget(DigitalClockWidget_2x2.class.getName());
                    }
                    if (customAppWidget != null) {
                        c1561c2 = new C1561c2(this, customAppWidget);
                        c1557b2.f17835D = 0;
                        if (!c1557b2.g() || c1557b2.f17833B != -100 || c1557b2.f18358l != 5 || ((componentName2 = c1557b2.f17834C) != null && !componentName2.getClassName().equals(((T) customAppWidget).f17353a))) {
                            int i7 = c1557b2.f17833B;
                            if (i7 > 0) {
                                j6 = 0;
                                if (c1557b2.f18357k > 0 && (PhotoWidget_2x2.class.getName().equals(((T) customAppWidget).f17353a) || PhotoWidget_4x2.class.getName().equals(((T) customAppWidget).f17353a))) {
                                    PhotoWidget.P0(this, i7, (int) c1557b2.f18357k);
                                }
                            } else {
                                j6 = 0;
                            }
                            c1557b2.f17833B = -100;
                            c1557b2.f18358l = 5;
                            c1557b2.f17834C = new ComponentName(this, ((T) customAppWidget).f17353a);
                            c1557b2.f18363q = ((T) customAppWidget).e;
                            c1557b2.f18364r = 2;
                            c1557b2.f18365s = ((T) customAppWidget).e;
                            c1557b2.f18366t = 2;
                            final int i8 = 0;
                            LauncherModel.A(new Runnable(this) { // from class: com.luutinhit.launcher6.t1

                                /* renamed from: l, reason: collision with root package name */
                                public final /* synthetic */ Launcher f19131l;

                                {
                                    this.f19131l = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1557b2 c1557b22 = c1557b2;
                                    Launcher launcher = this.f19131l;
                                    switch (i8) {
                                        case 0:
                                            String str2 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.G(launcher, c1557b22);
                                            return;
                                        case 1:
                                            String str3 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.f(launcher, c1557b22);
                                            return;
                                        case 2:
                                            String str4 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.f(launcher, c1557b22);
                                            return;
                                        case 3:
                                            String str5 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.G(launcher, c1557b22);
                                            return;
                                        default:
                                            String str6 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.G(launcher, c1557b22);
                                            return;
                                    }
                                }
                            });
                            if (i7 > 0 && (v12 = this.mAppWidgetHost) != null) {
                                try {
                                    v12.deleteAppWidgetId(i7);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        j6 = 0;
                    } else {
                        j6 = 0;
                        c1561c2 = null;
                    }
                } else {
                    j6 = 0;
                    if (f7) {
                        c1561c2 = this.mAppWidgetManager.b(c1557b2.f17834C, c1557b2.f18356A);
                    } else {
                        C1561c2 g = this.mAppWidgetManager.g(c1557b2.f17833B);
                        if (g == null && (componentName = c1557b2.f17834C) != null) {
                            g = this.mAppWidgetManager.b(componentName, c1557b2.f18356A);
                        }
                        c1561c2 = g;
                    }
                }
                int i9 = c1557b2.f17835D;
                if (!f6 && i9 != 0) {
                    if (c1561c2 == null) {
                        Objects.toString(c1557b2.f17834C);
                        final int i10 = 1;
                        LauncherModel.A(new Runnable(this) { // from class: com.luutinhit.launcher6.t1

                            /* renamed from: l, reason: collision with root package name */
                            public final /* synthetic */ Launcher f19131l;

                            {
                                this.f19131l = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1557b2 c1557b22 = c1557b2;
                                Launcher launcher = this.f19131l;
                                switch (i10) {
                                    case 0:
                                        String str2 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.G(launcher, c1557b22);
                                        return;
                                    case 1:
                                        String str3 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.f(launcher, c1557b22);
                                        return;
                                    case 2:
                                        String str4 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.f(launcher, c1557b22);
                                        return;
                                    case 3:
                                        String str5 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.G(launcher, c1557b22);
                                        return;
                                    default:
                                        String str6 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.G(launcher, c1557b22);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    int i11 = 4;
                    if (f7) {
                        if (this.mAppWidgetHost != null) {
                            B3.c cVar = new B3.c(this, c1561c2);
                            cVar.f18363q = c1557b2.f18363q;
                            cVar.f18364r = c1557b2.f18364r;
                            cVar.f18365s = c1557b2.f18365s;
                            cVar.f18366t = c1557b2.f18366t;
                            Bundle a6 = B3.i.a(this, cVar);
                            int allocateAppWidgetId = this.mAppWidgetHost.allocateAppWidgetId();
                            if (!this.mAppWidgetManager.a(allocateAppWidgetId, c1561c2, a6)) {
                                this.mAppWidgetHost.deleteAppWidgetId(allocateAppWidgetId);
                                Objects.toString(c1557b2.f17834C);
                                final int i12 = 2;
                                LauncherModel.A(new Runnable(this) { // from class: com.luutinhit.launcher6.t1

                                    /* renamed from: l, reason: collision with root package name */
                                    public final /* synthetic */ Launcher f19131l;

                                    {
                                        this.f19131l = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1557b2 c1557b22 = c1557b2;
                                        Launcher launcher = this.f19131l;
                                        switch (i12) {
                                            case 0:
                                                String str2 = Launcher.USER_HAS_MIGRATED;
                                                launcher.getClass();
                                                LauncherModel.G(launcher, c1557b22);
                                                return;
                                            case 1:
                                                String str3 = Launcher.USER_HAS_MIGRATED;
                                                launcher.getClass();
                                                LauncherModel.f(launcher, c1557b22);
                                                return;
                                            case 2:
                                                String str4 = Launcher.USER_HAS_MIGRATED;
                                                launcher.getClass();
                                                LauncherModel.f(launcher, c1557b22);
                                                return;
                                            case 3:
                                                String str5 = Launcher.USER_HAS_MIGRATED;
                                                launcher.getClass();
                                                LauncherModel.G(launcher, c1557b22);
                                                return;
                                            default:
                                                String str6 = Launcher.USER_HAS_MIGRATED;
                                                launcher.getClass();
                                                LauncherModel.G(launcher, c1557b22);
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                            c1557b2.f17833B = allocateAppWidgetId;
                            if (((AppWidgetProviderInfo) c1561c2).configure == null) {
                                i11 = 0;
                            }
                            c1557b2.f17835D = i11;
                            final int i13 = 3;
                            LauncherModel.A(new Runnable(this) { // from class: com.luutinhit.launcher6.t1

                                /* renamed from: l, reason: collision with root package name */
                                public final /* synthetic */ Launcher f19131l;

                                {
                                    this.f19131l = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1557b2 c1557b22 = c1557b2;
                                    Launcher launcher = this.f19131l;
                                    switch (i13) {
                                        case 0:
                                            String str2 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.G(launcher, c1557b22);
                                            return;
                                        case 1:
                                            String str3 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.f(launcher, c1557b22);
                                            return;
                                        case 2:
                                            String str4 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.f(launcher, c1557b22);
                                            return;
                                        case 3:
                                            String str5 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.G(launcher, c1557b22);
                                            return;
                                        default:
                                            String str6 = Launcher.USER_HAS_MIGRATED;
                                            launcher.getClass();
                                            LauncherModel.G(launcher, c1557b22);
                                            return;
                                    }
                                }
                            });
                        } else {
                            return;
                        }
                    } else if (c1557b2.f(4) && ((AppWidgetProviderInfo) c1561c2).configure == null) {
                        c1557b2.f17835D = 0;
                        final int i14 = 4;
                        LauncherModel.A(new Runnable(this) { // from class: com.luutinhit.launcher6.t1

                            /* renamed from: l, reason: collision with root package name */
                            public final /* synthetic */ Launcher f19131l;

                            {
                                this.f19131l = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1557b2 c1557b22 = c1557b2;
                                Launcher launcher = this.f19131l;
                                switch (i14) {
                                    case 0:
                                        String str2 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.G(launcher, c1557b22);
                                        return;
                                    case 1:
                                        String str3 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.f(launcher, c1557b22);
                                        return;
                                    case 2:
                                        String str4 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.f(launcher, c1557b22);
                                        return;
                                    case 3:
                                        String str5 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.G(launcher, c1557b22);
                                        return;
                                    default:
                                        String str6 = Launcher.USER_HAS_MIGRATED;
                                        launcher.getClass();
                                        LauncherModel.G(launcher, c1557b22);
                                        return;
                                }
                            }
                        });
                    }
                }
                if (c1557b2.f17835D == 0 && c1561c2 != null) {
                    V1 v13 = this.mAppWidgetHost;
                    if (v13 != null) {
                        if (z5) {
                            long j7 = c1557b2.f18357k;
                            if (j7 > j6) {
                                i6 = (int) j7;
                                b2 = v13.b(this, i6, c1561c2);
                                if (b2 == null) {
                                    c1557b2.f17838G = b2;
                                    c1557b2.f18365s = c1561c2.f17852n;
                                    c1557b2.f18366t = c1561c2.f17853o;
                                    N(c1557b2, c1561c2, false);
                                    return;
                                }
                                return;
                            }
                        }
                        i6 = c1557b2.f17833B;
                        b2 = v13.b(this, i6, c1561c2);
                        if (b2 == null) {
                        }
                    } else {
                        return;
                    }
                }
                R2 r23 = new R2(this, c1557b2, this.mIsSafeModeEnabled);
                r23.s(this.mIconCache);
                c1557b2.f17838G = r23;
                r23.updateAppWidget(null);
                c1557b2.f17838G.setOnClickListener(this);
                N(c1557b2, null, false);
                this.mWorkspace.requestLayout();
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindAppsAdded(ArrayList<Long> arrayList, ArrayList<AbstractC1584i1> arrayList2, ArrayList<AbstractC1584i1> arrayList3, ArrayList<C1558c> arrayList4) {
        com.luutinhit.launcher6.appslibrary.n nVar;
        Objects.toString(arrayList);
        Objects.toString(arrayList2);
        Objects.toString(arrayList3);
        Objects.toString(arrayList4);
        if (!g0(new R0.o((Object) this, (Object) arrayList, (Serializable) arrayList2, (Object) arrayList3, (Object) arrayList4, 5))) {
            if (arrayList != null) {
                bindAddScreens(arrayList);
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                bindItems(arrayList2, 0, arrayList2.size(), false);
            }
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                bindItems(arrayList3, 0, arrayList3.size(), true);
            }
            this.mWorkspace.o1(false, null, 0, false);
            if (arrayList4 != null && (nVar = this.appsLibraryLayout) != null) {
                nVar.H(arrayList4);
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindAppsUpdated(ArrayList<C1558c> arrayList) {
        com.luutinhit.launcher6.appslibrary.n nVar;
        Objects.toString(arrayList);
        if (!g0(new H1(this, arrayList, 0)) && (nVar = this.appsLibraryLayout) != null && arrayList != null && !arrayList.isEmpty()) {
            synchronized (nVar.f17740q) {
                try {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        C1558c c1558c = arrayList.get(i6);
                        i6++;
                        C1558c c1558c2 = c1558c;
                        if (c1558c2 != null && c1558c2.f17842E != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < nVar.f17740q.size()) {
                                    C1558c c1558c3 = (C1558c) nVar.f17740q.get(i7);
                                    if (c1558c3 != null && c1558c2.f17842E.equals(c1558c3.f17842E) && Objects.equals(c1558c2.f18356A, c1558c3.f18356A)) {
                                        nVar.f17740q.set(i7, c1558c2);
                                        break;
                                    }
                                    i7++;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            nVar.V();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindFolders(w3.Q q5) {
        Objects.toString(q5);
        if (g0(new RunnableC1672y1(8, this, q5))) {
            return;
        }
        sFolders = q5.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f1  */
    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void bindItems(ArrayList<AbstractC1584i1> arrayList, int i6, int i7, boolean z5) {
        boolean z6;
        int i8;
        long j6;
        long V02;
        char c6;
        View createShortcut;
        CellLayout W02;
        char c7;
        View e;
        com.luutinhit.launcher6.compat.q qVar;
        int i9;
        long j7;
        long j8;
        ViewOnClickListenerC1585i2 viewOnClickListenerC1585i2;
        int i10 = 2;
        int i11 = 1;
        Objects.toString(arrayList);
        if (g0(new E1(this, arrayList, i6, i7, z5))) {
            return;
        }
        WeakHashMap weakHashMap = S1.f17335a;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(S1.f17336b);
        ArrayList arrayList2 = new ArrayList();
        if (z5) {
            long currentTimeMillis = System.currentTimeMillis();
            C1563d0 c1563d0 = this.mDragController;
            if (c1563d0.f17973f) {
                j8 = System.currentTimeMillis();
            } else {
                j8 = c1563d0.f17989w;
            }
            if (currentTimeMillis - j8 > 5000 && ((viewOnClickListenerC1585i2 = this.mClings) == null || !viewOnClickListenerC1585i2.f18375m)) {
                z6 = true;
                Workspace workspace = this.mWorkspace;
                i8 = i6;
                long j9 = -1;
                while (i8 < i7) {
                    AbstractC1584i1 abstractC1584i1 = arrayList.get(i8);
                    if (abstractC1584i1.f18359m == -101 && this.mHotseat == null) {
                        i9 = i8;
                        j7 = j9;
                    } else {
                        int i12 = abstractC1584i1.f18358l;
                        if (i12 != 0 && i12 != i11) {
                            if (i12 == i10) {
                                c6 = 2;
                                createShortcut = FolderIcon.m0(this, (CellLayout) workspace.getChildAt(workspace.getCurrentPage()), (P0) abstractC1584i1, this.mIconCache);
                            } else {
                                throw new RuntimeException("Invalid Item Type");
                            }
                        } else {
                            c6 = 2;
                            W2 w22 = (W2) abstractC1584i1;
                            if (LauncherModel.f17129K != null && !LauncherModel.f17129K.isEmpty() && ((qVar = w22.f18356A) == null || qVar.equals(com.luutinhit.launcher6.compat.q.b()))) {
                                Objects.toString(LauncherModel.f17129K);
                                Intent intent = w22.f17428B;
                                if (intent != null && intent.getComponent() != null && LauncherModel.f17129K.contains(w22.f17428B.getComponent().flattenToString())) {
                                    i9 = i8;
                                    j7 = j9;
                                }
                            }
                            createShortcut = createShortcut(w22);
                            if (abstractC1584i1.f18359m == -100 && (W02 = this.mWorkspace.W0(abstractC1584i1.f18360n)) != null) {
                                int i13 = abstractC1584i1.f18361o;
                                int i14 = abstractC1584i1.f18362p;
                                c7 = 0;
                                if (i13 < W02.f16657p && i14 < W02.f16658q) {
                                    if (W02.f16664w[i13][i14] && (e = W02.f16637M.e(i13, i14)) != null) {
                                        Object tag = e.getTag();
                                        abstractC1584i1.toString();
                                        Objects.toString(tag);
                                        WeakReference weakReference = T1.f17362h;
                                    }
                                    j7 = j9;
                                    long j10 = abstractC1584i1.f18359m;
                                    long j11 = abstractC1584i1.f18360n;
                                    int i15 = abstractC1584i1.f18361o;
                                    int i16 = abstractC1584i1.f18362p;
                                    workspace.getClass();
                                    Objects.toString(createShortcut);
                                    int i17 = i8;
                                    View view = createShortcut;
                                    i9 = i17;
                                    workspace.x0(view, j10, j11, i15, i16, 1, 1, false, true);
                                    if (z6) {
                                        view.setAlpha(0.0f);
                                        view.setScaleX(0.0f);
                                        view.setScaleY(0.0f);
                                        Objects.toString(view);
                                        float[] fArr = new float[1];
                                        fArr[c7] = 1.0f;
                                        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("alpha", fArr);
                                        float[] fArr2 = new float[1];
                                        fArr2[c7] = 1.0f;
                                        PropertyValuesHolder ofFloat2 = PropertyValuesHolder.ofFloat("scaleX", fArr2);
                                        float[] fArr3 = new float[1];
                                        fArr3[c7] = 1.0f;
                                        PropertyValuesHolder ofFloat3 = PropertyValuesHolder.ofFloat("scaleY", fArr3);
                                        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[3];
                                        propertyValuesHolderArr[c7] = ofFloat;
                                        propertyValuesHolderArr[1] = ofFloat2;
                                        propertyValuesHolderArr[c6] = ofFloat3;
                                        ObjectAnimator c8 = S1.c(view, propertyValuesHolderArr);
                                        c8.setDuration(450L);
                                        c8.setStartDelay(i9 * 85);
                                        c8.setInterpolator(new OvershootInterpolator(BOUNCE_ANIMATION_TENSION));
                                        arrayList2.add(c8);
                                        j9 = abstractC1584i1.f18360n;
                                        i8 = i9 + 1;
                                        i10 = 2;
                                        i11 = 1;
                                    }
                                } else {
                                    throw new RuntimeException("Position exceeds the bound of this CellLayout");
                                }
                            }
                        }
                        c7 = 0;
                        j7 = j9;
                        long j102 = abstractC1584i1.f18359m;
                        long j112 = abstractC1584i1.f18360n;
                        int i152 = abstractC1584i1.f18361o;
                        int i162 = abstractC1584i1.f18362p;
                        workspace.getClass();
                        Objects.toString(createShortcut);
                        int i172 = i8;
                        View view2 = createShortcut;
                        i9 = i172;
                        workspace.x0(view2, j102, j112, i152, i162, 1, 1, false, true);
                        if (z6) {
                        }
                    }
                    j9 = j7;
                    i8 = i9 + 1;
                    i10 = 2;
                    i11 = 1;
                }
                j6 = j9;
                if (z6 && j6 > -1) {
                    Workspace workspace2 = this.mWorkspace;
                    V02 = workspace2.V0(workspace2.getNextPage());
                    int T02 = this.mWorkspace.T0(j6);
                    RunnableC1672y1 runnableC1672y1 = new RunnableC1672y1(animatorSet, arrayList2, 7, false);
                    if (j6 == V02) {
                        this.mWorkspace.postDelayed(new F1(this, T02, runnableC1672y1), 500L);
                    } else {
                        this.mWorkspace.postDelayed(runnableC1672y1, NEW_APPS_ANIMATION_DELAY);
                    }
                }
                workspace.requestLayout();
            }
        }
        z6 = false;
        Workspace workspace3 = this.mWorkspace;
        i8 = i6;
        long j92 = -1;
        while (i8 < i7) {
        }
        j6 = j92;
        if (z6) {
            Workspace workspace22 = this.mWorkspace;
            V02 = workspace22.V0(workspace22.getNextPage());
            int T022 = this.mWorkspace.T0(j6);
            RunnableC1672y1 runnableC1672y12 = new RunnableC1672y1(animatorSet, arrayList2, 7, false);
            if (j6 == V02) {
            }
        }
        workspace3.requestLayout();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindRestoreItemsChange(HashSet<AbstractC1584i1> hashSet) {
        Objects.toString(hashSet);
        if (g0(new RunnableC1672y1(10, this, hashSet))) {
            return;
        }
        Workspace workspace = this.mWorkspace;
        workspace.getClass();
        Objects.toString(hashSet);
        workspace.h1(true, new J0(5, hashSet));
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindScreens(ArrayList<Long> arrayList) {
        Objects.toString(arrayList);
        bindAddScreens(arrayList);
        if (arrayList.size() == 0) {
            this.mWorkspace.w0();
        }
        boolean hasCustomContentToLeft = hasCustomContentToLeft();
        boolean hasCustomContentToRight = hasCustomContentToRight();
        if (hasCustomContentToLeft) {
            this.mWorkspace.G0(0);
            populateLeftCustomContent();
        } else {
            this.leftPage = null;
        }
        if (hasCustomContentToRight) {
            this.mWorkspace.G0(1);
            populateRightCustomContent();
        } else {
            this.appsLibraryLayout = null;
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindShortcutsChanged(ArrayList<W2> arrayList, ArrayList<W2> arrayList2, com.luutinhit.launcher6.compat.q qVar) {
        Objects.toString(arrayList);
        Objects.toString(arrayList2);
        Objects.toString(qVar);
        if (!g0(new I1(this, arrayList, arrayList2, qVar, 0))) {
            if (!arrayList.isEmpty()) {
                Workspace workspace = this.mWorkspace;
                workspace.getClass();
                Objects.toString(arrayList);
                workspace.h1(true, new P2(workspace, new HashSet(arrayList), 1, false));
            }
            if (!arrayList2.isEmpty()) {
                HashSet hashSet = new HashSet();
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    W2 w22 = arrayList2.get(i6);
                    i6++;
                    hashSet.add(w22.g());
                }
                this.mWorkspace.p1(hashSet, qVar);
                this.mDragController.k(new HashSet(), hashSet);
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindShortcutsHidden(ArrayList<W2> arrayList, ArrayList<W2> arrayList2, com.luutinhit.launcher6.compat.q qVar) {
        boolean z5;
        Objects.toString(arrayList);
        Objects.toString(arrayList2);
        Objects.toString(qVar);
        if (!g0(new I1(this, arrayList, arrayList2, qVar, 1))) {
            if (!arrayList2.isEmpty()) {
                HashSet hashSet = new HashSet();
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    W2 w22 = arrayList2.get(i6);
                    i6++;
                    W2 w23 = w22;
                    Objects.toString(w23);
                    hashSet.add(w23.g());
                    LauncherModel.f(this, w23);
                }
                this.mWorkspace.p1(hashSet, qVar);
                this.mDragController.k(new HashSet(), hashSet);
                if (this.autoRearrange) {
                    rearrangeApps(false);
                }
            }
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    int i8 = i7 + 1;
                    W2 w24 = arrayList.get(i7);
                    int[] iArr = new int[2];
                    Workspace workspace = getWorkspace();
                    ArrayList<Long> screenOrder = workspace.getScreenOrder();
                    int currentPage = workspace.getCurrentPage();
                    long longValue = screenOrder.get(currentPage).longValue();
                    CellLayout cellLayout = (CellLayout) workspace.getChildAt(currentPage);
                    if (!Workspace.c1(longValue) && cellLayout != null && cellLayout.p(w24.f18363q, w24.f18364r, iArr)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int lastNormalPageIndex = workspace.getLastNormalPageIndex();
                    screenOrder.size();
                    for (int firstNormalPageIndex = workspace.getFirstNormalPageIndex(); !z5 && firstNormalPageIndex <= lastNormalPageIndex && firstNormalPageIndex < screenOrder.size(); firstNormalPageIndex++) {
                        longValue = screenOrder.get(firstNormalPageIndex).longValue();
                        CellLayout cellLayout2 = (CellLayout) workspace.getChildAt(firstNormalPageIndex);
                        if (cellLayout2 != null && cellLayout2.p(w24.f18363q, w24.f18364r, iArr)) {
                            z5 = true;
                        }
                        z5 = false;
                    }
                    if (longValue == -201) {
                        longValue = workspace.F0();
                        z5 = workspace.W0(longValue).p(w24.f18363q, w24.f18364r, iArr);
                    }
                    if (!z5) {
                        workspace.w0();
                        longValue = workspace.F0();
                        workspace.W0(longValue).p(w24.f18363q, w24.f18364r, iArr);
                    }
                    LauncherModel.d(this, w24, -100L, longValue, iArr[0], iArr[1]);
                    ArrayList<AbstractC1584i1> arrayList3 = new ArrayList<>();
                    arrayList3.add(w24);
                    bindItems(arrayList3, 0, arrayList3.size(), true);
                    i7 = i8;
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindWidgetsModel(C2119h c2119h) {
        if (waitUntilResume(this.mBindWidgetModelRunnable, true)) {
            this.mWidgetsModel = c2119h;
            return;
        }
        if (c2119h != null) {
            WidgetsContainerView widgetsContainerView = this.mWidgetsView;
            if (widgetsContainerView != null) {
                widgetsContainerView.v(c2119h);
                this.mWidgetsModel = null;
            } else {
                this.mWidgetsModel = c2119h;
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindWidgetsRestored(ArrayList<C1557b2> arrayList) {
        AppWidgetProviderInfo appWidgetProviderInfo;
        Objects.toString(arrayList);
        if (!g0(new H1(this, arrayList, 1))) {
            Workspace workspace = this.mWorkspace;
            workspace.getClass();
            if (!arrayList.isEmpty()) {
                Launcher launcher = workspace.f17487b1;
                p3 p3Var = new p3(workspace, arrayList, launcher.getAppWidgetHost());
                int i6 = 0;
                C1557b2 c1557b2 = arrayList.get(0);
                if (c1557b2.f(1)) {
                    appWidgetProviderInfo = com.luutinhit.launcher6.compat.c.f(launcher).b(c1557b2.f17834C, c1557b2.f18356A);
                } else {
                    com.luutinhit.launcher6.compat.c f6 = com.luutinhit.launcher6.compat.c.f(launcher);
                    int i7 = c1557b2.f17833B;
                    f6.getClass();
                    try {
                        appWidgetProviderInfo = f6.f17861a.getAppWidgetInfo(i7);
                    } catch (Exception e) {
                        e.printStackTrace();
                        appWidgetProviderInfo = null;
                    }
                }
                if (appWidgetProviderInfo != null) {
                    p3Var.run();
                    return;
                }
                int size = arrayList.size();
                while (i6 < size) {
                    C1557b2 c1557b22 = arrayList.get(i6);
                    i6++;
                    C1557b2 c1557b23 = c1557b22;
                    AppWidgetHostView appWidgetHostView = c1557b23.f17838G;
                    if (appWidgetHostView instanceof R2) {
                        c1557b23.f17836E = 100;
                        ((R2) appWidgetHostView).r();
                    }
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void bindWorkspaceComponentsRemoved(HashSet<String> hashSet, HashSet<ComponentName> hashSet2, com.luutinhit.launcher6.compat.q qVar) {
        Objects.toString(hashSet);
        Objects.toString(hashSet2);
        Objects.toString(qVar);
        if (g0(new F1.c(this, hashSet, hashSet2, qVar, 8, false))) {
            return;
        }
        if (!hashSet.isEmpty()) {
            this.mWorkspace.q1(hashSet, qVar);
        }
        if (!hashSet2.isEmpty()) {
            this.mWorkspace.p1(hashSet2, qVar);
        }
        this.mDragController.k(hashSet, hashSet2);
    }

    public final void c0(Q1 q12) {
        Objects.toString(q12);
        Q1 q13 = this.mState;
        if (q13 == Q1.f17308l || q13 == Q1.f17310n || q13 == Q1.f17312p) {
            Q1 q14 = Q1.f17309m;
            Q1 q15 = Q1.f17311o;
            if (q12 != q14 && q12 != q15) {
                return;
            }
            if (q12 == q15) {
                D2 d22 = this.mStateTransitionAnimation;
                t3 state = this.mWorkspace.getState();
                d22.getClass();
                Objects.toString(state);
                d22.f16679a.openWidgetView(true, true);
            }
            this.mState = q12;
            this.mUserPresent = false;
            updateAutoAdvanceState();
            closeFolder();
            getWindow().getDecorView().sendAccessibilityEvent(32);
        }
    }

    public void cancelShakingAnimation() {
        if (this.mIsShaking) {
            int i6 = 0;
            this.mIsShaking = false;
            f0(!this.mPaused);
            if (isOpeningEditMenu() || this.showingEditMenu) {
                closeEditMenuImmediate();
            }
            if (this.mWorkspace != null) {
                this.mAddWidgets.setVisibility(8);
                this.mAddWidgetsDone.setVisibility(8);
                if (this.mWorkspace.getOpenFolder() != null) {
                    this.mWorkspace.getOpenFolder().J();
                }
                ArrayList<V2> allShortcutAndWidgetContainers = this.mWorkspace.getAllShortcutAndWidgetContainers();
                int size = allShortcutAndWidgetContainers.size();
                while (i6 < size) {
                    V2 v22 = allShortcutAndWidgetContainers.get(i6);
                    i6++;
                    v22.a();
                }
                this.mWorkspace.postOnAnimationDelayed(new RunnableC1625m1(this, 1), 568L);
                PageIndicatorSpotlight pageIndicator = this.mWorkspace.getPageIndicator();
                RunnableC1668x1 runnableC1668x1 = pageIndicator.f17292d1;
                pageIndicator.removeCallbacks(runnableC1668x1);
                pageIndicator.postOnAnimationDelayed(runnableC1668x1, 1369L);
            }
        }
    }

    public void changeWallpaperVisiblity(boolean z5) {
        int i6;
        if (z5) {
            i6 = 1048576;
        } else {
            i6 = 0;
        }
        if (i6 != (getWindow().getAttributes().flags & 1048576)) {
            getWindow().setFlags(i6, 1048576);
        }
    }

    public void clearBadgeCount() {
        LauncherModel launcherModel = this.mModel;
        if (launcherModel != null) {
            launcherModel.getClass();
            ArrayList arrayList = LauncherModel.f17125G;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
                if (abstractC1584i1 instanceof W2) {
                    abstractC1584i1.f18369w = 0;
                } else if (abstractC1584i1 instanceof P0) {
                    P0 p02 = (P0) abstractC1584i1;
                    ArrayList arrayList2 = p02.f17265B;
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList2.get(i7);
                        i7++;
                        ((W2) obj2).f18369w = 0;
                    }
                    p02.f18369w = 0;
                }
            }
        }
    }

    public void closeCustomizeColorAppStyle() {
        SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.mCustomizeColorApp;
        if (slidingUpCustomizeColorIconStyle != null && slidingUpCustomizeColorIconStyle.getVisibility() == 0) {
            slidingUpCustomizeColorIconStyle.postOnAnimation(new RunnableC1641q1(this, slidingUpCustomizeColorIconStyle, 1));
        }
    }

    public void closeEditMenu() {
        if (!this.showingEditMenu) {
            n3.j jVar = this.mEditMenu;
            if (jVar != null) {
                if (!jVar.f23161P0 && jVar.getParent() == null) {
                    return;
                }
            } else {
                return;
            }
        }
        this.showingEditMenu = false;
        n3.j jVar2 = this.mEditMenu;
        if (jVar2 != null) {
            jVar2.r0();
        }
    }

    public void closeEditMenuImmediate() {
        this.showingEditMenu = false;
        n3.j jVar = this.mEditMenu;
        if (jVar != null) {
            if (jVar.f23161P0 || jVar.getParent() != null) {
                n3.j jVar2 = this.mEditMenu;
                jVar2.getClass();
                try {
                    jVar2.removeCallbacks(jVar2.f23191i1);
                    jVar2.o0();
                    n3.i iVar = jVar2.f23187d2;
                    if (iVar != null) {
                        iVar.onCloseEditMenu();
                    }
                    jVar2.q0();
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
    }

    public void closeFloatingMenu() {
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.mFloatingMenu;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e != null) {
            if (this.showingFloatingMenu || sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24153P0) {
                this.showingFloatingMenu = false;
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.m0();
            }
        }
    }

    public void closeFloatingMenuImmediate() {
        FrameLayout frameLayout;
        this.showingFloatingMenu = false;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.mFloatingMenu;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e != null && (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24153P0 || sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getParent() != null)) {
            SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = this.mFloatingMenu;
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.getClass();
            try {
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.removeCallbacks(sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24181v1);
                InterfaceC2134d interfaceC2134d = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24184z1;
                if (interfaceC2134d != null && (frameLayout = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24156S0) != null) {
                    interfaceC2134d.onCloseFloatingMenu(frameLayout);
                }
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.l0();
                return;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        BlurScreenLayout blurScreenLayout = this.mFloatingBackgroundView;
        if (blurScreenLayout != null) {
            if (blurScreenLayout.t() || this.mFloatingBackgroundView.getParent() != null) {
                this.mFloatingBackgroundView.r(0, true);
            }
        }
    }

    public void closeFolder() {
        closeFolder(true);
    }

    public void closeSystemDialogs() {
        getWindow().closeAllPanels();
        closeWidgetConfigOverlay(false);
        b0(false);
    }

    public boolean closeWidgetConfigOverlay(boolean z5) {
        D3.s sVar = this.mDigitalClockConfigOverlay;
        if (sVar != null && sVar.getParent() != null) {
            if (z5) {
                this.mDigitalClockConfigOverlay.g();
                return true;
            }
            this.mDigitalClockConfigOverlay.f();
            return true;
        }
        return false;
    }

    public void closeWidgetView(boolean z5) {
        WidgetsContainerView widgetsContainerView;
        if (isWidgetsViewVisible() && (widgetsContainerView = this.mWidgetsView) != null) {
            widgetsContainerView.postOnAnimation(new RunnableC1629n1(this, z5, 0));
        }
        this.mState = Q1.f17308l;
        getWorkspace().setState(t3.f19136l);
    }

    public void closeWidgetViewWithAnimation() {
        WidgetsContainerView widgetsContainerView = this.mWidgetsView;
        if (widgetsContainerView != null) {
            widgetsContainerView.setPanelState(A3.e.f100l);
        }
    }

    public void completeAddAppWidget(int i6, long j6, long j7, AppWidgetHostView appWidgetHostView, C1561c2 c1561c2) {
        C1561c2 c1561c22;
        boolean z5;
        int i7;
        ComponentName componentName;
        Q2 q22 = this.mPendingAddInfo;
        if (c1561c2 == null) {
            c1561c22 = this.mAppWidgetManager.g(i6);
        } else {
            c1561c22 = c1561c2;
        }
        if (c1561c22 != null && (c1561c22.f17849k || (((AppWidgetProviderInfo) c1561c22).provider != null && ((getPackageName().equals(((AppWidgetProviderInfo) c1561c22).provider.getPackageName()) || ((AppWidgetProviderInfo) c1561c22).provider.getPackageName().startsWith("com.luutinhit.")) && getCustomAppWidget(((AppWidgetProviderInfo) c1561c22).provider.getClassName()) != null)))) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            if (c1561c22 != null) {
                c1561c22.f17849k = true;
            }
            i7 = -100;
        } else {
            i7 = i6;
        }
        if (c1561c22 != null) {
            componentName = ((AppWidgetProviderInfo) c1561c22).provider;
        } else {
            componentName = null;
        }
        C1557b2 c1557b2 = new C1557b2(i7, componentName);
        c1557b2.f18363q = q22.f18363q;
        c1557b2.f18364r = q22.f18364r;
        c1557b2.f18365s = q22.f18365s;
        c1557b2.f18366t = q22.f18366t;
        c1557b2.f18356A = this.mAppWidgetManager.h(c1561c22);
        LauncherModel.c(this, c1557b2, j6, j7, q22.f18361o, q22.f18362p);
        if (!this.mRestoring) {
            if (appWidgetHostView == null) {
                if (z5) {
                    long j8 = c1557b2.f18357k;
                    if (j8 > 0) {
                        i7 = (int) j8;
                    }
                }
                c1557b2.f17838G = this.mAppWidgetHost.b(this, i7, c1561c22);
            } else {
                c1557b2.f17838G = appWidgetHostView;
            }
            c1557b2.f17838G.setVisibility(0);
            N(c1557b2, c1561c22, isWorkspaceLocked());
        }
        Z();
    }

    public void completeTwoStageWidgetDrop(int i6, int i7) {
        M1 m1;
        AppWidgetHostView appWidgetHostView;
        int i8;
        CellLayout W02 = this.mWorkspace.W0(this.mPendingAddInfo.f18360n);
        if (W02 != null && i6 == -1) {
            AppWidgetHostView b2 = this.mAppWidgetHost.b(this, i7, this.mPendingAddWidgetInfo);
            appWidgetHostView = b2;
            m1 = new M1(i7, i6, b2, this);
            i8 = 3;
        } else if (W02 != null && i6 != 0) {
            m1 = null;
            appWidgetHostView = null;
            i8 = 0;
        } else {
            this.mAppWidgetHost.deleteAppWidgetId(i7);
            m1 = null;
            appWidgetHostView = null;
            i8 = 4;
        }
        if (W02 != null && this.mDragLayer.getAnimatedView() != null) {
            this.mWorkspace.z0(this.mPendingAddInfo, W02, (C1632o0) this.mDragLayer.getAnimatedView(), m1, i8, appWidgetHostView);
        } else if (m1 != null) {
            m1.run();
        }
    }

    @TargetApi(C0898l7.zzm)
    public AbstractC1584i1 createAppDragInfo(Intent intent) {
        UserHandle userHandle;
        Objects.toString(intent);
        return createAppDragInfo(intent, (!f3.f18258k || (userHandle = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER")) == null) ? null : com.luutinhit.launcher6.compat.q.a(userHandle));
    }

    public FastBitmapDrawable createIconDrawable(Bitmap bitmap) {
        Objects.toString(bitmap);
        FastBitmapDrawable fastBitmapDrawable = new FastBitmapDrawable(this, bitmap);
        fastBitmapDrawable.setFilterBitmap(true);
        resizeIconDrawable(fastBitmapDrawable);
        return fastBitmapDrawable;
    }

    public View createShortcut(W2 w22) {
        Objects.toString(w22);
        Workspace workspace = this.mWorkspace;
        return createShortcut((ViewGroup) workspace.getChildAt(workspace.getCurrentPage()), w22);
    }

    public AbstractC1584i1 createShortcutDragInfo(Intent intent, CharSequence charSequence, Bitmap bitmap) {
        Objects.toString(intent);
        Objects.toString(charSequence);
        Objects.toString(bitmap);
        com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
        W2 w22 = new W2();
        w22.f17428B = intent;
        w22.f18371y = f3.J(charSequence);
        w22.f18372z = charSequence;
        w22.f17433G = bitmap;
        w22.f18356A = b2;
        return w22;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01df A[Catch: RuntimeException -> 0x01ee, TryCatch #5 {RuntimeException -> 0x01ee, blocks: (B:51:0x01d6, B:53:0x01df, B:55:0x01e9, B:58:0x01f5, B:60:0x01ff, B:62:0x0205, B:64:0x0212), top: B:50:0x01d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ff A[Catch: RuntimeException -> 0x01ee, TryCatch #5 {RuntimeException -> 0x01ee, blocks: (B:51:0x01d6, B:53:0x01df, B:55:0x01e9, B:58:0x01f5, B:60:0x01ff, B:62:0x0205, B:64:0x0212), top: B:50:0x01d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0(View view, Intent intent, Object obj) {
        boolean z5;
        com.luutinhit.launcher6.compat.q qVar;
        boolean z6;
        boolean z7;
        boolean z8;
        ActivityOptions activityOptions;
        ActivityOptions activityOptions2;
        Bundle bundle;
        Bundle bundle2;
        View view2;
        Bitmap bitmap;
        D2 d22;
        Folder openFolder;
        FolderIcon folderIcon;
        View iconView;
        List b2;
        ComponentName b6;
        com.luutinhit.launcher6.compat.q qVar2;
        List b7;
        UserHandle userHandle;
        Objects.toString(view);
        Objects.toString(intent);
        Objects.toString(obj);
        intent.addFlags(268435456);
        if (view != null && this.isOpenCloseAnim && !intent.hasExtra(INTENT_EXTRA_IGNORE_LAUNCH_ANIMATION)) {
            z5 = true;
        } else {
            z5 = false;
        }
        com.luutinhit.launcher6.compat.j c6 = com.luutinhit.launcher6.compat.j.c(this);
        com.luutinhit.launcher6.compat.r e = com.luutinhit.launcher6.compat.r.e(this);
        if (intent.hasExtra("profile")) {
            long longExtra = intent.getLongExtra("profile", -1L);
            if (longExtra >= 0) {
                qVar = e.h(longExtra);
                if (qVar == null && (obj instanceof AbstractC1584i1)) {
                    qVar = ((AbstractC1584i1) obj).f18356A;
                }
                if (qVar == null && f3.f18258k && (userHandle = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER")) != null) {
                    qVar = com.luutinhit.launcher6.compat.q.a(userHandle);
                }
                if (qVar == null && !qVar.equals(com.luutinhit.launcher6.compat.q.b())) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                z7 = obj instanceof W2;
                if (!z7 && ((W2) obj).f18358l == 1) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (!z5) {
                    try {
                        if (view instanceof BubbleTextView) {
                            BubbleTextView bubbleTextView = (BubbleTextView) view;
                            CustomIconView iconView2 = bubbleTextView.getIconView();
                            if (iconView2 != null) {
                                view2 = iconView2;
                            } else {
                                view2 = view;
                            }
                            bitmap = bubbleTextView.getBitmapIcon();
                            if (z6 && f3.f18254f && this.mStateTransitionAnimation != null && (iconView2 != null || bitmap != null)) {
                                if (view != null) {
                                    ViewParent parent = view.getParent();
                                    while (true) {
                                        if (parent == null) {
                                            break;
                                        }
                                        if (parent instanceof FolderPagedView) {
                                            Workspace workspace = this.mWorkspace;
                                            if (workspace != null && (openFolder = workspace.getOpenFolder()) != null && (folderIcon = openFolder.f16874t) != null) {
                                                iconView = folderIcon.getIconView();
                                            }
                                        } else {
                                            parent = parent.getParent();
                                        }
                                    }
                                    this.mStateTransitionAnimation.q(view2, bitmap, intent.getComponent(), iconView);
                                }
                                iconView = null;
                                this.mStateTransitionAnimation.q(view2, bitmap, intent.getComponent(), iconView);
                            }
                        } else {
                            view2 = view;
                            bitmap = null;
                        }
                    } catch (Throwable unused) {
                        activityOptions = null;
                    }
                    if (z6 && !z8) {
                        D2 d23 = this.mStateTransitionAnimation;
                        if (d23 != null) {
                            activityOptions = d23.b(view2, bitmap);
                        } else {
                            activityOptions = null;
                        }
                        if (activityOptions == null) {
                            try {
                                activityOptions2 = ActivityOptions.makeScaleUpAnimation(view, 0, 0, Math.max(1, view.getMeasuredWidth()), Math.max(1, view.getMeasuredHeight()));
                                try {
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        activityOptions2.setSplashScreenStyle(1);
                                    }
                                } catch (Throwable unused2) {
                                    activityOptions = activityOptions2;
                                }
                            } catch (Throwable unused3) {
                            }
                        }
                        activityOptions2 = activityOptions;
                    } else {
                        if (!z6 && (d22 = this.mStateTransitionAnimation) != null) {
                            d22.c();
                            d22.d();
                        }
                        activityOptions2 = (!f3.f18255h || view2.getWidth() <= 0 || view2.getHeight() <= 0) ? null : ActivityOptions.makeClipRevealAnimation(view2, 0, 0, view2.getWidth(), view2.getHeight());
                    }
                    if (activityOptions2 != null) {
                        bundle = activityOptions2.toBundle();
                    } else {
                        bundle = null;
                    }
                    bundle2 = bundle;
                } else {
                    D2 d24 = this.mStateTransitionAnimation;
                    if (d24 != null) {
                        d24.c();
                        d24.d();
                    }
                    bundle2 = null;
                }
                if (!z6) {
                    try {
                        startActivity(intent, bundle2);
                        return;
                    } catch (ActivityNotFoundException e4) {
                        ComponentName component = intent.getComponent();
                        if (!z8 && component != null && (((obj instanceof C1558c) || (z7 && ((W2) obj).f18358l == 0)) && (b2 = c6.b(component.getPackageName(), com.luutinhit.launcher6.compat.q.b())) != null && !b2.isEmpty() && (b6 = ((com.luutinhit.launcher6.compat.f) b2.get(0)).b()) != null && !b6.equals(component))) {
                            startActivity(new Intent(intent).setComponent(b6), null);
                            return;
                        }
                        throw e4;
                    } catch (RuntimeException e6) {
                        if (bundle2 != null) {
                            e6.getMessage();
                            startActivity(intent, null);
                            return;
                        }
                        throw e6;
                    }
                }
                ComponentName component2 = intent.getComponent();
                if (component2 == null) {
                    startActivity(intent, null);
                    return;
                }
                try {
                    c6.i(component2, qVar, intent.getSourceBounds(), bundle2);
                    return;
                } catch (RuntimeException e7) {
                    e = e7;
                    if (bundle2 != null) {
                        try {
                            c6.i(component2, qVar, intent.getSourceBounds(), null);
                            return;
                        } catch (RuntimeException e8) {
                            e = e8;
                            RuntimeException runtimeException = e;
                            e.a();
                            if (intent.hasExtra("profile")) {
                            }
                            qVar2 = null;
                            if (qVar2 != null) {
                            }
                            b7 = c6.b(component2.getPackageName(), qVar);
                            if (b7 != null) {
                            }
                        }
                    }
                    RuntimeException runtimeException2 = e;
                    try {
                        e.a();
                        if (intent.hasExtra("profile")) {
                            long longExtra2 = intent.getLongExtra("profile", -1L);
                            if (longExtra2 >= 0) {
                                qVar2 = e.h(longExtra2);
                                if (qVar2 != null) {
                                    qVar = qVar2;
                                }
                                b7 = c6.b(component2.getPackageName(), qVar);
                                if (b7 != null) {
                                    if (!b7.isEmpty()) {
                                        ComponentName b8 = ((com.luutinhit.launcher6.compat.f) b7.get(0)).b();
                                        if (b8 != null) {
                                            c6.i(b8, qVar, intent.getSourceBounds(), null);
                                            return;
                                        }
                                        throw runtimeException2;
                                    }
                                    throw runtimeException2;
                                }
                                throw runtimeException2;
                            }
                        }
                        qVar2 = null;
                        if (qVar2 != null) {
                        }
                        b7 = c6.b(component2.getPackageName(), qVar);
                        if (b7 != null) {
                        }
                    } catch (RuntimeException e9) {
                        e9.getMessage();
                        throw runtimeException2;
                    }
                }
            }
        }
        qVar = null;
        if (qVar == null) {
            qVar = ((AbstractC1584i1) obj).f18356A;
        }
        if (qVar == null) {
            qVar = com.luutinhit.launcher6.compat.q.a(userHandle);
        }
        if (qVar == null) {
        }
        z6 = true;
        z7 = obj instanceof W2;
        if (!z7) {
        }
        z8 = false;
        if (!z5) {
        }
        if (!z6) {
        }
    }

    public void dismissIntroScreen() {
        SharedPreferences.Editor edit = this.mSharedPrefs.edit();
        edit.putBoolean(INTRO_SCREEN_DISMISSED, true);
        edit.apply();
        if (showFirstRunActivity()) {
            this.mWorkspace.postDelayed(new RunnableC1664w1(this, 5), 1000L);
        } else {
            this.mDragLayer.dismissOverlayView();
            showFirstRunClings();
        }
        changeWallpaperVisiblity(true);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 3) {
                if (keyCode == 25) {
                    Rect rect = f3.f18250a;
                    if (Log.isLoggable(DUMP_STATE_PROPERTY, 2)) {
                        dumpState();
                    }
                }
            }
            return true;
        }
        if (keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 3) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        Objects.toString(accessibilityEvent);
        boolean dispatchPopulateAccessibilityEvent = super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        List<CharSequence> text = accessibilityEvent.getText();
        text.clear();
        Q1 q12 = this.mState;
        if (q12 == Q1.f17309m) {
            text.add(getString(R.string.all_apps_button_label));
            return dispatchPopulateAccessibilityEvent;
        }
        if (q12 == Q1.f17311o) {
            text.add(getString(R.string.widget_button_text));
            return dispatchPopulateAccessibilityEvent;
        }
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            text.add(workspace.getCurrentPageDescription());
            return dispatchPopulateAccessibilityEvent;
        }
        text.add(getString(R.string.all_apps_home_button_label));
        return dispatchPopulateAccessibilityEvent;
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Objects.toString(fileDescriptor);
        Objects.toString(printWriter);
        super.dump(str, fileDescriptor, printWriter, strArr);
        synchronized (sDumpLogs) {
            try {
                printWriter.println(" ");
                printWriter.println("Debug logs: ");
                int i6 = 0;
                while (true) {
                    ArrayList<String> arrayList = sDumpLogs;
                    if (i6 < arrayList.size()) {
                        printWriter.println("  " + arrayList.get(i6));
                        i6++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void dumpState() {
        toString();
        Objects.toString(this.mSavedState);
        sFolders.size();
        LauncherModel launcherModel = this.mModel;
        Objects.toString(launcherModel.f17141u);
        C1558c.f((ArrayList) launcherModel.f17142v.f429l);
        C1558c.f((ArrayList) launcherModel.f17142v.f430m);
        C1558c.f((ArrayList) launcherModel.f17142v.f431n);
        C1558c.f((ArrayList) launcherModel.f17142v.f432o);
        RunnableC1645r2 runnableC1645r2 = launcherModel.f17135o;
        if (runnableC1645r2 != null) {
            synchronized (LauncherModel.f17123E) {
                Objects.toString(runnableC1645r2.f19099k);
                LauncherModel.f17125G.size();
            }
        }
    }

    public SlidingUpCustomizeColorIconStyle ensureCustomizeColorApp() {
        if (this.mCustomizeColorApp == null) {
            ViewStub viewStub = (ViewStub) findViewById(R.id.stub_customize_color_icon_style);
            if (viewStub != null) {
                View inflate = viewStub.inflate();
                if (inflate instanceof SlidingUpCustomizeColorIconStyle) {
                    this.mCustomizeColorApp = (SlidingUpCustomizeColorIconStyle) inflate;
                }
            } else {
                this.mCustomizeColorApp = (SlidingUpCustomizeColorIconStyle) findViewById(R.id.customize_color_icon_style);
            }
            SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.mCustomizeColorApp;
            if (slidingUpCustomizeColorIconStyle != null) {
                slidingUpCustomizeColorIconStyle.setVisibility(4);
            }
        }
        return this.mCustomizeColorApp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$OnLongClickListener, java.lang.Object] */
    public ViewGroup ensureOverviewPanel() {
        if (this.mOverviewPanel == null) {
            ViewStub viewStub = (ViewStub) findViewById(R.id.stub_overview_panel);
            if (viewStub != null) {
                View inflate = viewStub.inflate();
                if (inflate instanceof ViewGroup) {
                    this.mOverviewPanel = (ViewGroup) inflate;
                }
            } else {
                this.mOverviewPanel = (ViewGroup) findViewById(R.id.overview_panel);
            }
            ViewGroup viewGroup = this.mOverviewPanel;
            if (viewGroup != null) {
                ?? obj = new Object();
                View findViewById = viewGroup.findViewById(R.id.wallpaper_button);
                if (findViewById != 0) {
                    findViewById.setOnClickListener(new ViewOnClickListenerC1637p1(this, 0));
                    findViewById.setOnLongClickListener(obj);
                    findViewById.setOnTouchListener(getHapticFeedbackTouchListener());
                }
                View findViewById2 = this.mOverviewPanel.findViewById(R.id.widget_button);
                this.mWidgetsButton = findViewById2;
                if (findViewById2 != null) {
                    findViewById2.setOnClickListener(new ViewOnClickListenerC1637p1(this, 1));
                    this.mWidgetsButton.setOnLongClickListener(obj);
                    this.mWidgetsButton.setOnTouchListener(getHapticFeedbackTouchListener());
                }
                View findViewById3 = this.mOverviewPanel.findViewById(R.id.settings_button);
                if (findViewById3 != 0) {
                    if (hasSettings()) {
                        findViewById3.setOnClickListener(new ViewOnClickListenerC1637p1(this, 2));
                        findViewById3.setOnLongClickListener(obj);
                        findViewById3.setOnTouchListener(getHapticFeedbackTouchListener());
                    } else {
                        findViewById3.setVisibility(8);
                    }
                }
                C1555b0 c1555b0 = this.mDeviceProfile;
                if (c1555b0 != null) {
                    c1555b0.k(this);
                }
                this.mOverviewPanel.setAlpha(0.0f);
            }
        }
        return this.mOverviewPanel;
    }

    public SearchViewLayout ensureSearchView() {
        LauncherModel launcherModel;
        ArrayList arrayList;
        if (this.mSearchView == null) {
            ViewStub viewStub = (ViewStub) findViewById(R.id.stub_search_view);
            if (viewStub != null) {
                View inflate = viewStub.inflate();
                if (inflate instanceof SearchViewLayout) {
                    this.mSearchView = (SearchViewLayout) inflate;
                }
            } else {
                this.mSearchView = (SearchViewLayout) findViewById(R.id.search_view);
            }
            SearchViewLayout searchViewLayout = this.mSearchView;
            if (searchViewLayout != null) {
                searchViewLayout.setSearchViewListener(this);
                ArrayList<C1558c> arrayList2 = this.mPendingSearchApps;
                if ((arrayList2 == null || arrayList2.isEmpty()) && (launcherModel = this.mModel) != null && (arrayList = (ArrayList) launcherModel.f17142v.f429l) != null && !arrayList.isEmpty()) {
                    arrayList2 = new ArrayList<>(arrayList);
                    this.mPendingSearchApps = arrayList2;
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    this.mSearchView.I(arrayList2);
                }
            }
        }
        return this.mSearchView;
    }

    public SlidingUpWidgetsCellAppStyle ensureWidgetsAppStyle() {
        if (this.mWidgetsAppStyle == null) {
            ViewStub viewStub = (ViewStub) findViewById(R.id.stub_sliding_up_widgets_app_style);
            if (viewStub != null) {
                View inflate = viewStub.inflate();
                if (inflate instanceof SlidingUpWidgetsCellAppStyle) {
                    this.mWidgetsAppStyle = (SlidingUpWidgetsCellAppStyle) inflate;
                }
            } else {
                this.mWidgetsAppStyle = (SlidingUpWidgetsCellAppStyle) findViewById(R.id.sliding_up_widgets_app_style);
            }
            SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle = this.mWidgetsAppStyle;
            if (slidingUpWidgetsCellAppStyle != null) {
                slidingUpWidgetsCellAppStyle.setVisibility(4);
                this.mWidgetsAppStyle.setDarkMode(this.isDarkMode);
            }
        }
        return this.mWidgetsAppStyle;
    }

    public WidgetsContainerView ensureWidgetsView() {
        if (this.mWidgetsView == null) {
            ViewStub viewStub = (ViewStub) findViewById(R.id.stub_widgets_view);
            if (viewStub != null) {
                View inflate = viewStub.inflate();
                if (inflate instanceof WidgetsContainerView) {
                    this.mWidgetsView = (WidgetsContainerView) inflate;
                }
            } else {
                this.mWidgetsView = (WidgetsContainerView) findViewById(R.id.widgets_view);
            }
            WidgetsContainerView widgetsContainerView = this.mWidgetsView;
            if (widgetsContainerView != null) {
                widgetsContainerView.setVisibility(4);
                Rect rect = this.mPendingSearchBarBounds;
                if (rect != null) {
                    this.mWidgetsView.setSearchBarBounds(rect);
                }
                this.mWidgetsView.setDarkMode(this.isDarkMode);
                C2119h c2119h = this.mWidgetsModel;
                if (c2119h != null) {
                    this.mWidgetsView.v(c2119h);
                    this.mWidgetsModel = null;
                }
            }
        }
        return this.mWidgetsView;
    }

    public void enterSpringLoadedDragMode() {
        Q1 q12;
        Q1 q13;
        this.mState.name();
        Q1 q14 = this.mState;
        if (q14 != Q1.f17308l && q14 != (q12 = Q1.f17310n) && q14 != (q13 = Q1.f17312p)) {
            this.mStateTransitionAnimation.r(q14, this.mWorkspace.getState(), t3.f19138n, null);
            if (!isAppsViewVisible()) {
                q12 = q13;
            }
            this.mState = q12;
        }
    }

    public void exitSpringLoadedDragMode() {
        Q1 q12 = this.mState;
        if (q12 == Q1.f17310n) {
            showAppsView(true, false, false, false);
        } else if (q12 == Q1.f17312p) {
            showWidgetsView(true, false);
        }
    }

    public void exitSpringLoadedDragModeDelayed(boolean z5, int i6, Runnable runnable) {
        Objects.toString(runnable);
        Q1 q12 = this.mState;
        if (q12 != Q1.f17310n && q12 != Q1.f17312p) {
            return;
        }
        this.mHandler.postDelayed(new D1(this, z5, runnable), i6);
    }

    public final void f0(boolean z5) {
        w3.P.e(this);
        if (z5 && !this.mPaused && !isFinishing() && !isDestroyed() && !this.mIsShaking && isUseLiquidGlass && w3.P.f24692b.f24683j == 0 && w3.P.f24692b.f24686m && w3.C.b(this)) {
            if (this.mHighlightTiltSensorManager == null) {
                this.mHighlightTiltSensorManager = new w3.C(this, new C1592k1(this));
            }
            w3.C c6 = this.mHighlightTiltSensorManager;
            if (!c6.f24554f) {
                c6.f24555h = w3.C.c(w3.P.f24693c);
                c6.g = true;
                this.mHighlightTiltSensorManager.e();
                return;
            }
            return;
        }
        w3.C c7 = this.mHighlightTiltSensorManager;
        if (c7 != null) {
            c7.f();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void finishBindingItems() {
        ArrayList arrayList;
        final boolean z5;
        final boolean z6;
        if (!g0(new RunnableC1664w1(this, 8))) {
            if (this.mSavedState != null) {
                if (!this.mWorkspace.hasFocus()) {
                    this.mWorkspace.getCurrentPage();
                    Workspace workspace = this.mWorkspace;
                    workspace.getChildAt(workspace.getCurrentPage()).requestFocus();
                }
                this.mSavedState = null;
            }
            Workspace workspace2 = this.mWorkspace;
            int childCount = workspace2.getChildCount();
            int i6 = 0;
            while (true) {
                arrayList = workspace2.L1;
                if (i6 >= childCount) {
                    break;
                }
                if (!arrayList.contains(Integer.valueOf(i6))) {
                    workspace2.s1(i6);
                }
                i6++;
            }
            arrayList.clear();
            workspace2.f17462K1 = null;
            boolean isWorkspaceLocked = isWorkspaceLocked();
            this.mWorkspaceLoading = false;
            if (isWorkspaceLocked != isWorkspaceLocked()) {
                onWorkspaceLockedChanged();
            }
            if (!this.mSharedPrefs.getBoolean(FIRST_LOAD_COMPLETE, false)) {
                sendBroadcast(new Intent(ACTION_FIRST_LOAD_COMPLETE), getResources().getString(R.string.receive_first_load_broadcast_permission));
                SharedPreferences.Editor edit = this.mSharedPrefs.edit();
                edit.putBoolean(FIRST_LOAD_COMPLETE, true);
                edit.apply();
            }
            P1 p12 = sPendingAddItem;
            if (p12 != null) {
                this.mWorkspace.post(new G1(this, P(p12)));
                sPendingAddItem = null;
            }
            if (f3.f18261n) {
                NotificationListener.f20329o = this.mNotificationChangedListener;
            }
            InstallShortcutReceiver.f17063c = false;
            if (InstallShortcutReceiver.f17062b) {
                InstallShortcutReceiver.c(this);
            }
            if (!this.mIsDuplicateInstance && !isDestroyed() && !isFinishing()) {
                boolean z7 = isUseLiquidGlass;
                ExecutorService executorService = m3.l.f22899a;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 33 && z7 && m3.l.f22901c.compareAndSet(false, true)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (i7 < 33 && m3.l.e.compareAndSet(false, true)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                ExecutorService executorService2 = m3.l.f22899a;
                if (!z5 && !z6) {
                    if (z7 && i7 >= 33 && m3.l.f22902d.compareAndSet(false, true)) {
                        executorService2.execute(new D3.j(6));
                    }
                } else {
                    executorService2.execute(new Runnable() { // from class: m3.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (z5) {
                                try {
                                    n.j();
                                    n.k();
                                    n.i();
                                } catch (Throwable unused) {
                                }
                                if (l.f22902d.compareAndSet(false, true)) {
                                    AbstractC1960h.a();
                                }
                            }
                            if (z6) {
                                Bitmap bitmap = null;
                                try {
                                    bitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
                                    Bitmap blur = Toolkit.INSTANCE.blur(bitmap, 2);
                                    if (blur != null && blur != bitmap && !blur.isRecycled()) {
                                        blur.recycle();
                                    }
                                    if (bitmap == null || bitmap.isRecycled()) {
                                        return;
                                    }
                                } catch (Throwable unused2) {
                                    if (bitmap == null || bitmap.isRecycled()) {
                                        return;
                                    }
                                }
                                bitmap.recycle();
                            }
                        }
                    });
                }
                if (i7 >= 31 && this.mOverlayPipelineWarmupIdleHandler == null) {
                    this.mOverlayPipelineWarmupIdleHandler = new C1596l1(0, this);
                    Looper.myQueue().addIdleHandler(this.mOverlayPipelineWarmupIdleHandler);
                }
            }
        }
    }

    public final boolean g0(Runnable runnable) {
        Objects.toString(runnable);
        return waitUntilResume(runnable, false);
    }

    public V1 getAppWidgetHost() {
        return this.mAppWidgetHost;
    }

    public BlurScreenLayout getBlurBackground() {
        return this.mBlurBackgroundView;
    }

    public Bitmap getBlurGlassWallpaper() {
        Bitmap i6 = getBlurWallpaperProvider().i();
        i6.toString();
        return i6;
    }

    public C1893f getBlurWallpaperProvider() {
        return this.mBlurWallpaperProvider;
    }

    public CellLayout getCellLayout(long j6, long j7) {
        if (j6 == -101) {
            Hotseat hotseat = this.mHotseat;
            if (hotseat != null) {
                return hotseat.getLayout();
            }
            return null;
        }
        return this.mWorkspace.W0(j7);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public int getCurrentWorkspaceScreen() {
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            return workspace.getCurrentPage();
        }
        return 2;
    }

    public C1555b0 getDeviceProfile() {
        return this.mDeviceProfile;
    }

    public C1563d0 getDragController() {
        return this.mDragController;
    }

    public DragLayer getDragLayer() {
        return this.mDragLayer;
    }

    public n3.j getEditMenu() {
        return this.mEditMenu;
    }

    public Intent getFirstRunActivity() {
        return null;
    }

    public SharedPreferencesOnSharedPreferenceChangeListenerC2135e getFloatingMenu() {
        return this.mFloatingMenu;
    }

    public View.OnTouchListener getHapticFeedbackTouchListener() {
        if (this.mHapticFeedbackTouchListener == null) {
            this.mHapticFeedbackTouchListener = new Q2.a(2);
        }
        return this.mHapticFeedbackTouchListener;
    }

    public Hotseat getHotseat() {
        return this.mHotseat;
    }

    public X0 getIconCache() {
        return this.mIconCache;
    }

    public LayoutInflater getInflater() {
        return this.mInflater;
    }

    public View getIntroScreen() {
        return null;
    }

    public InterfaceC1569e2 getLauncherCallbacks() {
        return this.mLauncherCallbacks;
    }

    public LauncherRootView getLauncherView() {
        return this.mLauncherView;
    }

    public C1957e getLiquidGlassBackdropManager() {
        return this.mLiquidGlassBackdropManager;
    }

    public LauncherModel getModel() {
        return this.mModel;
    }

    public ViewGroup getOverviewPanel() {
        return this.mOverviewPanel;
    }

    public View getPageIndicator() {
        return this.mPageIndicators;
    }

    public Rect getSearchBarBounds() {
        C1555b0 c1555b0 = this.mDeviceProfile;
        f3.z(getResources());
        return c1555b0.g();
    }

    public int getSearchBarHeight() {
        return 0;
    }

    public SearchViewLayout getSearchView() {
        return this.mSearchView;
    }

    public SharedPreferences getSharedPrefs() {
        return this.mSharedPrefs;
    }

    public D2 getStateTransitionAnimation() {
        return this.mStateTransitionAnimation;
    }

    public Y2 getStats() {
        return this.mStats;
    }

    public w3.k0 getTinyDB() {
        return this.mTinyDB;
    }

    public int getTopOffsetForCustomContent() {
        return this.mWorkspace.getPaddingTop();
    }

    public int getViewIdForItem(AbstractC1584i1 abstractC1584i1) {
        Objects.toString(abstractC1584i1);
        return (int) abstractC1584i1.f18357k;
    }

    public View getWidgetsButton() {
        return this.mWidgetsButton;
    }

    public WidgetsContainerView getWidgetsView() {
        return this.mWidgetsView;
    }

    public Workspace getWorkspace() {
        return this.mWorkspace;
    }

    public boolean hasCustomContentToLeft() {
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            return interfaceC1569e2.r();
        }
        return false;
    }

    public boolean hasCustomContentToRight() {
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            return interfaceC1569e2.t();
        }
        return false;
    }

    public boolean hasDismissableIntroScreen() {
        return false;
    }

    public boolean hasFirstRunActivity() {
        return false;
    }

    public boolean hasRunFirstRunActivity() {
        return this.mSharedPrefs.getBoolean(FIRST_RUN_ACTIVITY_DISPLAYED, false);
    }

    public boolean hasSettings() {
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            return interfaceC1569e2.f();
        }
        return !getResources().getBoolean(R.bool.allow_rotation);
    }

    public void hideAppsLibrary() {
        if (this.appsLibraryLayout != null) {
            ObjectAnimator c6 = S1.c(this.appsLibraryLayout, PropertyValuesHolder.ofFloat("alpha", 0.0f), PropertyValuesHolder.ofFloat("scaleX", 0.9f), PropertyValuesHolder.ofFloat("scaleY", 0.9f));
            c6.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f));
            c6.setDuration(268L);
            c6.start();
        }
    }

    public void hideWorkspaceSearchAndHotseat() {
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            workspace.setAlpha(0.0f);
        }
        Hotseat hotseat = this.mHotseat;
        if (hotseat != null) {
            hotseat.setAlpha(0.0f);
        }
        View view = this.mPageIndicators;
        if (view != null) {
            view.setAlpha(0.0f);
        }
    }

    public void invalidateHasCustomContentToLeft() {
        syncCustomContentPagesLive();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public boolean isAllAppsButtonRank(int i6) {
        Hotseat hotseat = this.mHotseat;
        if (hotseat == null || this.mDeviceProfile.f17796a.f18278b || i6 != hotseat.f17040Y0) {
            return false;
        }
        return true;
    }

    public boolean isAllAppsVisible() {
        return isAppsViewVisible();
    }

    public boolean isAppsViewVisible() {
        Q1 q12 = this.mState;
        Q1 q13 = Q1.f17309m;
        if (q12 != q13 && this.mOnResumeState != q13) {
            return false;
        }
        return true;
    }

    public boolean isCustomizeColorAppVisible() {
        SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.mCustomizeColorApp;
        if (slidingUpCustomizeColorIconStyle != null && slidingUpCustomizeColorIconStyle.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public boolean isDraggingEnabled() {
        return !isWorkspaceLoading();
    }

    public boolean isDuplicateInstance() {
        return this.mIsDuplicateInstance;
    }

    public boolean isHotseatLayout(View view) {
        Hotseat hotseat = this.mHotseat;
        if (hotseat != null && view != null && (view instanceof CellLayout) && view == hotseat.getLayout()) {
            return true;
        }
        return false;
    }

    public boolean isLauncherPreinstalled() {
        if (this.mLauncherCallbacks != null) {
            return false;
        }
        try {
            if ((getPackageManager().getApplicationInfo(getComponentName().getPackageName(), 0).flags & 1) == 0) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isOnCustomContent() {
        Workspace workspace = this.mWorkspace;
        if (!workspace.e1() && !workspace.f1() && this.mHotseat.getTranslationX() == 0.0f) {
            return false;
        }
        return true;
    }

    public boolean isOpeningAppsLibrary() {
        Workspace workspace = this.mWorkspace;
        if (workspace != null && workspace.f1()) {
            return true;
        }
        return false;
    }

    public boolean isOpeningEditMenu() {
        DragLayer dragLayer = this.mDragLayer;
        if (dragLayer != null && dragLayer.isOpenEditMenu()) {
            return true;
        }
        return false;
    }

    public boolean isOpeningFloatingMenu() {
        DragLayer dragLayer = this.mDragLayer;
        if (dragLayer != null && dragLayer.isOpenFloatingMenu()) {
            return true;
        }
        return false;
    }

    public boolean isOpeningFolder() {
        Folder folder;
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            folder = workspace.getOpenFolder();
        } else {
            folder = null;
        }
        if (folder != null) {
            return true;
        }
        return false;
    }

    public boolean isOpeningLeftPage() {
        Workspace workspace = this.mWorkspace;
        if (workspace != null && workspace.e1()) {
            return true;
        }
        return false;
    }

    public boolean isOpeningSearchView() {
        SearchViewLayout searchViewLayout = this.mSearchView;
        if (searchViewLayout != null) {
            if (searchViewLayout.f20355k == L3.f.f2063k || searchViewLayout.H()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isShaking() {
        return this.mIsShaking;
    }

    public boolean isWidgetConfigOverlayShowing() {
        D3.s sVar = this.mDigitalClockConfigOverlay;
        if (sVar != null && sVar.getParent() != null) {
            return true;
        }
        return false;
    }

    public boolean isWidgetsViewVisible() {
        boolean z5;
        boolean z6;
        SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle = this.mWidgetsAppStyle;
        if (slidingUpWidgetsCellAppStyle != null && slidingUpWidgetsCellAppStyle.getVisibility() == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        WidgetsContainerView widgetsContainerView = this.mWidgetsView;
        if (widgetsContainerView != null && widgetsContainerView.getVisibility() == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        Q1 q12 = this.mState;
        Q1 q13 = Q1.f17311o;
        if (q12 != q13 && this.mOnResumeState != q13 && !z6 && !z5) {
            return false;
        }
        return true;
    }

    public boolean isWorkspaceLoading() {
        return this.mWorkspaceLoading;
    }

    public boolean isWorkspaceLocked() {
        if (!this.mWorkspaceLoading && !this.mWaitingForResult) {
            return false;
        }
        return true;
    }

    public boolean launcherCallbacksProvidesSearch() {
        return false;
    }

    public void lockAllApps() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r2 != 3) goto L38;
     */
    @TargetApi(18)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lockScreenOrientation() {
        if (this.mRotationEnabled) {
            if (f3.f18261n) {
                setRequestedOrientation(14);
                return;
            }
            int i6 = getResources().getConfiguration().orientation;
            Display defaultDisplay = getWindowManager().getDefaultDisplay();
            int rotation = defaultDisplay.getRotation();
            int i7 = 1;
            if (rotation != 0) {
                if (rotation != 1) {
                    if (rotation != 2) {
                    }
                }
                if (i6 == 2) {
                    i6 = 1;
                }
                i6 = 2;
            }
            int[] iArr = {1, 0, 9, 8};
            if (i6 != 2) {
                i7 = 0;
            }
            setRequestedOrientation(iArr[(defaultDisplay.getRotation() + i7) % 4]);
        }
    }

    public void moveToCustomContentScreen(boolean z5) {
        int T02;
        closeFolder();
        Workspace workspace = this.mWorkspace;
        if (workspace.Y0() && (T02 = workspace.T0(-301L)) >= 0) {
            if (z5) {
                workspace.n0(T02);
            } else {
                workspace.setCurrentPage(T02);
            }
            View childAt = workspace.getChildAt(T02);
            if (childAt != null) {
                childAt.requestFocus();
            }
        }
        workspace.f17487b1.getDragLayer().clearAllResizeFrames();
    }

    public void moveWorkspaceToDefaultScreen() {
        this.mWorkspace.post(new RunnableC1625m1(this, 0));
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void notifyWidgetProvidersChanged() {
        boolean z5;
        Workspace workspace = this.mWorkspace;
        if (workspace != null && workspace.getState().f19143k) {
            WidgetsContainerView widgetsContainerView = this.mWidgetsView;
            if (widgetsContainerView != null && widgetsContainerView.f19410d0.c() != 0) {
                z5 = false;
            } else {
                z5 = true;
            }
            LauncherModel launcherModel = this.mModel;
            launcherModel.getClass();
            LauncherModel.A(new D1(launcherModel, z5, this));
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i6, int i7, final Intent intent) {
        boolean z5;
        PhotoWidget photoWidget;
        SearchViewLayout searchViewLayout;
        int i8;
        int i9 = 0;
        int i10 = 11;
        Objects.toString(intent);
        Objects.toString(intent);
        b0(false);
        int i11 = this.mPendingAddWidgetId;
        int i12 = -1;
        this.mPendingAddWidgetId = -1;
        G0.n nVar = new G0.n(i7, i10, this);
        if (i6 == 11) {
            if (intent != null) {
                i8 = intent.getIntExtra("appWidgetId", -1);
            } else {
                i8 = -1;
            }
            if (i7 == 0) {
                completeTwoStageWidgetDrop(0, i8);
                this.mWorkspace.o1(true, nVar, 500, false);
                return;
            } else {
                if (i7 == -1) {
                    addAppWidgetImpl(i8, this.mPendingAddInfo, null, this.mPendingAddWidgetInfo, 500);
                    return;
                }
                return;
            }
        }
        if (i6 == 10) {
            if (i7 == -1 && this.mWorkspace.d1()) {
                Workspace workspace = this.mWorkspace;
                workspace.setCurrentPage(workspace.getPageNearestToCenterOfScreen());
                showWorkspace(false);
                return;
            }
            return;
        }
        if (i6 == 42 && i7 == -1) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS");
            Objects.toString(stringArrayListExtra);
            if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty() && (searchViewLayout = this.mSearchView) != null) {
                searchViewLayout.setEditText(stringArrayListExtra.get(0));
                return;
            }
            return;
        }
        if (i6 == 1002 && i7 == -1) {
            int i13 = PhotoWidget.f18762k1;
            if (intent != null) {
                final Context applicationContext = getApplicationContext();
                final SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("photo_widget_prefs", 0);
                final int i14 = PhotoWidget.f18762k1;
                if (i14 <= 0) {
                    i14 = sharedPreferences.getInt("pending_picker_widget_id", -1);
                }
                WeakReference weakReference = PhotoWidget.f18763l1;
                if (weakReference != null) {
                    photoWidget = (PhotoWidget) weakReference.get();
                } else {
                    photoWidget = null;
                }
                PhotoWidget.I0(applicationContext);
                if (i14 > 0) {
                    com.luutinhit.launcherios.activity.u uVar = new com.luutinhit.launcherios.activity.u(13, new InterfaceC1843a() { // from class: com.luutinhit.launcher6.leftpage.widgets.X
                        @Override // j4.InterfaceC1843a
                        public final void run() {
                            boolean z6;
                            int i15;
                            boolean z7;
                            Uri R02;
                            Uri R03;
                            int i16 = 1;
                            int i17 = PhotoWidget.f18762k1;
                            ArrayList arrayList = new ArrayList();
                            Intent intent2 = intent;
                            if (intent2.getClipData() != null) {
                                int itemCount = intent2.getClipData().getItemCount();
                                for (int i18 = 0; i18 < itemCount; i18++) {
                                    Uri uri = intent2.getClipData().getItemAt(i18).getUri();
                                    if (uri != null) {
                                        arrayList.add(uri);
                                    }
                                }
                            } else if (intent2.getData() != null) {
                                arrayList.add(intent2.getData());
                            }
                            if (!arrayList.isEmpty()) {
                                Context context = applicationContext;
                                ContentResolver contentResolver = context.getContentResolver();
                                HashSet hashSet = new HashSet();
                                try {
                                    for (UriPermission uriPermission : contentResolver.getPersistedUriPermissions()) {
                                        if (uriPermission.getUri() != null) {
                                            hashSet.add(uriPermission.getUri().toString());
                                        }
                                    }
                                } catch (Throwable unused) {
                                }
                                int i19 = Build.VERSION.SDK_INT;
                                if (i19 < 33 && android.support.v4.media.session.i.f(context, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (i19 >= 30) {
                                    i15 = 512;
                                } else {
                                    i15 = 128;
                                }
                                int size = hashSet.size();
                                if (size >= i15) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                LinkedHashSet linkedHashSet = new LinkedHashSet(arrayList.size());
                                ArrayList arrayList2 = new ArrayList();
                                int size2 = arrayList.size();
                                int i20 = 0;
                                while (i20 < size2) {
                                    Object obj = arrayList.get(i20);
                                    i20 += i16;
                                    Uri uri2 = (Uri) obj;
                                    String uri3 = uri2.toString();
                                    if (!hashSet.contains(uri3)) {
                                        if (!z7) {
                                            try {
                                                contentResolver.takePersistableUriPermission(uri2, i16);
                                                hashSet.add(uri3);
                                                size += i16;
                                                if (size >= i15) {
                                                    z7 = true;
                                                }
                                            } catch (SecurityException unused2) {
                                                if (z6 && (R02 = PhotoWidget.R0(uri2)) != null) {
                                                    linkedHashSet.add(R02.toString());
                                                } else if (contentResolver.getPersistedUriPermissions().size() >= i15) {
                                                    arrayList2.add(uri2);
                                                    z7 = true;
                                                }
                                            } catch (Exception unused3) {
                                                uri2.toString();
                                            }
                                        } else if (z6 && (R03 = PhotoWidget.R0(uri2)) != null) {
                                            linkedHashSet.add(R03.toString());
                                            i16 = 1;
                                        } else {
                                            arrayList2.add(uri2);
                                            linkedHashSet.add(uri3);
                                            i16 = 1;
                                        }
                                    }
                                    linkedHashSet.add(uri3);
                                    i16 = 1;
                                }
                                if (!linkedHashSet.isEmpty()) {
                                    f0 c6 = f0.c(context);
                                    ArrayList arrayList3 = new ArrayList(linkedHashSet);
                                    int i21 = i14;
                                    c6.p(i21, arrayList3);
                                    c6.l(context);
                                    if (!arrayList2.isEmpty()) {
                                        int size3 = arrayList2.size();
                                        int i22 = 0;
                                        while (i22 < size3) {
                                            Object obj2 = arrayList2.get(i22);
                                            i22++;
                                            try {
                                                contentResolver.takePersistableUriPermission((Uri) obj2, 1);
                                            } catch (SecurityException unused4) {
                                            } catch (Throwable unused5) {
                                            }
                                        }
                                    }
                                    sharedPreferences.edit().remove("selected_photo_uris_" + i21).apply();
                                }
                            }
                        }
                    });
                    f4.e eVar = AbstractC2142f.f24195b;
                    AbstractC1894a.a(eVar, "scheduler is null");
                    try {
                        RunnableC1973a runnableC1973a = new RunnableC1973a(new C1964a(new C0075h(2), new com.luutinhit.launcher6.leftpage.widgets.Y(i14, photoWidget), i9), g4.b.a());
                        try {
                            RunnableC1973a runnableC1973a2 = new RunnableC1973a(runnableC1973a, uVar);
                            runnableC1973a.c(runnableC1973a2);
                            InterfaceC1795b b2 = eVar.b(runnableC1973a2);
                            C1796c c1796c = (C1796c) runnableC1973a2.f23230m;
                            c1796c.getClass();
                            EnumC1870a.d(c1796c, b2);
                            return;
                        } catch (NullPointerException e) {
                            throw e;
                        } catch (Throwable th) {
                            com.bumptech.glide.d.h0(th);
                            android.support.v4.media.session.i.w(th);
                            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                            nullPointerException.initCause(th);
                            throw nullPointerException;
                        }
                    } catch (NullPointerException e4) {
                        throw e4;
                    } catch (Throwable th2) {
                        com.bumptech.glide.d.h0(th2);
                        android.support.v4.media.session.i.w(th2);
                        NullPointerException nullPointerException2 = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                        nullPointerException2.initCause(th2);
                        throw nullPointerException2;
                    }
                }
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 5) {
            z5 = false;
        } else {
            z5 = true;
        }
        boolean isWorkspaceLocked = isWorkspaceLocked();
        if (z5) {
            if (intent != null) {
                i12 = intent.getIntExtra("appWidgetId", -1);
            }
            if (i12 >= 0) {
                i11 = i12;
            }
            if (i11 >= 0 && i7 != 0) {
                if (!isWorkspaceLocked) {
                    Q2 q22 = this.mPendingAddInfo;
                    if (q22.f18359m == -100) {
                        long j6 = q22.f18360n;
                        if (this.mWorkspace.W0(j6) == null) {
                            this.mWorkspace.w0();
                            j6 = this.mWorkspace.F0();
                        }
                        q22.f18360n = j6;
                    }
                    CellLayout W02 = this.mWorkspace.W0(this.mPendingAddInfo.f18360n);
                    W02.setDropPending(true);
                    this.mWorkspace.o1(true, new M1(this, i7, i11, W02), 500, false);
                    return;
                }
                sPendingAddItem = Y(i6, intent, i11, this.mPendingAddInfo);
                return;
            }
            completeTwoStageWidgetDrop(0, i11);
            RunnableC1664w1 runnableC1664w1 = new RunnableC1664w1(this, i10);
            if (isWorkspaceLocked) {
                this.mWorkspace.postDelayed(runnableC1664w1, 500L);
                return;
            } else {
                this.mWorkspace.o1(true, runnableC1664w1, 500, false);
                return;
            }
        }
        if (i6 == 12) {
            if (i7 == -1) {
                P1 Y5 = Y(i6, intent, i11, this.mPendingAddInfo);
                if (isWorkspaceLocked) {
                    sPendingAddItem = Y5;
                    return;
                } else {
                    P(Y5);
                    return;
                }
            }
            return;
        }
        if (i7 == -1) {
            Q2 q23 = this.mPendingAddInfo;
            if (q23.f18359m != -1) {
                P1 Y6 = Y(i6, intent, -1, q23);
                if (isWorkspaceLocked()) {
                    sPendingAddItem = Y6;
                } else {
                    P(Y6);
                    this.mWorkspace.o1(true, nVar, 500, false);
                }
                this.mDragLayer.clearAnimatedView();
            }
        }
        if (i7 == 0) {
            this.mWorkspace.o1(true, nVar, 500, false);
        }
        this.mDragLayer.clearAnimatedView();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void onAllAppsChanged(ArrayList<C1558c> arrayList) {
        this.mPendingSearchApps = arrayList;
        SearchViewLayout searchViewLayout = this.mSearchView;
        if (searchViewLayout != null) {
            searchViewLayout.I(arrayList);
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1665w2
    public void onAppWidgetHostReset() {
        V1 v12 = this.mAppWidgetHost;
        if (v12 != null) {
            v12.startListening();
            this.mIsListening = this.mAppWidgetHost.f17386d;
        }
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [com.luutinhit.launcher6.v0, java.lang.Object] */
    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("com.luutinhit.launcherios.ACTION_SET_BACKGROUND");
        intentFilter.addAction("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
        intentFilter.addAction("com.luutinhit.launcherios.ACTION_RELOAD_WIDGET");
        intentFilter.addAction("com.luutinhit.launcherios.ACTION_FORCE_RELOAD_LAUNCHER");
        intentFilter.addAction("com.luutinhit.launcherios.ACTION_WEATHER_CACHE_UPDATED");
        intentFilter.addAction("com.luutinhit.launcherios.ACTION_WEATHER_CONFIG_CHANGED");
        intentFilter.addAction("com.luutinhit.launcher.ACTION_RATING_STATUS_UPDATED");
        intentFilter.addAction("com.luutinhit.SCREEN_UNLOCK");
        intentFilter.addAction("com.luutinhit.launcherios.ACTION_THEME_STUDIO_APPLIED");
        android.support.v4.media.session.i.D(this, this.mReceiver, intentFilter, null, 2);
        View decorView = getWindow().getDecorView();
        if (C1663w0.f19361p != null) {
            decorView.getViewTreeObserver().removeOnDrawListener(C1663w0.f19361p);
        }
        ?? obj = new Object();
        System.currentTimeMillis();
        C1663w0.f19361p = obj;
        decorView.getViewTreeObserver().addOnDrawListener(C1663w0.f19361p);
        C1663w0.f19363r = true;
        this.mAttached = true;
        this.mVisible = true;
    }

    @Override // android.app.Activity
    @SuppressLint({"GestureBackNavigation"})
    public void onBackPressed() {
        U();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z5;
        Objects.toString(view);
        Objects.toString(view);
        if (view != null) {
            Object tag = view.getTag();
            Objects.toString(tag);
            if (tag == null && this.mIsShaking) {
                cancelShakingAnimation();
                return;
            }
            if (tag == null && this.mWorkspace.d1()) {
                showWorkspace(true);
                return;
            }
            if (tag != null) {
                if (this.mIsShaking && (((z5 = tag instanceof W2)) || (tag instanceof C1558c))) {
                    view.clearAnimation();
                    Pair<ComponentName, Integer> appInfoFlags = getAppInfoFlags(tag);
                    if (appInfoFlags == null && z5) {
                        W2 w22 = (W2) tag;
                        if (w22.f18358l == 1) {
                            removeItem(view, w22, true);
                            return;
                        }
                        return;
                    }
                    if (appInfoFlags != null) {
                        if ((((Integer) appInfoFlags.second).intValue() & 1) == 0) {
                            showDeleteOrUninstallDialog(true, tag, appInfoFlags);
                            return;
                        }
                        if (z5) {
                            startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((W2) tag).f18356A);
                            return;
                        } else if (tag instanceof C1558c) {
                            startApplicationUninstallActivity((ComponentName) appInfoFlags.first, ((Integer) appInfoFlags.second).intValue(), ((C1558c) tag).f18356A);
                            return;
                        } else {
                            R((C1557b2) tag);
                            return;
                        }
                    }
                    return;
                }
                if (view.getWindowToken() != null) {
                    this.mWorkspace.getClass();
                    if (view instanceof Workspace) {
                        if (this.mWorkspace.d1()) {
                            showWorkspace(true);
                            return;
                        }
                        return;
                    }
                    if ((view instanceof CellLayout) && this.mWorkspace.d1()) {
                        showWorkspace(this.mWorkspace.indexOfChild(view), true);
                    }
                    if (tag instanceof W2) {
                        onClickAppShortcut(view);
                        return;
                    }
                    if (tag instanceof P0) {
                        if (view instanceof FolderIcon) {
                            onClickFolderIcon(view);
                        }
                    } else if (tag instanceof C1558c) {
                        startAppShortcutOrInfoActivity(view);
                    } else if ((tag instanceof C1557b2) && (view instanceof R2)) {
                        onClickPendingWidget((R2) view);
                    }
                }
            }
        }
    }

    public void onClickAddWidgetButton(View view) {
        openEditMenu(view);
    }

    public void onClickAllAppsButton(View view) {
        Objects.toString(view);
        if (!isAppsViewVisible()) {
            showAppsView(true, false, true, false);
        }
    }

    public void onClickAppShortcut(View view) {
        int i6;
        Objects.toString(view);
        Object tag = view.getTag();
        if (tag instanceof W2) {
            W2 w22 = (W2) tag;
            int i7 = w22.f17434H;
            if (i7 != 0 && (i7 & 4) == 0 && (i7 & 8) == 0) {
                if ((i7 & 1) != 0) {
                    i6 = R.string.safemode_shortcut_error;
                } else {
                    i6 = R.string.activity_not_available;
                }
                Toast.makeText(this, i6, 0).show();
                return;
            }
            if ((view instanceof BubbleTextView) && w22.h(3) && !w22.h(4)) {
                String packageName = w22.g().getPackageName();
                C1 c12 = new C1(this, view);
                Objects.toString(c12);
                com.bumptech.glide.d.T(this, R.string.abandoned_promises_title, R.string.abandoned_promise_explanation, R.string.abandoned_clean_this, R.string.abandoned_search, false, new RunnableC1668x1(3, c12), new RunnableC1648s1(0, this, packageName));
                return;
            }
            startAppShortcutOrInfoActivity(view);
            return;
        }
        throw new IllegalArgumentException("Input must be a Shortcut");
    }

    public void onClickFolderIcon(View view) {
        Objects.toString(view);
        if (view instanceof FolderIcon) {
            FolderIcon folderIcon = (FolderIcon) view;
            if (this.mIsShaking) {
                view.clearAnimation();
            }
            P0 folderInfo = folderIcon.getFolderInfo();
            Workspace workspace = this.mWorkspace;
            workspace.getClass();
            Objects.toString(folderInfo);
            Folder folder = (Folder) workspace.Q0(new J0(2, folderInfo));
            int i6 = 0;
            if (folderInfo.f17266C && folder == null) {
                folderInfo.f17266C = false;
            }
            if (!folderInfo.f17266C && !folderIcon.getFolder().f16856b0) {
                closeFolder();
                openFolder(folderIcon);
                return;
            }
            if (folder != null) {
                Workspace workspace2 = this.mWorkspace;
                workspace2.getClass();
                ViewParent parent = folder.getParent();
                int childCount = workspace2.getChildCount();
                while (true) {
                    if (i6 < childCount) {
                        if (parent == workspace2.getChildAt(i6)) {
                            break;
                        } else {
                            i6++;
                        }
                    } else {
                        i6 = -1;
                        break;
                    }
                }
                closeFolder(folder, true);
                if (i6 != this.mWorkspace.getCurrentPage()) {
                    closeFolder();
                    openFolder(folderIcon);
                }
            }
        }
    }

    public void onClickPendingWidget(R2 r22) {
        if (this.mIsSafeModeEnabled) {
            Toast.makeText(this, R.string.safemode_widget_error, 0).show();
            return;
        }
        C1557b2 c1557b2 = (C1557b2) r22.getTag();
        int i6 = r22.f17323P.f17835D;
        if ((i6 & 2) == 0 && (i6 & 4) != 0) {
            int i7 = c1557b2.f17833B;
            C1561c2 g = this.mAppWidgetManager.g(i7);
            if (g != null) {
                this.mPendingAddWidgetInfo = g;
                this.mPendingAddInfo.a(c1557b2);
                this.mPendingAddWidgetId = i7;
                com.luutinhit.launcher6.compat.c.f(this).l(g, c1557b2.f17833B, this, this.mAppWidgetHost, 12);
                return;
            }
            return;
        }
        if (c1557b2.f17836E < 0) {
            String packageName = c1557b2.f17834C.getPackageName();
            B1 b12 = new B1(this, r22, packageName, c1557b2);
            Objects.toString(b12);
            com.bumptech.glide.d.T(this, R.string.abandoned_promises_title, R.string.abandoned_promise_explanation, R.string.abandoned_clean_this, R.string.abandoned_search, false, new RunnableC1668x1(3, b12), new RunnableC1648s1(0, this, packageName));
            return;
        }
        startActivitySafely(r22, LauncherModel.n(c1557b2.f17834C.getPackageName()), c1557b2);
    }

    public void onClickSettingsButton(View view) {
        Objects.toString(view);
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.o();
        } else {
            startActivity(new Intent(this, (Class<?>) SettingsActivity.class));
        }
    }

    @Override // n3.i
    public void onCloseEditMenu() {
        this.showingEditMenu = false;
    }

    @Override // t3.InterfaceC2134d
    public void onCloseFloatingMenu(View view) {
        this.showingFloatingMenu = false;
        if (view instanceof BubbleTextView) {
            ((BubbleTextView) view).p0();
        } else if (view instanceof C1553a2) {
            C1553a2 c1553a2 = (C1553a2) view;
            c1553a2.a();
            c1553a2.h(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0400  */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.luutinhit.launcher6.u1] */
    /* JADX WARN: Type inference failed for: r14v15, types: [K3.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View$OnLongClickListener, java.lang.Object] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        Launcher launcher;
        boolean z5;
        C1555b0 c1555b0;
        boolean z6;
        RenderEffect createBlurEffect;
        boolean z7;
        SharedPreferences x2;
        boolean L5;
        Hotseat hotseat;
        C1555b0 c1555b02;
        boolean z8;
        View findViewById;
        int i6;
        int i7;
        View findViewById2;
        DragLayer dragLayer;
        InterfaceC1569e2 interfaceC1569e2;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        C1561c2 c6;
        boolean T5;
        Objects.toString(bundle);
        super.onCreate(bundle);
        WeakReference<Launcher> weakReference = sActiveLauncherRef;
        if (weakReference != null) {
            launcher = weakReference.get();
        } else {
            launcher = null;
        }
        if (launcher != null && launcher != this && !launcher.isFinishing() && !launcher.isDestroyed()) {
            z5 = true;
        } else {
            z5 = false;
        }
        Intent intent = getIntent();
        if (intent != null && "android.intent.action.MAIN".equals(intent.getAction()) && intent.hasCategory("android.intent.category.HOME")) {
            if (z5) {
                if (f3.f18258k && launcher.getTaskId() != getTaskId()) {
                    launcher.finishAndRemoveTask();
                } else {
                    launcher.finish();
                }
            }
            sActiveLauncherRef = new WeakReference<>(this);
            Context applicationContext = getApplicationContext();
            Context context = T1.f17363i;
            if (context != null) {
                Objects.toString(context);
                Objects.toString(applicationContext);
            }
            T1.f17363i = applicationContext.getApplicationContext();
            T1 b2 = T1.b();
            b2.getClass();
            b2.g = new WeakReference(this);
            b2.a(this);
            this.mRotationEnabled = C1555b0.j(this);
            setOrientation();
            if (this.mRotationEnabled && getResources().getConfiguration().orientation == 2) {
                c1555b0 = b2.e.f18291q;
            } else {
                c1555b0 = b2.e.f18292r;
            }
            this.mDeviceProfile = c1555b0;
            w3.k0 k0Var = c1555b0.f17796a.f18276D;
            this.mTinyDB = k0Var;
            k0Var.k(this);
            w3.M.I(this);
            LauncherModel.f17129K = getCombinedHiddenAndProtectedApps(this.mTinyDB);
            this.autoRearrange = this.mTinyDB.b("auto_rearrange");
            this.isDarkMode = this.mTinyDB.b("dark_mode");
            if (w3.M.f24655o == 0 && w3.M.f24657p && this.isDarkMode != (T5 = w3.M.T())) {
                this.isDarkMode = T5;
                this.mApplyingDarkModeInternal = true;
                try {
                    this.mTinyDB.g("dark_mode", T5);
                } finally {
                    this.mApplyingDarkModeInternal = false;
                }
            }
            this.isUnlockAnim = this.mTinyDB.f24797a.getBoolean("unlock_animation", true);
            this.isOpenCloseAnim = this.mTinyDB.f24797a.getBoolean("open_close_animation", true);
            C1576g1 c1576g1 = this.mDeviceProfile.f17796a;
            if (c1576g1 != null && c1576g1.f18298x) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.isHideNavigation = z6;
            this.isShowAppsLibraryGuide = this.mTinyDB.f24797a.getBoolean("app_library_dialog_guide", true);
            this.isRuntimeRenderSupport = f3.A();
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    createBlurEffect = RenderEffect.createBlurEffect(1.0f, 1.0f, Shader.TileMode.CLAMP);
                } catch (Throwable unused) {
                }
                if (createBlurEffect != null) {
                    z7 = true;
                    this.isRenderEffectSupport = z7;
                    w3.P.e(this);
                    if (!w3.P.f24692b.f24679d) {
                        this.mIconTextColor = w3.P.f24692b.e;
                    }
                    x2 = e5.b.x(this);
                    if (!x2.contains("preference_liquid_glass")) {
                        L5 = x2.getBoolean("preference_liquid_glass", false);
                    } else {
                        L5 = com.bumptech.glide.e.L(this);
                    }
                    isUseLiquidGlass = L5;
                    this.isRTL = f3.z(getResources());
                    this.mSharedPrefs = getSharedPreferences("com.luutinhit.launcher6.prefs", 0);
                    this.mIsSafeModeEnabled = getPackageManager().isSafeMode();
                    this.mModel = b2.g(this);
                    this.mIconCache = b2.f17366b;
                    this.screenWidth = this.mDeviceProfile.f();
                    this.screenHeight = this.mDeviceProfile.e();
                    this.mDragController = new C1563d0(this);
                    this.mBlurWallpaperProvider = new C1893f(this, this.mDeviceProfile.g);
                    this.mLiquidGlassBackdropManager = new C1957e(false);
                    updateLiquidGlassBackdrop();
                    L1 l12 = new L1(this);
                    this.mBlurWallpaperListener = l12;
                    this.mBlurWallpaperProvider.b(l12);
                    this.mInflater = getLayoutInflater();
                    this.mStateTransitionAnimation = new D2(this);
                    C1555b0 c1555b03 = this.mDeviceProfile;
                    SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = new SharedPreferencesOnSharedPreferenceChangeListenerC2135e(this, c1555b03.f17831z, c1555b03.f17770A);
                    this.mFloatingMenu = sharedPreferencesOnSharedPreferenceChangeListenerC2135e;
                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setOnListenerFloatingMenu(this);
                    C1555b0 c1555b04 = this.mDeviceProfile;
                    n3.j jVar = new n3.j(this, c1555b04.f17831z, c1555b04.f17770A);
                    this.mEditMenu = jVar;
                    jVar.setOnListenerEditMenu(this);
                    this.mStats = new Y2(this);
                    this.mAppWidgetManager = com.luutinhit.launcher6.compat.c.f(this);
                    T();
                    this.mPaused = false;
                    setContentView(R.layout.launcher);
                    b2.e.f18291q.l(getSearchBarHeight());
                    b2.e.f18292r.l(getSearchBarHeight());
                    C1563d0 c1563d0 = this.mDragController;
                    this.mLauncherView = (LauncherRootView) findViewById(R.id.launcher);
                    this.mFocusHandler = (FocusIndicatorView) findViewById(R.id.focus_indicator);
                    DragLayer dragLayer2 = (DragLayer) findViewById(R.id.drag_layer);
                    this.mDragLayer = dragLayer2;
                    Workspace workspace = (Workspace) dragLayer2.findViewById(R.id.workspace);
                    this.mWorkspace = workspace;
                    workspace.setPageSwitchListener(this);
                    this.mPageIndicators = this.mDragLayer.findViewById(R.id.page_indicator);
                    this.mBlurBackgroundView = (BlurScreenLayout) findViewById(R.id.blur_background);
                    this.mBlurWallpaperBackground = (BlurWallpaperBackground) findViewById(R.id.blur_wallpaper_background);
                    BlurScreenLayout blurScreenLayout = new BlurScreenLayout(this, null);
                    this.mFloatingBackgroundView = blurScreenLayout;
                    blurScreenLayout.setFocusable(true);
                    this.mFloatingBackgroundView.setClickable(true);
                    this.pullDetector = new w3.W(this, this.screenHeight);
                    this.mLauncherView.setSystemUiVisibility(1792);
                    applyNavigationBarVisibility(false);
                    this.mDragLayer.setup(this, c1563d0);
                    hotseat = (Hotseat) findViewById(R.id.hotseat);
                    this.mHotseat = hotseat;
                    if (hotseat != null) {
                        hotseat.setOnLongClickListener(this);
                    }
                    ?? obj = new Object();
                    CustomZoomButton customZoomButton = (CustomZoomButton) findViewById(R.id.add_widgets_done);
                    this.mAddWidgetsDone = customZoomButton;
                    customZoomButton.setOnClickListener(new ViewOnClickListenerC1637p1(this, 4));
                    CustomZoomButton customZoomButton2 = (CustomZoomButton) findViewById(R.id.add_widgets);
                    this.mAddWidgets = customZoomButton2;
                    customZoomButton2.setOnClickListener(new ViewOnClickListenerC1637p1(this, 3));
                    this.mAddWidgets.setOnLongClickListener(obj);
                    this.mAddWidgets.setOnTouchListener(getHapticFeedbackTouchListener());
                    updateEditActionButtonsTheme();
                    this.mWorkspace.setHapticFeedbackEnabled(false);
                    this.mWorkspace.setOnLongClickListener(this);
                    this.mWorkspace.setup(c1563d0);
                    c1563d0.f17979m.add(this.mWorkspace);
                    Workspace workspace2 = this.mWorkspace;
                    c1563d0.f17983q = workspace2;
                    c1563d0.f17981o = this.mDragLayer;
                    c1563d0.f17982p = workspace2;
                    c1563d0.f17978l.add(workspace2);
                    c1555b02 = this.mDeviceProfile;
                    c1555b02.getClass();
                    f3.z(getResources());
                    O2 o22 = (O2) findViewById(R.id.workspace);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o22.getLayoutParams();
                    layoutParams.gravity = 17;
                    Rect i8 = c1555b02.i();
                    o22.setLayoutParams(layoutParams);
                    o22.setPadding(i8.left, i8.top, i8.right, i8.bottom);
                    z8 = c1555b02.e;
                    int i9 = c1555b02.f17830y;
                    if (!z8) {
                        i9 = Math.max(i9, c1555b02.i().left * 2);
                    }
                    o22.setPageSpacing(i9);
                    findViewById = findViewById(R.id.hotseat);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                    int i10 = layoutParams2.bottomMargin;
                    float f6 = c1555b02.f();
                    C1576g1 c1576g12 = c1555b02.f17796a;
                    Math.round(((f6 / c1576g12.f18280d) - (c1555b02.f() / c1576g12.f18285k)) / 2.0f);
                    i6 = c1555b02.f17775F;
                    if (i6 <= 0) {
                        i6 = c1555b02.f17774E;
                    }
                    if (!c1555b02.f17802d) {
                        layoutParams2.gravity = 80;
                        layoutParams2.width = -1;
                        layoutParams2.height = c1555b02.f17793X;
                        findViewById.findViewById(R.id.layout).setPadding(i6, 0, i6, 0);
                    } else {
                        layoutParams2.gravity = 80;
                        layoutParams2.width = -1;
                        layoutParams2.height = c1555b02.f17793X;
                        findViewById.findViewById(R.id.layout).setPadding(i6, 0, i6, 0);
                    }
                    if (!(findViewById instanceof Hotseat)) {
                        i7 = ((Hotseat) findViewById).getInsetBottom();
                    } else {
                        i7 = 0;
                    }
                    int b6 = c1555b02.b(i7);
                    layoutParams2.bottomMargin = b6;
                    findViewById.setLayoutParams(layoutParams2);
                    findViewById2 = findViewById(R.id.page_indicator);
                    if (findViewById2 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) findViewById2.getLayoutParams();
                        if (layoutParams3 instanceof C1552a1) {
                            ((C1552a1) layoutParams3).f17549a = true;
                        }
                        layoutParams3.gravity = 81;
                        int i11 = c1555b02.f17829x;
                        layoutParams3.width = i11 * 3;
                        layoutParams3.height = i11;
                        layoutParams3.bottomMargin = c1555b02.d(b6);
                        findViewById2.setLayoutParams(layoutParams3);
                    }
                    c1555b02.k(this);
                    dragLayer = this.mDragLayer;
                    if (dragLayer != null) {
                        dragLayer.post(new RunnableC1625m1(this, 2));
                    }
                    lockAllApps();
                    this.mSavedState = bundle;
                    Objects.toString(bundle);
                    if (bundle != null) {
                        int i12 = bundle.getInt(RUNTIME_STATE, 1);
                        Q1 q12 = Q1.f17308l;
                        Q1[] values = Q1.values();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= values.length) {
                                break;
                            }
                            if (values[i13].ordinal() == i12) {
                                q12 = values[i13];
                                break;
                            }
                            i13++;
                        }
                        if (q12 == Q1.f17309m || q12 == Q1.f17311o) {
                            this.mOnResumeState = q12;
                        }
                        int i14 = bundle.getInt(RUNTIME_STATE_CURRENT_SCREEN, -1001);
                        if (i14 != -1001) {
                            this.mWorkspace.setRestorePage(i14);
                        }
                        long j6 = bundle.getLong(RUNTIME_STATE_PENDING_ADD_CONTAINER, -1L);
                        long j7 = bundle.getLong(RUNTIME_STATE_PENDING_ADD_SCREEN, -1L);
                        if (j6 != -1 && j7 > -1) {
                            Q2 q22 = this.mPendingAddInfo;
                            q22.f18359m = j6;
                            q22.f18360n = j7;
                            q22.f18361o = bundle.getInt(RUNTIME_STATE_PENDING_ADD_CELL_X);
                            this.mPendingAddInfo.f18362p = bundle.getInt(RUNTIME_STATE_PENDING_ADD_CELL_Y);
                            this.mPendingAddInfo.f18363q = bundle.getInt(RUNTIME_STATE_PENDING_ADD_SPAN_X);
                            this.mPendingAddInfo.f18364r = bundle.getInt(RUNTIME_STATE_PENDING_ADD_SPAN_Y);
                            this.mPendingAddInfo.f17314B = (ComponentName) bundle.getParcelable(RUNTIME_STATE_PENDING_ADD_COMPONENT);
                            AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) bundle.getParcelable(RUNTIME_STATE_PENDING_ADD_WIDGET_INFO);
                            if (appWidgetProviderInfo == null) {
                                c6 = null;
                            } else {
                                c6 = C1561c2.c(this, appWidgetProviderInfo);
                            }
                            this.mPendingAddWidgetInfo = c6;
                            this.mPendingAddWidgetId = bundle.getInt(RUNTIME_STATE_PENDING_ADD_WIDGET_ID);
                            b0(true);
                            this.mRestoring = true;
                        }
                    }
                    if (!this.mRestoring) {
                        this.mModel.C(this.mWorkspace.getRestorePage(), 0);
                    }
                    if (f3.f18261n) {
                        ?? obj2 = new Object();
                        obj2.f2009b = new ArrayList();
                        obj2.f2008a = this;
                        this.mNotificationChangedListener = obj2;
                    }
                    this.mWorkerHandler = new Handler(LauncherModel.f17119A.getLooper(), this.mWorkerCallback);
                    this.mUiHandler = new Handler(Looper.getMainLooper(), this.mUiCallback);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    this.mDefaultKeySsb = spannableStringBuilder;
                    Selection.setSelection(spannableStringBuilder, 0);
                    android.support.v4.media.session.i.D(this, this.mCloseSystemDialogsReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), null, 2);
                    interfaceC1569e2 = this.mLauncherCallbacks;
                    if (interfaceC1569e2 != null) {
                        interfaceC1569e2.onCreate();
                    }
                    if (!hasDismissableIntroScreen() && !this.mSharedPrefs.getBoolean(INTRO_SCREEN_DISMISSED, false)) {
                        showIntroScreen();
                    } else {
                        showFirstRunActivity();
                        showFirstRunClings();
                    }
                    this.mBlurWallpaperProvider.y();
                    if (!f3.f18256i) {
                        onBackInvokedDispatcher = getOnBackInvokedDispatcher();
                        onBackInvokedDispatcher.registerOnBackInvokedCallback(0, new OnBackInvokedCallback() { // from class: com.luutinhit.launcher6.u1
                            @Override // android.window.OnBackInvokedCallback
                            public final void onBackInvoked() {
                                Launcher launcher2 = Launcher.this;
                                String str = Launcher.USER_HAS_MIGRATED;
                                launcher2.U();
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            z7 = false;
            this.isRenderEffectSupport = z7;
            w3.P.e(this);
            if (!w3.P.f24692b.f24679d) {
            }
            x2 = e5.b.x(this);
            if (!x2.contains("preference_liquid_glass")) {
            }
            isUseLiquidGlass = L5;
            this.isRTL = f3.z(getResources());
            this.mSharedPrefs = getSharedPreferences("com.luutinhit.launcher6.prefs", 0);
            this.mIsSafeModeEnabled = getPackageManager().isSafeMode();
            this.mModel = b2.g(this);
            this.mIconCache = b2.f17366b;
            this.screenWidth = this.mDeviceProfile.f();
            this.screenHeight = this.mDeviceProfile.e();
            this.mDragController = new C1563d0(this);
            this.mBlurWallpaperProvider = new C1893f(this, this.mDeviceProfile.g);
            this.mLiquidGlassBackdropManager = new C1957e(false);
            updateLiquidGlassBackdrop();
            L1 l122 = new L1(this);
            this.mBlurWallpaperListener = l122;
            this.mBlurWallpaperProvider.b(l122);
            this.mInflater = getLayoutInflater();
            this.mStateTransitionAnimation = new D2(this);
            C1555b0 c1555b032 = this.mDeviceProfile;
            SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = new SharedPreferencesOnSharedPreferenceChangeListenerC2135e(this, c1555b032.f17831z, c1555b032.f17770A);
            this.mFloatingMenu = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2;
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.setOnListenerFloatingMenu(this);
            C1555b0 c1555b042 = this.mDeviceProfile;
            n3.j jVar2 = new n3.j(this, c1555b042.f17831z, c1555b042.f17770A);
            this.mEditMenu = jVar2;
            jVar2.setOnListenerEditMenu(this);
            this.mStats = new Y2(this);
            this.mAppWidgetManager = com.luutinhit.launcher6.compat.c.f(this);
            T();
            this.mPaused = false;
            setContentView(R.layout.launcher);
            b2.e.f18291q.l(getSearchBarHeight());
            b2.e.f18292r.l(getSearchBarHeight());
            C1563d0 c1563d02 = this.mDragController;
            this.mLauncherView = (LauncherRootView) findViewById(R.id.launcher);
            this.mFocusHandler = (FocusIndicatorView) findViewById(R.id.focus_indicator);
            DragLayer dragLayer22 = (DragLayer) findViewById(R.id.drag_layer);
            this.mDragLayer = dragLayer22;
            Workspace workspace3 = (Workspace) dragLayer22.findViewById(R.id.workspace);
            this.mWorkspace = workspace3;
            workspace3.setPageSwitchListener(this);
            this.mPageIndicators = this.mDragLayer.findViewById(R.id.page_indicator);
            this.mBlurBackgroundView = (BlurScreenLayout) findViewById(R.id.blur_background);
            this.mBlurWallpaperBackground = (BlurWallpaperBackground) findViewById(R.id.blur_wallpaper_background);
            BlurScreenLayout blurScreenLayout2 = new BlurScreenLayout(this, null);
            this.mFloatingBackgroundView = blurScreenLayout2;
            blurScreenLayout2.setFocusable(true);
            this.mFloatingBackgroundView.setClickable(true);
            this.pullDetector = new w3.W(this, this.screenHeight);
            this.mLauncherView.setSystemUiVisibility(1792);
            applyNavigationBarVisibility(false);
            this.mDragLayer.setup(this, c1563d02);
            hotseat = (Hotseat) findViewById(R.id.hotseat);
            this.mHotseat = hotseat;
            if (hotseat != null) {
            }
            ?? obj3 = new Object();
            CustomZoomButton customZoomButton3 = (CustomZoomButton) findViewById(R.id.add_widgets_done);
            this.mAddWidgetsDone = customZoomButton3;
            customZoomButton3.setOnClickListener(new ViewOnClickListenerC1637p1(this, 4));
            CustomZoomButton customZoomButton22 = (CustomZoomButton) findViewById(R.id.add_widgets);
            this.mAddWidgets = customZoomButton22;
            customZoomButton22.setOnClickListener(new ViewOnClickListenerC1637p1(this, 3));
            this.mAddWidgets.setOnLongClickListener(obj3);
            this.mAddWidgets.setOnTouchListener(getHapticFeedbackTouchListener());
            updateEditActionButtonsTheme();
            this.mWorkspace.setHapticFeedbackEnabled(false);
            this.mWorkspace.setOnLongClickListener(this);
            this.mWorkspace.setup(c1563d02);
            c1563d02.f17979m.add(this.mWorkspace);
            Workspace workspace22 = this.mWorkspace;
            c1563d02.f17983q = workspace22;
            c1563d02.f17981o = this.mDragLayer;
            c1563d02.f17982p = workspace22;
            c1563d02.f17978l.add(workspace22);
            c1555b02 = this.mDeviceProfile;
            c1555b02.getClass();
            f3.z(getResources());
            O2 o222 = (O2) findViewById(R.id.workspace);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) o222.getLayoutParams();
            layoutParams4.gravity = 17;
            Rect i82 = c1555b02.i();
            o222.setLayoutParams(layoutParams4);
            o222.setPadding(i82.left, i82.top, i82.right, i82.bottom);
            z8 = c1555b02.e;
            int i92 = c1555b02.f17830y;
            if (!z8) {
            }
            o222.setPageSpacing(i92);
            findViewById = findViewById(R.id.hotseat);
            FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
            int i102 = layoutParams22.bottomMargin;
            float f62 = c1555b02.f();
            C1576g1 c1576g122 = c1555b02.f17796a;
            Math.round(((f62 / c1576g122.f18280d) - (c1555b02.f() / c1576g122.f18285k)) / 2.0f);
            i6 = c1555b02.f17775F;
            if (i6 <= 0) {
            }
            if (!c1555b02.f17802d) {
            }
            if (!(findViewById instanceof Hotseat)) {
            }
            int b62 = c1555b02.b(i7);
            layoutParams22.bottomMargin = b62;
            findViewById.setLayoutParams(layoutParams22);
            findViewById2 = findViewById(R.id.page_indicator);
            if (findViewById2 != null) {
            }
            c1555b02.k(this);
            dragLayer = this.mDragLayer;
            if (dragLayer != null) {
            }
            lockAllApps();
            this.mSavedState = bundle;
            Objects.toString(bundle);
            if (bundle != null) {
            }
            if (!this.mRestoring) {
            }
            if (f3.f18261n) {
            }
            this.mWorkerHandler = new Handler(LauncherModel.f17119A.getLooper(), this.mWorkerCallback);
            this.mUiHandler = new Handler(Looper.getMainLooper(), this.mUiCallback);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            this.mDefaultKeySsb = spannableStringBuilder2;
            Selection.setSelection(spannableStringBuilder2, 0);
            android.support.v4.media.session.i.D(this, this.mCloseSystemDialogsReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), null, 2);
            interfaceC1569e2 = this.mLauncherCallbacks;
            if (interfaceC1569e2 != null) {
            }
            if (!hasDismissableIntroScreen()) {
            }
            showFirstRunActivity();
            showFirstRunClings();
            this.mBlurWallpaperProvider.y();
            if (!f3.f18256i) {
            }
        } else {
            this.mIsDuplicateInstance = true;
            w3.j0.A(this);
            if (f3.f18258k) {
                finishAndRemoveTask();
            } else {
                finish();
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        Dialog dialog;
        Dialog dialog2;
        Dialog dialog3;
        boolean z5;
        super.onDestroy();
        WeakReference<Launcher> weakReference = sActiveLauncherRef;
        if (weakReference != null && weakReference.get() == this) {
            sActiveLauncherRef.clear();
        }
        if (this.mIsDuplicateInstance) {
            return;
        }
        D2 d22 = this.mStateTransitionAnimation;
        if (d22 != null) {
            d22.f16676A = null;
            d22.a();
            d22.c();
            d22.d();
        }
        w3.C c6 = this.mHighlightTiltSensorManager;
        if (c6 != null) {
            c6.f();
            this.mHighlightTiltSensorManager = null;
        }
        D3.s sVar = this.mDigitalClockConfigOverlay;
        if (sVar != null) {
            sVar.f();
            this.mDigitalClockConfigOverlay = null;
        }
        WeakReference weakReference2 = com.luutinhit.launcher6.leftpage.widgets.r.f18953h;
        if (weakReference2 != null) {
            dialog = (Dialog) weakReference2.get();
        } else {
            dialog = null;
        }
        if (dialog != null && dialog.isShowing()) {
            try {
                dialog.dismiss();
            } catch (Throwable unused) {
            }
        }
        com.luutinhit.launcher6.leftpage.widgets.r.f18953h = null;
        WeakReference weakReference3 = com.luutinhit.launcher6.leftpage.widgets.r.f18952f;
        if (weakReference3 != null) {
            dialog2 = (Dialog) weakReference3.get();
        } else {
            dialog2 = null;
        }
        if (dialog2 != null && dialog2.isShowing()) {
            try {
                dialog2.dismiss();
            } catch (Throwable unused2) {
            }
        }
        com.luutinhit.launcher6.leftpage.widgets.r.f18952f = null;
        WeakReference weakReference4 = com.luutinhit.launcher6.leftpage.widgets.r.f18956k;
        if (weakReference4 != null) {
            dialog3 = (Dialog) weakReference4.get();
        } else {
            dialog3 = null;
        }
        if (dialog3 != null && dialog3.isShowing()) {
            try {
                dialog3.dismiss();
            } catch (Throwable unused3) {
            }
        }
        com.luutinhit.launcher6.leftpage.widgets.r.f18956k = null;
        I3.j jVar = this.mEditWidgetLabelDialog;
        if (jVar != null) {
            if (jVar.isShowing()) {
                this.mEditWidgetLabelDialog.dismiss();
            }
            this.mEditWidgetLabelDialog = null;
        }
        n3.j jVar2 = this.mEditMenu;
        if (jVar2 != null) {
            jVar2.removeCallbacks(jVar2.f23191i1);
            jVar2.o0();
            jVar2.f23202v1 = false;
            jVar2.w1 = false;
            jVar2.f23204y1 = false;
            jVar2.t0();
            jVar2.f23193l1 = true;
            n3.g gVar = jVar2.f23183b1;
            if (gVar != null) {
                gVar.setScaleX(1.0f);
                jVar2.f23183b1.setScaleY(1.0f);
                jVar2.f23183b1.setAlpha(1.0f);
            }
            jVar2.x0();
            jVar2.f23150C1 = null;
            jVar2.p0();
            w3.k0 k0Var = jVar2.f23165R0;
            if (k0Var != null && jVar2.f23181a1) {
                k0Var.l(jVar2);
                jVar2.f23181a1 = false;
            }
            jVar2.f23187d2 = null;
            if (jVar2.getParent() != null) {
                jVar2.q0();
            }
            jVar2.M();
            this.mEditMenu = null;
        }
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.mFloatingMenu;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e != null) {
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.removeCallbacks(sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24181v1);
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.w1++;
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24180u1.removeCallbacksAndMessages(null);
            C2133c c2133c = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24178s1;
            if (c2133c != null) {
                c2133c.e();
            }
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.k0();
            w3.k0 k0Var2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24155R0;
            if (k0Var2 != null && sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24163a1) {
                k0Var2.l(sharedPreferencesOnSharedPreferenceChangeListenerC2135e);
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24163a1 = false;
            }
            C2136f c2136f = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24170i1;
            if (c2136f != null) {
                c2136f.setOnClickListener(null);
                c2136f.f24185k.setImageDrawable(null);
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24170i1 = null;
            }
            int i6 = 0;
            while (true) {
                C2136f[] c2136fArr = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.j1;
                if (i6 >= c2136fArr.length) {
                    break;
                }
                C2136f c2136f2 = c2136fArr[i6];
                if (c2136f2 != null) {
                    c2136f2.setOnClickListener(null);
                    c2136f2.f24185k.setImageDrawable(null);
                    c2136fArr[i6] = null;
                }
                i6++;
            }
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24184z1 = null;
            if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getParent() != null) {
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.l0();
            }
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.M();
            this.mFloatingMenu = null;
        }
        SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.mCustomizeColorApp;
        if (slidingUpCustomizeColorIconStyle != null) {
            if (slidingUpCustomizeColorIconStyle.f18160D0) {
                slidingUpCustomizeColorIconStyle.removeCallbacks(slidingUpCustomizeColorIconStyle.f18163G0);
                slidingUpCustomizeColorIconStyle.f18160D0 = false;
            }
            slidingUpCustomizeColorIconStyle.x();
            slidingUpCustomizeColorIconStyle.y();
            slidingUpCustomizeColorIconStyle.B();
            C1963k c1963k = slidingUpCustomizeColorIconStyle.f18162F0;
            if (c1963k != null) {
                c1963k.a();
                slidingUpCustomizeColorIconStyle.f18162F0 = null;
            }
            CustomizeGlassCardView customizeGlassCardView = slidingUpCustomizeColorIconStyle.f18167b0;
            if (customizeGlassCardView != null) {
                customizeGlassCardView.M();
            }
            this.mCustomizeColorApp = null;
        }
        this.mStyleSyncSeq++;
        this.mDarkModeSyncSeq++;
        if (this.mOverlayPipelineWarmupIdleHandler != null) {
            Looper.myQueue().removeIdleHandler(this.mOverlayPipelineWarmupIdleHandler);
            this.mOverlayPipelineWarmupIdleHandler = null;
        }
        this.mHandler.removeMessages(1);
        this.mHandler.removeMessages(0);
        this.mHandler.removeCallbacks(this.mGeometryRecreateRunnable);
        this.mPendingGeometryRecreate = false;
        DragLayer dragLayer = this.mDragLayer;
        if (dragLayer != null) {
            dragLayer.removeCallbacks(this.mDeferredTiltSensorResumeRunnable);
            this.mDragLayer.removeCallbacks(this.mDeferredWidgetResumeRunnable);
        }
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            workspace.removeCallbacks(this.mDeferredWidgetResumeRunnable);
            this.mWorkspace.removeCallbacks(this.mBuildLayersRunnable);
        }
        T1 b2 = T1.b();
        LauncherModel launcherModel = this.mModel;
        launcherModel.getClass();
        Objects.toString(this);
        WeakReference weakReference5 = launcherModel.f17141u;
        if (weakReference5 != null && weakReference5.get() == this) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            LauncherModel launcherModel2 = this.mModel;
            synchronized (launcherModel2.f17133m) {
                try {
                    RunnableC1645r2 runnableC1645r2 = launcherModel2.f17135o;
                    if (runnableC1645r2 != null) {
                        runnableC1645r2.m();
                    }
                } finally {
                }
            }
            b2.g(null);
        }
        if (b2.g.get() == this) {
            b2.g = new WeakReference(null);
        }
        V1 v12 = this.mAppWidgetHost;
        if (v12 != null) {
            try {
                if (z5) {
                    v12.stopListening();
                } else {
                    v12.a();
                }
            } catch (Throwable unused4) {
            }
        }
        this.mIsListening = false;
        this.mAppWidgetHost = null;
        this.mWidgetsToAdvance.clear();
        TextKeyListener.getInstance().release();
        C1957e c1957e = this.mLiquidGlassBackdropManager;
        if (c1957e != null) {
            c1957e.e(z5);
            this.mLiquidGlassBackdropManager = null;
        }
        C1893f c1893f = this.mBlurWallpaperProvider;
        if (c1893f != null) {
            InterfaceC1892e interfaceC1892e = this.mBlurWallpaperListener;
            if (interfaceC1892e != null) {
                c1893f.u(interfaceC1892e);
                this.mBlurWallpaperListener = null;
            }
            C1893f c1893f2 = this.mBlurWallpaperProvider;
            c1893f2.f22323o = true;
            c1893f2.f22314d.clear();
            c1893f2.g = null;
            c1893f2.f22316h = null;
            c1893f2.f22317i = null;
            c1893f2.f22315f.shutdown();
            this.mBlurWallpaperProvider = null;
        }
        unregisterReceiver(this.mCloseSystemDialogsReceiver);
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.leftPage;
        if (viewOnClickListenerC1988d != null) {
            viewOnClickListenerC1988d.D();
            this.leftPage = null;
        }
        com.luutinhit.launcher6.appslibrary.n nVar = this.appsLibraryLayout;
        if (nVar != null) {
            nVar.X();
            this.appsLibraryLayout = null;
        }
        this.mDragLayer.clearAllResizeFrames();
        ((ViewGroup) this.mWorkspace.getParent()).removeAllViews();
        this.mWorkspace.m1();
        this.mWorkspace = null;
        this.mDragController = null;
        WeakHashMap weakHashMap = S1.f17335a;
        WeakHashMap weakHashMap2 = S1.f17335a;
        Iterator it = new HashSet(weakHashMap2.keySet()).iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (animator.isRunning()) {
                animator.cancel();
            }
            weakHashMap2.remove(animator);
        }
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.onDestroy();
        }
        this.mTinyDB.l(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mVisible = false;
        if (this.mAttached) {
            unregisterReceiver(this.mReceiver);
            this.mAttached = false;
        }
        updateAutoAdvanceState();
    }

    public void onDragStarted(View view) {
        Objects.toString(view);
        if (isOnCustomContent()) {
            moveWorkspaceToDefaultScreen();
        }
    }

    public void onFloatingMenuClosed() {
        BlurScreenLayout blurScreenLayout = this.mFloatingBackgroundView;
        if (blurScreenLayout != null) {
            if (blurScreenLayout.t() || this.mFloatingBackgroundView.getParent() != null) {
                this.mFloatingBackgroundView.r(0, true);
            }
        }
    }

    public void onFolderCloseAnimationFinished() {
        BlurScreenLayout blurScreenLayout = this.mBlurBackgroundView;
        if (blurScreenLayout != null && blurScreenLayout.t()) {
            this.mBlurBackgroundView.r(0, false);
        }
    }

    public void onInteractionBegin() {
    }

    public void onInteractionEnd() {
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.i();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        boolean z5;
        SpannableStringBuilder spannableStringBuilder;
        Objects.toString(keyEvent);
        int unicodeChar = keyEvent.getUnicodeChar();
        boolean onKeyDown = super.onKeyDown(i6, keyEvent);
        if (unicodeChar > 0 && !Character.isWhitespace(unicodeChar)) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!onKeyDown && !((InputMethodManager) getSystemService("input_method")).isFullscreenMode() && z5 && TextKeyListener.getInstance().onKeyDown(this.mWorkspace, this.mDefaultKeySsb, i6, keyEvent) && (spannableStringBuilder = this.mDefaultKeySsb) != null && spannableStringBuilder.length() > 0) {
            return onSearchRequested();
        }
        if (i6 == 82 && keyEvent.isLongPress()) {
            return true;
        }
        return onKeyDown;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        if (i6 == 82) {
            if (!isOnCustomContent() && !this.mDragController.f17973f) {
                closeFolder();
                this.mWorkspace.f17487b1.getDragLayer().clearAllResizeFrames();
                if (this.mState == Q1.f17308l && !this.mWorkspace.d1()) {
                    this.mWorkspace.getClass();
                    ViewGroup ensureOverviewPanel = ensureOverviewPanel();
                    if (ensureOverviewPanel != null) {
                        ensureOverviewPanel.requestFocus();
                    }
                    showOverviewMode(true, true);
                }
            }
            return true;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1665w2
    public void onLauncherProviderChange() {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        View view2;
        J j6;
        boolean z5;
        boolean z6;
        Objects.toString(view);
        Objects.toString(this.mState);
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (isDraggingEnabled() && !isWorkspaceLocked() && this.mState == Q1.f17308l && !isOpeningSearchView()) {
            if (view instanceof Workspace) {
                if (!this.mWorkspace.d1()) {
                    if (this.mWorkspace.f17220O != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z6) {
                        showOverviewMode(true);
                        this.mWorkspace.performHapticFeedback(0, 1);
                        return true;
                    }
                }
            } else {
                if (!this.mIsShaking && !this.showingFloatingMenu && ((view instanceof BubbleTextView) || (view instanceof C1553a2))) {
                    vibrate();
                    openFloatingMenu(view);
                    return true;
                }
                closeFloatingMenu();
                if (view instanceof BubbleTextView) {
                    ((BubbleTextView) view).f16589i1.b(8, false);
                } else if (view instanceof C1553a2) {
                    DeleteCircleView deleteCircleView = ((C1553a2) view).f17569r;
                    Objects.toString(deleteCircleView);
                    if (deleteCircleView != null) {
                        deleteCircleView.b(8, false);
                    }
                }
                Object tag = view.getTag();
                if (tag instanceof AbstractC1584i1) {
                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) tag;
                    if (this.mIsShaking) {
                        J j7 = new J(view, abstractC1584i1);
                        Z();
                        j6 = j7;
                        view2 = view;
                    } else {
                        onShakingAllApps();
                        return true;
                    }
                } else {
                    view2 = null;
                    j6 = null;
                }
                boolean isHotseatLayout = isHotseatLayout(view);
                if (!this.mDragController.f17973f) {
                    if (view2 == null) {
                        this.mWorkspace.performHapticFeedback(0, 1);
                        if (this.mWorkspace.d1()) {
                            this.mWorkspace.r0(view);
                            return true;
                        }
                        showOverviewMode(true);
                        return true;
                    }
                    if (isHotseatLayout) {
                        Hotseat hotseat = this.mHotseat;
                        int i6 = j6.f17065b;
                        hotseat.getClass();
                        if (isAllAppsButtonRank(i6)) {
                            z5 = true;
                            if (!(view2 instanceof Folder) && !z5) {
                                Workspace workspace = this.mWorkspace;
                                workspace.getClass();
                                Objects.toString(j6);
                                workspace.x(j6, false);
                                return true;
                            }
                        }
                    }
                    z5 = false;
                    if (!(view2 instanceof Folder)) {
                        Workspace workspace2 = this.mWorkspace;
                        workspace2.getClass();
                        Objects.toString(j6);
                        workspace2.x(j6, false);
                        return true;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void onLongClickAllAppsButton(View view) {
        Objects.toString(view);
        if (!isAppsViewVisible()) {
            showAppsView(true, false, true, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00fa, code lost:
    
        r10 = r9.getRootWindowInsets();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0108, code lost:
    
        if (r10 == false) goto L248;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNewIntent(Intent intent) {
        boolean z5;
        boolean z6;
        Launcher launcher;
        DragLayer dragLayer;
        IBinder iBinder;
        WidgetsContainerView widgetsContainerView;
        RecyclerView recyclerView;
        WindowInsets rootWindowInsets;
        int ime;
        boolean isVisible;
        C2200w c2200w;
        Bundle bundleExtra;
        D2 d22 = this.mStateTransitionAnimation;
        ViewTreeObserverOnGlobalLayoutListenerC2202y viewTreeObserverOnGlobalLayoutListenerC2202y = null;
        if (d22 != null) {
            if (intent != null && "android.intent.action.MAIN".equals(intent.getAction())) {
                d22.f16694r = SystemClock.uptimeMillis();
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                C2198u c2198u = C2200w.f24906c;
                if (i6 >= 30 && intent != null && "android.intent.action.MAIN".equals(intent.getAction())) {
                    try {
                        bundleExtra = intent.getBundleExtra("gesture_nav_contract_v1");
                    } catch (Throwable unused) {
                    }
                    if (bundleExtra != null) {
                        intent.removeExtra("gesture_nav_contract_v1");
                        Parcelable parcelable = bundleExtra.getParcelable("android.intent.extra.COMPONENT_NAME");
                        Parcelable parcelable2 = bundleExtra.getParcelable("android.intent.extra.USER");
                        Parcelable parcelable3 = bundleExtra.getParcelable("android.intent.extra.REMOTE_CALLBACK");
                        if (parcelable instanceof ComponentName) {
                            ComponentName componentName = (ComponentName) parcelable;
                            if ((parcelable2 instanceof UserHandle) && (parcelable3 instanceof Message)) {
                                Message message = (Message) parcelable3;
                                if (message.replyTo != null) {
                                    c2200w = new C2200w(componentName, message);
                                    if (c2200w != null) {
                                        d22.f16676A = c2200w;
                                    }
                                }
                            }
                        }
                    }
                }
                c2200w = null;
                if (c2200w != null) {
                }
            }
        }
        super.onNewIntent(intent);
        applyNavigationBarVisibility(false);
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            Folder openFolder = workspace.getOpenFolder();
            if (this.mHasFocus && (intent.getFlags() & 4194304) != 4194304) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean equals = "android.intent.action.MAIN".equals(intent.getAction());
            Q1 q12 = Q1.f17308l;
            if (equals) {
                closeSystemDialogs();
                this.mWorkspace.f17487b1.getDragLayer().clearAllResizeFrames();
                closeWidgetConfigOverlay(z5);
                closeFolder(z5);
                exitSpringLoadedDragMode();
                SearchViewLayout searchViewLayout = this.mSearchView;
                if (searchViewLayout != null && searchViewLayout.H()) {
                    this.mSearchView.y();
                }
                if (isOpeningFloatingMenu()) {
                    closeFloatingMenuImmediate();
                }
                if (isOpeningEditMenu() || this.showingEditMenu) {
                    closeEditMenuImmediate();
                }
                if (z5) {
                    showWorkspace(true);
                } else {
                    this.mOnResumeState = q12;
                }
                View peekDecorView = getWindow().peekDecorView();
                if (peekDecorView != null && peekDecorView.getWindowToken() != null) {
                    if (Build.VERSION.SDK_INT >= 30 && rootWindowInsets != null) {
                        ime = WindowInsets.Type.ime();
                        isVisible = rootWindowInsets.isVisible(ime);
                    }
                    InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(peekDecorView.getWindowToken(), 0);
                    }
                }
                if (!z5 && (widgetsContainerView = this.mWidgetsView) != null && (recyclerView = widgetsContainerView.f19409c0) != null && recyclerView.getAdapter() != null) {
                    widgetsContainerView.f19409c0.p0(0);
                }
                InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
                if (interfaceC1569e2 != null) {
                    interfaceC1569e2.x();
                }
            }
            D2 d23 = this.mStateTransitionAnimation;
            if (d23 != null && Build.VERSION.SDK_INT >= 30 && d23.f16676A != null && (launcher = d23.f16679a) != null && !launcher.isFinishing() && !launcher.isDestroyed() && (dragLayer = launcher.getDragLayer()) != null && dragLayer.isAttachedToWindow() && dragLayer.getWidth() > 0 && dragLayer.getHeight() > 0) {
                C2200w c2200w2 = d23.f16676A;
                d23.f16676A = null;
                d23.a();
                d23.f16687k = c2200w2.f24907a;
                View o5 = d23.o(dragLayer, d23.f16681c);
                if (o5 != null) {
                    boolean z7 = d23.f16691o;
                    int i7 = ViewTreeObserverOnGlobalLayoutListenerC2202y.f24911D;
                    if (!o5.isAttachedToWindow() || o5.getWidth() <= 0 || o5.getHeight() <= 0) {
                        z6 = equals;
                    } else {
                        ViewTreeObserverOnGlobalLayoutListenerC2202y viewTreeObserverOnGlobalLayoutListenerC2202y2 = new ViewTreeObserverOnGlobalLayoutListenerC2202y(launcher);
                        int[] iArr = viewTreeObserverOnGlobalLayoutListenerC2202y2.f24920p;
                        viewTreeObserverOnGlobalLayoutListenerC2202y2.f24922r = o5;
                        viewTreeObserverOnGlobalLayoutListenerC2202y2.f24923s = z7;
                        viewTreeObserverOnGlobalLayoutListenerC2202y2.f24924t = o5.getAlpha();
                        viewTreeObserverOnGlobalLayoutListenerC2202y2.f24925u = c2200w2;
                        try {
                            viewTreeObserverOnGlobalLayoutListenerC2202y2.a();
                            RectF rectF = viewTreeObserverOnGlobalLayoutListenerC2202y2.f24917m;
                            if (rectF.isEmpty()) {
                                z6 = equals;
                            } else {
                                int max = Math.max(1, Math.round(rectF.width()));
                                int max2 = Math.max(1, Math.round(rectF.height()));
                                SurfaceView surfaceView = viewTreeObserverOnGlobalLayoutListenerC2202y2.f24916l;
                                z6 = equals;
                                try {
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) surfaceView.getLayoutParams();
                                    layoutParams.width = max;
                                    layoutParams.height = max2;
                                    surfaceView.setLayoutParams(layoutParams);
                                    if (launcher.getWindow() != null) {
                                        iBinder = launcher.getWindow().getAttributes().token;
                                    } else {
                                        iBinder = null;
                                    }
                                    if (iBinder != null) {
                                        WindowManager windowManager = launcher.getWindowManager();
                                        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(max, max2, Math.round(rectF.left), Math.round(rectF.top), ACTIVITY_START_DELAY, 536, -3);
                                        layoutParams2.token = iBinder;
                                        layoutParams2.gravity = 8388659;
                                        windowManager.addView(viewTreeObserverOnGlobalLayoutListenerC2202y2, layoutParams2);
                                        viewTreeObserverOnGlobalLayoutListenerC2202y2.f24926v = windowManager;
                                        viewTreeObserverOnGlobalLayoutListenerC2202y2.f24927w = true;
                                    } else {
                                        DragLayer.LayoutParams layoutParams3 = new DragLayer.LayoutParams(max, max2);
                                        layoutParams3.f16730d = true;
                                        layoutParams3.f17549a = true;
                                        dragLayer.getLocationOnScreen(iArr);
                                        layoutParams3.f16728b = Math.round(rectF.left - iArr[0]);
                                        layoutParams3.f16729c = Math.round(rectF.top - iArr[1]);
                                        dragLayer.addView(viewTreeObserverOnGlobalLayoutListenerC2202y2, layoutParams3);
                                    }
                                    if (z7) {
                                        o5.setAlpha(0.0f);
                                    }
                                    viewTreeObserverOnGlobalLayoutListenerC2202y2.postDelayed(viewTreeObserverOnGlobalLayoutListenerC2202y2.f24914C, 850L);
                                    viewTreeObserverOnGlobalLayoutListenerC2202y = viewTreeObserverOnGlobalLayoutListenerC2202y2;
                                } catch (Throwable unused2) {
                                    if (!viewTreeObserverOnGlobalLayoutListenerC2202y2.f24912A) {
                                        viewTreeObserverOnGlobalLayoutListenerC2202y2.f24930z = true;
                                        viewTreeObserverOnGlobalLayoutListenerC2202y2.g();
                                    }
                                    viewTreeObserverOnGlobalLayoutListenerC2202y = null;
                                    if (viewTreeObserverOnGlobalLayoutListenerC2202y != null) {
                                    }
                                    if (!z6) {
                                    }
                                    cancelShakingAnimation();
                                }
                            }
                        } catch (Throwable unused3) {
                            z6 = equals;
                        }
                        if (viewTreeObserverOnGlobalLayoutListenerC2202y != null) {
                            d23.f16677B = viewTreeObserverOnGlobalLayoutListenerC2202y;
                            d23.d();
                            d23.k();
                        }
                        if (!z6 && !this.mIsShaking) {
                            if (z5 && this.mState == q12) {
                                Workspace workspace2 = this.mWorkspace;
                                if (workspace2.f17220O == 0 && openFolder == null) {
                                    this.mMoveToDefaultScreenFromNewIntent = true;
                                    workspace2.post(new RunnableC1664w1(this, 1));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        cancelShakingAnimation();
                    }
                    viewTreeObserverOnGlobalLayoutListenerC2202y = null;
                    if (viewTreeObserverOnGlobalLayoutListenerC2202y != null) {
                    }
                    if (!z6) {
                    }
                    cancelShakingAnimation();
                }
            }
            z6 = equals;
            if (!z6) {
            }
            cancelShakingAnimation();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void onPageBoundSynchronously(int i6) {
        this.mSynchronouslyBoundPages.add(Integer.valueOf(i6));
    }

    @Override // com.luutinhit.launcher6.N2
    public void onPageSwitch(View view, int i6) {
        Objects.toString(view);
    }

    @Override // android.app.Activity
    public void onPause() {
        if (this.mIsDuplicateInstance) {
            super.onPause();
            return;
        }
        D2 d22 = this.mStateTransitionAnimation;
        if (d22 != null) {
            d22.f16676A = null;
            d22.a();
            if (d22.f16693q || d22.f16690n) {
                d22.c();
            }
        }
        closeWidgetConfigOverlay(false);
        InstallShortcutReceiver.f17063c = true;
        super.onPause();
        this.mPaused = true;
        DragLayer dragLayer = this.mDragLayer;
        if (dragLayer != null) {
            dragLayer.removeCallbacks(this.mDeferredTiltSensorResumeRunnable);
            this.mDragLayer.removeCallbacks(this.mDeferredWidgetResumeRunnable);
        }
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            workspace.removeCallbacks(this.mDeferredWidgetResumeRunnable);
        }
        f0(false);
        this.mDragController.a();
        this.mDragController.f17989w = -1L;
        if (this.mWorkspace.getCustomContentCallbacks() != null) {
            this.mWorkspace.getCustomContentCallbacks().i();
        }
        if (this.mWorkspace.getRightCustomContentCallbacks() != null) {
            this.mWorkspace.getRightCustomContentCallbacks().i();
        }
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.onPause();
        }
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        Objects.toString(bundle);
        super.onPostCreate(bundle);
        T();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        Objects.toString(menu);
        super.onPrepareOptionsMenu(menu);
        return false;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        P1 p12;
        View view;
        if (i6 == 13 && (p12 = sPendingAddItem) != null && p12.f17268a == 13) {
            CellLayout cellLayout = getCellLayout(p12.f17270c, p12.f17271d);
            if (cellLayout != null) {
                P1 p13 = sPendingAddItem;
                view = cellLayout.f16637M.e(p13.e, p13.f17272f);
            } else {
                view = null;
            }
            Intent intent = sPendingAddItem.f17269b;
            sPendingAddItem = null;
            if (iArr.length > 0 && iArr[0] == 0) {
                startActivitySafely(view, intent, null);
            } else {
                Toast.makeText(this, getString(R.string.msg_no_phone_permission, getString(R.string.app_name)), 0).show();
            }
        }
        X(false);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        Objects.toString(bundle);
        try {
            super.onRestoreInstanceState(bundle);
            Workspace workspace = this.mWorkspace;
            if (workspace != null) {
                int numLeftCustomPages = workspace.getNumLeftCustomPages();
                ArrayList<Integer> arrayList = this.mSynchronouslyBoundPages;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Integer num = arrayList.get(i6);
                    i6++;
                    this.mWorkspace.s1(num.intValue() + numLeftCustomPages);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        boolean z5;
        boolean z6;
        boolean z7;
        View.OnClickListener pageIndicatorClickListener;
        if (this.mIsDuplicateInstance) {
            super.onResume();
            return;
        }
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.v();
        }
        super.onResume();
        if (!syncGeometryForConfigOrResume(null)) {
            applyNavigationBarVisibility(false);
            syncAutoDarkModeIfNeeded();
            updateLiquidGlassBackdrop();
            Q1 q12 = this.mOnResumeState;
            if (q12 == Q1.f17308l) {
                showWorkspace(false);
            } else if (q12 == Q1.f17309m) {
                if (this.mWaitingForResume != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                showAppsView(false, false, !z5, false);
            }
            this.mOnResumeState = Q1.f17307k;
            this.mPaused = false;
            D2 d22 = this.mStateTransitionAnimation;
            if (d22 != null && (d22.f16689m || d22.f16690n || d22.f16693q || d22.l())) {
                DragLayer dragLayer = this.mDragLayer;
                if (dragLayer != null) {
                    dragLayer.removeCallbacks(this.mDeferredTiltSensorResumeRunnable);
                    this.mDragLayer.postDelayed(this.mDeferredTiltSensorResumeRunnable, 320L);
                }
            } else {
                f0(true);
            }
            if (this.mRestoring || this.mOnResumeNeedsLoad) {
                boolean isWorkspaceLocked = isWorkspaceLocked();
                this.mWorkspaceLoading = true;
                if (isWorkspaceLocked != isWorkspaceLocked()) {
                    onWorkspaceLockedChanged();
                }
                this.mBindOnResumeCallbacks.clear();
                this.mModel.C(-1001, 0);
                this.mRestoring = false;
                this.mOnResumeNeedsLoad = false;
            }
            if (this.mBindOnResumeCallbacks.size() > 0) {
                for (int i6 = 0; i6 < this.mBindOnResumeCallbacks.size(); i6++) {
                    this.mBindOnResumeCallbacks.get(i6).run();
                }
                this.mBindOnResumeCallbacks.clear();
            }
            if (this.mOnResumeCallbacks.size() > 0) {
                for (int i7 = 0; i7 < this.mOnResumeCallbacks.size(); i7++) {
                    this.mOnResumeCallbacks.get(i7).run();
                }
                this.mOnResumeCallbacks.clear();
            }
            this.mWaitingForResume = null;
            int i8 = getResources().getConfiguration().orientation;
            if (!isWorkspaceLoading() && this.mLastResumedOrientation != i8) {
                getWorkspace().l1();
                this.mLastResumedOrientation = i8;
            }
            if (this.leftPage != null && isOpeningLeftPage() && this.mWorkspace.getCustomContentCallbacks() != null && !this.mMoveToDefaultScreenFromNewIntent && this.mWorkspace.e1()) {
                this.mWorkspace.getCustomContentCallbacks().g(true);
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.appsLibraryLayout != null && isOpeningAppsLibrary() && this.mWorkspace.getRightCustomContentCallbacks() != null && !this.mMoveToDefaultScreenFromNewIntent) {
                this.mWorkspace.getRightCustomContentCallbacks().g(true);
            }
            this.mMoveToDefaultScreenFromNewIntent = false;
            updateInteraction(t3.f19136l, this.mWorkspace.getState());
            Workspace workspace = this.mWorkspace;
            if (workspace.getPageIndicator() != null && (pageIndicatorClickListener = workspace.getPageIndicatorClickListener()) != null) {
                workspace.getPageIndicator().setOnClickListener(pageIndicatorClickListener);
            }
            T1 b2 = T1.b();
            boolean z8 = b2.f17368d;
            b2.f17368d = false;
            if (z8) {
                f3.f18262o.execute(new RunnableC1668x1(9, workspace));
            }
            if (z8 || !workspace.f17478U1) {
                workspace.f17508z0.getWallpaperInfo();
                workspace.f17478U1 = true;
            }
            X(z6);
            if (!AppSuggestionsWidget.m1.isEmpty()) {
                if (System.currentTimeMillis() - AppSuggestionsWidget.f18480o1 < 1500) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (AppSuggestionsWidget.f18483r1 || AppSuggestionsWidget.f18479n1 == null || !z7) {
                    if (AppSuggestionsWidget.P0()) {
                        AppSuggestionsWidget.W0(180L, AppSuggestionsWidget.f18483r1);
                    } else {
                        AppSuggestionsWidget.f18483r1 = true;
                    }
                }
            }
            if (!isWorkspaceLoading()) {
                InstallShortcutReceiver.f17063c = false;
                if (InstallShortcutReceiver.f17062b) {
                    InstallShortcutReceiver.c(this);
                }
            }
            InterfaceC1569e2 interfaceC1569e22 = this.mLauncherCallbacks;
            if (interfaceC1569e22 != null) {
                interfaceC1569e22.onResume();
            }
        }
    }

    @Override // android.app.Activity
    public Object onRetainNonConfigurationInstance() {
        LauncherModel launcherModel = this.mModel;
        launcherModel.getClass();
        Objects.toString(this);
        WeakReference weakReference = launcherModel.f17141u;
        if (weakReference != null && weakReference.get() == this) {
            LauncherModel launcherModel2 = this.mModel;
            synchronized (launcherModel2.f17133m) {
                try {
                    RunnableC1645r2 runnableC1645r2 = launcherModel2.f17135o;
                    if (runnableC1645r2 != null) {
                        runnableC1645r2.m();
                    }
                } finally {
                }
            }
        }
        return Boolean.TRUE;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Bundle bundle2;
        Objects.toString(bundle);
        if (isWorkspaceLoading() && (bundle2 = this.mSavedState) != null) {
            bundle.putAll(bundle2);
            return;
        }
        if (this.mWorkspace.getChildCount() > 0) {
            bundle.putInt(RUNTIME_STATE_CURRENT_SCREEN, this.mWorkspace.getCurrentPageOffsetFromCustomContent());
        }
        super.onSaveInstanceState(bundle);
        bundle.putInt(RUNTIME_STATE, this.mState.ordinal());
        closeFolder(false);
        Q2 q22 = this.mPendingAddInfo;
        long j6 = q22.f18359m;
        if (j6 != -1 && q22.f18360n > -1 && this.mWaitingForResult) {
            bundle.putLong(RUNTIME_STATE_PENDING_ADD_CONTAINER, j6);
            bundle.putLong(RUNTIME_STATE_PENDING_ADD_SCREEN, this.mPendingAddInfo.f18360n);
            bundle.putInt(RUNTIME_STATE_PENDING_ADD_CELL_X, this.mPendingAddInfo.f18361o);
            bundle.putInt(RUNTIME_STATE_PENDING_ADD_CELL_Y, this.mPendingAddInfo.f18362p);
            bundle.putInt(RUNTIME_STATE_PENDING_ADD_SPAN_X, this.mPendingAddInfo.f18363q);
            bundle.putInt(RUNTIME_STATE_PENDING_ADD_SPAN_Y, this.mPendingAddInfo.f18364r);
            bundle.putParcelable(RUNTIME_STATE_PENDING_ADD_COMPONENT, this.mPendingAddInfo.f17314B);
            bundle.putParcelable(RUNTIME_STATE_PENDING_ADD_WIDGET_INFO, this.mPendingAddWidgetInfo);
            bundle.putInt(RUNTIME_STATE_PENDING_ADD_WIDGET_ID, this.mPendingAddWidgetId);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onSearchRequested() {
        startSearch(null, false, null, true);
        return true;
    }

    public void onSearchViewAlphaChanged(float f6) {
    }

    @Override // L3.e
    public void onSearchViewClosed(int i6) {
        this.mBlurBackgroundView.r(i6, false);
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            workspace.setTranslationY(0.0f);
            Workspace workspace2 = this.mWorkspace;
            if (workspace2.f17220O == 0 && workspace2.S()) {
                this.mWorkspace.k0();
            }
        }
        Hotseat hotseat = this.mHotseat;
        if (hotseat != null) {
            hotseat.setTranslationY(0.0f);
        }
        View view = this.mPageIndicators;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // L3.e
    public void onSearchViewOpened() {
    }

    @Override // L3.e
    public void onSearchViewTranslationYChanged(float f6) {
        if (this.isRenderEffectSupport || f6 == 0.0f) {
            Workspace workspace = this.mWorkspace;
            if (workspace != null) {
                workspace.setTranslationY(f6);
            }
            Hotseat hotseat = this.mHotseat;
            if (hotseat != null) {
                hotseat.setTranslationY(f6);
            }
            View view = this.mPageIndicators;
            if (view != null) {
                view.setTranslationY(f6);
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1665w2
    public void onSettingsChanged(String str, boolean z5) {
        boolean z6;
        if ("pref_allowRotation".equals(str)) {
            if (z5 && C1555b0.j(this)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.mRotationEnabled = z6;
            if (!waitUntilResume(this.mUpdateOrientationRunnable, true)) {
                this.mUpdateOrientationRunnable.run();
            }
        }
    }

    @Override // t3.InterfaceC2134d
    public void onShakingAllApps() {
        if (!this.mIsShaking) {
            this.mIsShaking = true;
            int i6 = 0;
            f0(false);
            if (this.mWorkspace != null) {
                if (isOpeningFolder()) {
                    this.mWorkspace.getOpenFolder().U();
                }
                updateEditActionButtonsTheme();
                this.mAddWidgets.setVisibility(0);
                this.mAddWidgetsDone.setVisibility(0);
                ArrayList<V2> allShortcutAndWidgetContainers = this.mWorkspace.getAllShortcutAndWidgetContainers();
                int size = allShortcutAndWidgetContainers.size();
                while (i6 < size) {
                    V2 v22 = allShortcutAndWidgetContainers.get(i6);
                    i6++;
                    v22.p();
                }
                this.mWorkspace.getPageIndicator().k0();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        char c6;
        if (str != null) {
            switch (str.hashCode()) {
                case -2021085111:
                    if (str.equals("unlock_animation")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1852293940:
                    if (str.equals("dark_mode")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1547009625:
                    if (str.equals("app_library_dialog_guide")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -426605048:
                    if (str.equals("open_close_animation")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -356401328:
                    if (str.equals("iphone_8_style")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 155452721:
                    if (str.equals("hide_navigation")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 543035273:
                    if (str.equals("auto_rearrange")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 655582788:
                    if (str.equals("marginHotseat")) {
                        c6 = 7;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1101356957:
                    if (str.equals("preference_liquid_glass")) {
                        c6 = '\b';
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    this.isUnlockAnim = sharedPreferences.getBoolean(str, true);
                    return;
                case 1:
                    if (!this.mApplyingDarkModeInternal) {
                        applyDarkModeSmooth(sharedPreferences.getBoolean(str, false), false);
                        return;
                    }
                    return;
                case 2:
                    this.isShowAppsLibraryGuide = sharedPreferences.getBoolean(str, false);
                    return;
                case 3:
                    this.isOpenCloseAnim = sharedPreferences.getBoolean(str, true);
                    return;
                case 4:
                    Hotseat hotseat = this.mHotseat;
                    if (hotseat != null) {
                        hotseat.setIphone8Style(sharedPreferences.getBoolean(str, false));
                        return;
                    }
                    return;
                case 5:
                    boolean z5 = sharedPreferences.getBoolean(str, true);
                    this.isHideNavigation = z5;
                    this.mAppliedHideNavState = -1;
                    C1555b0 c1555b0 = this.mDeviceProfile;
                    if (c1555b0 != null) {
                        c1555b0.f17796a.f18298x = z5;
                    }
                    applyNavigationBarVisibility(true);
                    Hotseat hotseat2 = this.mHotseat;
                    if (hotseat2 != null) {
                        hotseat2.i0();
                        return;
                    }
                    return;
                case 6:
                    boolean z6 = sharedPreferences.getBoolean(str, false);
                    this.autoRearrange = z6;
                    if (z6) {
                        rearrangeApps(true);
                        return;
                    }
                    return;
                case 7:
                    C1555b0 c1555b02 = this.mDeviceProfile;
                    if (c1555b02 != null) {
                        c1555b02.f17786Q = sharedPreferences.getBoolean(str, false);
                    }
                    Hotseat hotseat3 = this.mHotseat;
                    if (hotseat3 != null) {
                        hotseat3.i0();
                        return;
                    }
                    return;
                case '\b':
                    boolean z7 = sharedPreferences.getBoolean(str, com.bumptech.glide.e.L(this));
                    isUseLiquidGlass = z7;
                    if (!z7) {
                        com.luutinhit.launcher6.leftpage.widgets.r.j(false);
                        if (sharedPreferences.getBoolean("preference_weather_widget_liquid_glass", false) || sharedPreferences.getInt("preference_glass_style", 0) == 0) {
                            sharedPreferences.edit().putBoolean("preference_weather_widget_liquid_glass", false).putInt("preference_glass_style", 1).apply();
                        }
                    }
                    w3.P.i(this);
                    syncAllSurfacesLiquidGlassState();
                    return;
                default:
                    return;
            }
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (!this.mIsDuplicateInstance) {
            applyNavigationBarVisibility(false);
            C1663w0.f19363r = true;
            InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
            if (interfaceC1569e2 != null) {
                interfaceC1569e2.b();
            }
            T();
            V1 v12 = this.mAppWidgetHost;
            if (v12 != null && (!this.mIsListening || !v12.f17386d)) {
                try {
                    this.mAppWidgetHost.startListening();
                    this.mIsListening = this.mAppWidgetHost.f17386d;
                } catch (Throwable unused) {
                    this.mIsListening = false;
                }
            }
            if (f3.f18261n && !isWorkspaceLoading()) {
                NotificationListener.f20329o = this.mNotificationChangedListener;
            }
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.mIsDuplicateInstance) {
            return;
        }
        C1663w0.f19363r = false;
        D2 d22 = this.mStateTransitionAnimation;
        if (d22 != null) {
            d22.f16676A = null;
            d22.a();
            d22.c();
        }
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.a();
        }
        SearchViewLayout searchViewLayout = this.mSearchView;
        if (searchViewLayout != null && searchViewLayout.H()) {
            this.mSearchView.y();
        }
        if (isOpeningFloatingMenu()) {
            closeFloatingMenuImmediate();
        }
        if (isOpeningEditMenu() || this.showingEditMenu) {
            closeEditMenuImmediate();
        }
        closeWidgetView(false);
        closeCustomizeColorAppStyle();
        cancelShakingAnimation();
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Objects.toString(view);
        Objects.toString(motionEvent);
        return false;
    }

    public void onTouchIcon(BubbleTextView bubbleTextView, MotionEvent motionEvent) {
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if ((action == 1 || action == 3) && !isOpeningFloatingMenu()) {
                bubbleTextView.p0();
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i6) {
        l3 l3Var;
        AppTransitionOverlayView appTransitionOverlayView;
        super.onTrimMemory(i6);
        if (i6 >= 20) {
            try {
                SQLiteDatabase.releaseMemory();
                com.bumptech.glide.c.b(getApplicationContext()).e(i6);
                BlurScreenLayout blurScreenLayout = this.mBlurBackgroundView;
                if (blurScreenLayout != null && !blurScreenLayout.t() && this.mBlurBackgroundView.getAlpha() <= 0.0f) {
                    BlurScreenLayout blurScreenLayout2 = this.mBlurBackgroundView;
                    blurScreenLayout2.getClass();
                    blurScreenLayout2.E(new RunnableC1666x(blurScreenLayout2, 1));
                }
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.leftPage;
                if (viewOnClickListenerC1988d != null) {
                    viewOnClickListenerC1988d.I(i6);
                }
                WidgetsContainerView widgetsContainerView = this.mWidgetsView;
                if (widgetsContainerView != null && widgetsContainerView.getVisibility() != 0) {
                    this.mWidgetsView.A();
                }
                SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle = this.mWidgetsAppStyle;
                if (slidingUpWidgetsCellAppStyle != null && slidingUpWidgetsCellAppStyle.getVisibility() != 0) {
                    this.mWidgetsAppStyle.v();
                }
                T1 t12 = T1.f17364j;
                if (t12 != null && (l3Var = t12.f17367c) != null) {
                    if (i6 >= 20) {
                        l3Var.f18445j.post(new RunnableC1668x1(8, l3Var));
                    }
                    if (i6 == 15 || i6 >= 60) {
                        synchronized (l3Var.f18438a) {
                            l3Var.f18438a.clear();
                        }
                    }
                }
                Workspace workspace = this.mWorkspace;
                if (workspace != null) {
                    int currentPage = workspace.getCurrentPage();
                    int pageCount = this.mWorkspace.getPageCount();
                    for (int i7 = 0; i7 < pageCount; i7++) {
                        if (i7 != currentPage) {
                            View childAt = this.mWorkspace.getChildAt(i7);
                            if (childAt instanceof CellLayout) {
                                ((CellLayout) childAt).o(false);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (i6 == 15 || i6 >= 60) {
            com.bumptech.glide.c.b(getApplicationContext()).a();
            C1893f c1893f = this.mBlurWallpaperProvider;
            if (c1893f != null && (i6 == 15 || i6 >= 60)) {
                c1893f.f22317i = null;
            }
            X0 x02 = this.mIconCache;
            if (x02 != null) {
                x02.S(i6);
            }
            FastBitmapDrawable.j();
            D2 d22 = this.mStateTransitionAnimation;
            if (d22 != null && !d22.f16693q && (appTransitionOverlayView = d22.f16680b) != null) {
                appTransitionOverlayView.trimMemory();
            }
            AppsLibraryBubbleTextView.f17610M1.evictAll();
            AppsLibraryBubbleTextView.f17612P1 = null;
            AppsLibraryBubbleTextView.f17613Q1 = null;
            AppsLibraryBubbleTextView.R1 = 0;
            AppsLibraryBubbleTextView.f17614S1 = 0;
            com.luutinhit.launcher6.appslibrary.n nVar = this.appsLibraryLayout;
            if (nVar != null && i6 >= 20 && (!nVar.isShown() || nVar.getAlpha() <= 0.01f)) {
                SearchBoxBackground searchBoxBackground = nVar.f17743t;
                if (searchBoxBackground != null) {
                    searchBoxBackground.r();
                }
                RealTimeBlurView realTimeBlurView = nVar.f17742s;
                if (realTimeBlurView != null) {
                    realTimeBlurView.m(null, 0, 0, 0.0f, false);
                }
                com.luutinhit.launcher6.appslibrary.e eVar = nVar.f17728K;
                if (eVar != null) {
                    eVar.h();
                }
            }
            com.luutinhit.launcher6.leftpage.widgets.N.p(i6);
            ConcurrentHashMap concurrentHashMap = com.luutinhit.launcher6.leftpage.widgets.W.f18798a;
            if (i6 >= 60 || i6 == 15) {
                com.luutinhit.launcher6.leftpage.widgets.W.f18798a.clear();
            }
            ConcurrentHashMap concurrentHashMap2 = com.luutinhit.launcher6.leftpage.widgets.D.f18611a;
            if (i6 >= 60 || i6 == 15) {
                com.luutinhit.launcher6.leftpage.widgets.D.f18611a.clear();
            }
            String[] strArr = com.luutinhit.launcher6.leftpage.widgets.m0.f18916a;
            if (i6 >= 60 || i6 == 15) {
                com.luutinhit.launcher6.leftpage.widgets.m0.f18917b.clear();
            }
            AbstractC2185g.f(i6);
            if (Build.VERSION.SDK_INT >= 33) {
                C1953a[] c1953aArr = C1954b.f22716r1;
                for (int i8 = 0; i8 < 2; i8++) {
                    c1953aArr[i8].a();
                }
            }
            m3.l.c();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z5) {
        int i6;
        boolean z6;
        super.onWindowFocusChanged(z5);
        this.mHasFocus = z5;
        if (z5) {
            applyNavigationBarVisibility(false);
        }
        D2 d22 = this.mStateTransitionAnimation;
        if (d22 != null && z5 && (i6 = Build.VERSION.SDK_INT) >= 30) {
            ViewTreeObserverOnGlobalLayoutListenerC2202y viewTreeObserverOnGlobalLayoutListenerC2202y = d22.f16677B;
            if (AbstractC1854a.v(viewTreeObserverOnGlobalLayoutListenerC2202y) && !(z6 = viewTreeObserverOnGlobalLayoutListenerC2202y.f24912A) && !viewTreeObserverOnGlobalLayoutListenerC2202y.f24930z && !z6 && i6 < 32) {
                RunnableC2201x runnableC2201x = viewTreeObserverOnGlobalLayoutListenerC2202y.f24914C;
                viewTreeObserverOnGlobalLayoutListenerC2202y.removeCallbacks(runnableC2201x);
                viewTreeObserverOnGlobalLayoutListenerC2202y.postDelayed(runnableC2201x, 400L);
            }
        }
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.onWindowFocusChanged(z5);
        }
    }

    public void onWindowVisibilityChanged(int i6) {
        boolean z5;
        if (i6 == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.mVisible = z5;
        updateAutoAdvanceState();
        if (this.mVisible) {
            if (!this.mWorkspaceLoading && !isUseLiquidGlass && !w3.M.K()) {
                this.mWorkspace.getViewTreeObserver().addOnDrawListener(new ViewTreeObserverOnDrawListenerC1676z1(this));
            }
            SpannableStringBuilder spannableStringBuilder = this.mDefaultKeySsb;
            if (spannableStringBuilder != null) {
                spannableStringBuilder.clear();
                this.mDefaultKeySsb.clearSpans();
                Selection.setSelection(this.mDefaultKeySsb, 0);
            }
        }
    }

    public void onWorkspaceLockedChanged() {
    }

    public void openCustomizeColorAppStyle() {
        SlidingUpCustomizeColorIconStyle ensureCustomizeColorApp = ensureCustomizeColorApp();
        if (ensureCustomizeColorApp == null) {
            return;
        }
        ensureCustomizeColorApp.post(new RunnableC1641q1(this, ensureCustomizeColorApp, 0));
    }

    public void openEditMenu(View view) {
        n3.j jVar;
        SearchViewLayout searchViewLayout = this.mSearchView;
        if ((searchViewLayout == null || !searchViewLayout.H()) && (jVar = this.mEditMenu) != null) {
            this.showingEditMenu = true;
            Launcher launcher = jVar.f23163Q0;
            if (launcher != null && launcher.getDragLayer() != null && view != null) {
                launcher.getDragLayer().post(new B3.t(27, jVar, view));
            }
        }
    }

    public void openFloatingMenu(View view) {
        SearchViewLayout searchViewLayout = this.mSearchView;
        if ((searchViewLayout == null || !searchViewLayout.H()) && this.mFloatingMenu != null) {
            this.showingFloatingMenu = true;
            if (view instanceof BubbleTextView) {
                ViewParent parent = this.mFloatingBackgroundView.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(this.mFloatingBackgroundView);
                }
                this.mDragLayer.addView(this.mFloatingBackgroundView, new DragLayer.LayoutParams(-1, -1));
                SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.mFloatingMenu;
                BubbleTextView bubbleTextView = (BubbleTextView) view;
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getClass();
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e.s0(bubbleTextView);
                } else {
                    Launcher launcher = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
                    if (launcher != null && launcher.getDragLayer() != null) {
                        launcher.getDragLayer().post(new RunnableC2009d(1, sharedPreferencesOnSharedPreferenceChangeListenerC2135e, bubbleTextView));
                    }
                }
                FrameLayout frameLayout = (FrameLayout) view;
                BlurScreenLayout blurScreenLayout = this.mFloatingBackgroundView;
                if (blurScreenLayout != null) {
                    SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = this.mFloatingMenu;
                    C1592k1 c1592k1 = new C1592k1(this);
                    if (blurScreenLayout.f16552s != null) {
                        blurScreenLayout.f16535K = -1.0f;
                        blurScreenLayout.E(new RunnableC1674z(blurScreenLayout, frameLayout, c1592k1, sharedPreferencesOnSharedPreferenceChangeListenerC2135e2, 0));
                        return;
                    }
                    return;
                }
                return;
            }
            if (view instanceof C1553a2) {
                C1553a2 c1553a2 = (C1553a2) view;
                c1553a2.h(false);
                ViewParent parent2 = this.mFloatingBackgroundView.getParent();
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(this.mFloatingBackgroundView);
                }
                this.mDragLayer.addView(this.mFloatingBackgroundView, new DragLayer.LayoutParams(-1, -1));
                SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e3 = this.mFloatingMenu;
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.getClass();
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.t0(c1553a2);
                } else {
                    Launcher launcher2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e3.f24154Q0;
                    if (launcher2 != null && launcher2.getDragLayer() != null) {
                        launcher2.getDragLayer().post(new RunnableC2009d(2, sharedPreferencesOnSharedPreferenceChangeListenerC2135e3, c1553a2));
                    }
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                BlurScreenLayout blurScreenLayout2 = this.mFloatingBackgroundView;
                if (blurScreenLayout2 != null) {
                    SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e4 = this.mFloatingMenu;
                    C1592k1 c1592k12 = new C1592k1(this);
                    if (blurScreenLayout2.f16552s != null) {
                        blurScreenLayout2.f16535K = -1.0f;
                        blurScreenLayout2.E(new RunnableC1674z(blurScreenLayout2, frameLayout2, c1592k12, sharedPreferencesOnSharedPreferenceChangeListenerC2135e4, 0));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void openFolder(FolderIcon folderIcon) {
        Folder folder;
        boolean z5;
        boolean z6;
        Bitmap bitmap;
        A0 a02;
        boolean z7;
        char c6;
        boolean z8;
        float f6;
        LiquidGlassView liquidGlassView;
        ValueAnimator valueAnimator;
        Objects.toString(folderIcon);
        Folder folder2 = folderIcon.getFolder();
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            folder = workspace.getOpenFolder();
        } else {
            folder = null;
        }
        if (folder != null && folder != folder2) {
            closeFolder(folder, false);
        }
        if (folder2.getParent() == this.mDragLayer) {
            z5 = true;
        } else {
            z5 = false;
        }
        P0 p02 = folder2.f16873s;
        p02.f17266C = true;
        ((L) folderIcon.getLayoutParams()).f17106j = false;
        if (p02.f18359m == -101 && folderIcon.getParent() != null) {
            ViewParent parent = folderIcon.getParent().getParent();
            if (parent instanceof CellLayout) {
                CellLayout cellLayout = (CellLayout) parent;
                L l2 = (L) folderIcon.getLayoutParams();
                int i6 = l2.f17099a;
                int i7 = l2.f17100b;
                int[] iArr = cellLayout.f16626B;
                iArr[0] = i6;
                iArr[1] = i7;
                cellLayout.invalidate();
            }
        }
        if (BlurScreenLayout.u()) {
            folder2.setUsingSharedBlurCapture(false);
            if (!z5) {
                if (folder2.getParent() == null) {
                    this.mDragLayer.addView(folder2);
                    this.mDragController.f17978l.add(folder2);
                } else {
                    folder2.toString();
                    Objects.toString(folder2.getParent());
                }
            }
            BlurScreenLayout blurScreenLayout = this.mBlurBackgroundView;
            if (blurScreenLayout != null) {
                blurScreenLayout.F(folderIcon, null, null);
            }
        } else {
            boolean z9 = isUseLiquidGlass;
            BlurScreenLayout blurScreenLayout2 = this.mBlurBackgroundView;
            if (blurScreenLayout2 != null) {
                if (z9) {
                    bitmap = folder2.Z();
                } else {
                    bitmap = null;
                }
                if (z9) {
                    a02 = new A0(new WeakReference(folder2));
                } else {
                    a02 = null;
                }
                if (blurScreenLayout2.F(folderIcon, bitmap, a02)) {
                    z6 = true;
                    folder2.setUsingSharedBlurCapture(z6);
                    if (!z5) {
                        if (folder2.getParent() == null) {
                            this.mDragLayer.addView(folder2);
                            this.mDragController.f17978l.add(folder2);
                        } else {
                            folder2.toString();
                            Objects.toString(folder2.getParent());
                        }
                    }
                }
            }
            z6 = false;
            folder2.setUsingSharedBlurCapture(z6);
            if (!z5) {
            }
        }
        if (folder2.getParent() instanceof DragLayer) {
            H0 h02 = folder2.f16836E;
            if (h02.f16963N || h02.f16966O0.f16844M != 1 || (h02.f16953I == null && h02.f16955J == null && ((valueAnimator = h02.f16951H) == null || !valueAnimator.isRunning()))) {
                folder2.f16875u.z0();
                if (!folder2.f16851T) {
                    FolderPagedView folderPagedView = folder2.f16875u;
                    int v02 = folderPagedView.v0(0);
                    folderPagedView.p0(v02, folderPagedView.O(v02) - folderPagedView.getUnboundedScrollX(), 750, true, null);
                }
                Launcher launcher = folder2.f16871q;
                if (launcher != null && launcher.isShaking()) {
                    folder2.U();
                }
                folder2.f16852U = false;
                if (folder2.f16875u.getPageCount() > 1 && (folder2.f16873s.f18368v & 4) == 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    folder2.f16875u.setMarkerScale(0.0f);
                } else {
                    folder2.f16840I.setTranslationX(0.0f);
                    folder2.f16875u.setMarkerScale(1.0f);
                }
                boolean z10 = !folder2.f16851T;
                Folder folder3 = h02.f16966O0;
                ViewParent parent2 = folder3.getParent();
                if (parent2 instanceof DragLayer) {
                    DragLayer dragLayer = (DragLayer) parent2;
                    if (h02.f16963N && h02.f16973V > 0.005f && folder3.isLaidOut() && (liquidGlassView = folder3.f16876v) != null && liquidGlassView.getWidth() > 0 && folder3.f16876v.getHeight() > 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        f6 = Math.min(1.0f, h02.f16973V);
                    } else {
                        f6 = 0.0f;
                    }
                    h02.k();
                    h02.d();
                    h02.e();
                    h02.f16971T = z7;
                    h02.f16972U = z10;
                    h02.f16963N = false;
                    h02.f16959L = false;
                    h02.f16949G = 0L;
                    if (dragLayer != null) {
                        dragLayer.getLocationOnScreen(h02.f16987f);
                    }
                    folder3.I();
                    folder3.c0(folder3.f16875u.getAccessibilityDescription());
                    folder3.f16844M = 1;
                    if (z8) {
                        h02.f(dragLayer);
                        h02.c();
                        h02.g(dragLayer);
                        h02.h();
                        h02.p(true);
                        if (!h02.f16970S && dragLayer != null) {
                            h02.f16970S = true;
                            dragLayer.setFolderBackdropFrozen(true);
                        }
                        h02.a(f6);
                        c6 = 1;
                        h02.r(f6, 1.0f, Math.max(160L, Math.round(m3.n.b(1.0f - f6) * ((float) 380))), h02.f16978a);
                    } else {
                        c6 = 1;
                        h02.s(0.0f, true);
                        folder3.setScaleX(1.0f);
                        folder3.setScaleY(1.0f);
                        folder3.setTranslationX(0.0f);
                        folder3.setTranslationY(0.0f);
                        folder3.setAlpha(1.0f);
                        LiquidGlassView liquidGlassView2 = folder3.f16876v;
                        if (liquidGlassView2 != null) {
                            liquidGlassView2.setAlpha(0.0f);
                        }
                        FolderPagedView folderPagedView2 = folder3.f16875u;
                        if (folderPagedView2 != null) {
                            folderPagedView2.setAlpha(0.0f);
                        }
                        ExtendedEditText extendedEditText = folder3.f16840I;
                        if (extendedEditText != null) {
                            extendedEditText.setAlpha(0.0f);
                        }
                        View view = folder3.f16877w;
                        if (view != null) {
                            view.setAlpha(0.0f);
                        }
                        ViewTreeObserver viewTreeObserver = folder3.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            G0 g02 = new G0(h02);
                            h02.f16953I = g02;
                            viewTreeObserver.addOnPreDrawListener(g02);
                            folder3.requestLayout();
                            folder3.invalidate();
                        } else {
                            h02.b(dragLayer);
                        }
                    }
                } else {
                    c6 = 1;
                }
                C1563d0 c1563d0 = folder2.f16872r;
                if (c1563d0.f17973f) {
                    int[] iArr2 = c1563d0.f17988v;
                    int i8 = iArr2[0];
                    int i9 = iArr2[c6];
                    int[] iArr3 = c1563d0.f17972d;
                    InterfaceC1640q0 g = c1563d0.g(i8, i9, iArr3);
                    C1636p0 c1636p0 = c1563d0.f17977k;
                    c1636p0.f19054a = iArr3[0];
                    c1636p0.f19055b = iArr3[c6];
                    c1563d0.c(g);
                }
                FolderPagedView folderPagedView3 = folder2.f16875u;
                folderPagedView3.C0(folderPagedView3.getNextPage());
            }
        }
        folder2.sendAccessibilityEvent(32);
        getDragLayer().sendAccessibilityEvent(2048);
    }

    public void openWidgetView(boolean z5, boolean z6) {
        RecyclerView recyclerView;
        WidgetsContainerView ensureWidgetsView = ensureWidgetsView();
        if (ensureWidgetsView != null) {
            ensureWidgetsView.x();
            if (z6 && (recyclerView = ensureWidgetsView.f19409c0) != null && recyclerView.getAdapter() != null) {
                ensureWidgetsView.f19409c0.p0(0);
            }
            Q1 q12 = Q1.f17311o;
            Q1 q13 = this.mState;
            if (q13 != Q1.f17308l && q13 != Q1.f17310n && q13 != Q1.f17312p) {
                return;
            }
            getWorkspace().setState(t3.f19139o);
            if (ensureWidgetsView.f19410d0.c() <= 0) {
                notifyWidgetProvidersChanged();
            }
            ensureWidgetsView.postOnAnimation(new RunnableC1672y1(6, this, ensureWidgetsView));
            this.mState = q12;
            this.mUserPresent = false;
            updateAutoAdvanceState();
            closeFolder();
            getWindow().getDecorView().sendAccessibilityEvent(32);
        }
    }

    public boolean overrideWallpaperDimensions() {
        if (this.mLauncherCallbacks != null) {
            return false;
        }
        return true;
    }

    public void populateAppsLibraryFromModelAsync(com.luutinhit.launcher6.appslibrary.n nVar) {
        LauncherModel launcherModel = this.mModel;
        if (launcherModel != null) {
            LauncherModel.A(new RunnableC1648s1(3, launcherModel, new W1(this, nVar, 2)));
            return;
        }
        ArrayList<C1558c> arrayList = this.mPendingSearchApps;
        if (arrayList != null && !arrayList.isEmpty()) {
            nVar.setApps(new ArrayList<>(this.mPendingSearchApps));
        }
    }

    public void populateCustomContentContainer() {
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.u();
        }
    }

    public void populateLeftCustomContent() {
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.w();
        }
    }

    public void populateRightCustomContent() {
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.n();
        }
    }

    public void prewarmVisibleScreenDarkIconsAsync() {
        try {
            ArrayList arrayList = new ArrayList(32);
            Workspace workspace = this.mWorkspace;
            if (workspace != null) {
                View childAt = workspace.getChildAt(workspace.getCurrentPage());
                if (childAt instanceof CellLayout) {
                    CellLayout cellLayout = (CellLayout) childAt;
                    if (cellLayout.getShortcutsAndWidgets() != null) {
                        cellLayout.getShortcutsAndWidgets().b(arrayList);
                    }
                }
                Folder openFolder = this.mWorkspace.getOpenFolder();
                if (openFolder != null) {
                    openFolder.L(arrayList);
                }
            }
            Hotseat hotseat = this.mHotseat;
            if (hotseat != null && hotseat.getLayout() != null && this.mHotseat.getLayout().getShortcutsAndWidgets() != null) {
                this.mHotseat.getLayout().getShortcutsAndWidgets().b(arrayList);
            }
            for (AppSuggestionsWidget appSuggestionsWidget : AppSuggestionsWidget.m1.keySet()) {
                if (appSuggestionsWidget != null && appSuggestionsWidget.isAttachedToWindow()) {
                    appSuggestionsWidget.L0(arrayList);
                }
            }
            if (!arrayList.isEmpty()) {
                w3.M.P(-1, null, arrayList, isUseLiquidGlass);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void rearrangeApps(boolean z5) {
        Workspace workspace = this.mWorkspace;
        if (workspace != null && workspace.isAttachedToWindow()) {
            workspace.postOnAnimationDelayed(new RunnableC1629n1(workspace, z5, 2), 100L);
        }
    }

    public void recordAppLaunch(String str) {
        if (!TextUtils.isEmpty(str) && !isDestroyed()) {
            f3.f18262o.execute(new RunnableC1674z(getApplicationContext(), str, this.mIconCache, new WeakReference(this), 1));
        }
    }

    public boolean removeItem(View view, AbstractC1584i1 abstractC1584i1, boolean z5) {
        boolean z6 = false;
        Objects.toString(view);
        Objects.toString(abstractC1584i1);
        if (abstractC1584i1 instanceof W2) {
            P0 p02 = (P0) sFolders.get(abstractC1584i1.f18359m);
            if (p02 != null) {
                p02.g((W2) abstractC1584i1);
            } else {
                this.mWorkspace.r1(view);
            }
            if (z5) {
                LauncherModel.f(this, abstractC1584i1);
                return true;
            }
            return true;
        }
        if (abstractC1584i1 instanceof P0) {
            P0 p03 = (P0) abstractC1584i1;
            Objects.toString(p03);
            sFolders.remove(p03.f18357k);
            this.mWorkspace.r1(view);
            if (z5) {
                HandlerThread handlerThread = LauncherModel.f17119A;
                Objects.toString(this);
                Objects.toString(p03);
                LauncherModel.A(new RunnableC1672y1(getContentResolver(), p03, 13, z6));
                return true;
            }
            return true;
        }
        if (!(abstractC1584i1 instanceof C1557b2)) {
            return false;
        }
        C1557b2 c1557b2 = (C1557b2) abstractC1584i1;
        this.mWorkspace.r1(view);
        AppWidgetHostView appWidgetHostView = c1557b2.f17838G;
        if (this.mWidgetsToAdvance.containsKey(appWidgetHostView)) {
            this.mWidgetsToAdvance.remove(appWidgetHostView);
            updateAutoAdvanceState();
        }
        c1557b2.f17838G = null;
        if (z5) {
            R(c1557b2);
            return true;
        }
        return true;
    }

    public void removeOnTinyDBChangeListener(w3.X x2) {
        Iterator it = this.mTinyDBChange.f24798a.iterator();
        while (it.hasNext()) {
            w3.X x5 = (w3.X) ((WeakReference) it.next()).get();
            if (x5 == null || x5 == x2) {
                it.remove();
            }
        }
    }

    public Drawable resizeIconDrawable(Drawable drawable) {
        Objects.toString(drawable);
        int i6 = this.mDeviceProfile.f17776G;
        drawable.setBounds(0, 0, i6, i6);
        return drawable;
    }

    public void restoreAppWidgetToWorkspace(C1557b2 c1557b2) {
        C1561c2 c1561c2;
        com.luutinhit.launcher6.compat.c cVar;
        if (c1557b2 != null && c1557b2.f17838G != null && this.mWorkspace != null) {
            if (!c1557b2.g() && (cVar = this.mAppWidgetManager) != null) {
                c1561c2 = cVar.g(c1557b2.f17833B);
            } else {
                c1561c2 = null;
            }
            N(c1557b2, c1561c2, false);
        }
    }

    public void sendAdvanceMessage(long j6) {
        this.mHandler.removeMessages(1);
        this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(1), j6);
        this.mAutoAdvanceSentTime = System.currentTimeMillis();
    }

    public boolean setLauncherCallbacks(InterfaceC1569e2 interfaceC1569e2) {
        Objects.toString(interfaceC1569e2);
        this.mLauncherCallbacks = interfaceC1569e2;
        interfaceC1569e2.getClass();
        return true;
    }

    public void setLauncherOverlay(O1 o12) {
        Objects.toString(o12);
        if (o12 != null) {
            o12.a();
        }
        this.mWorkspace.setLauncherOverlay(o12);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public boolean setLoadOnResume() {
        if (this.mPaused) {
            this.mOnResumeNeedsLoad = true;
            return true;
        }
        return false;
    }

    public void setOnTinyDBChangeListener(w3.X x2) {
        this.mTinyDBChange.f24798a.add(new WeakReference(x2));
    }

    public void setOrientation() {
        if (this.mRotationEnabled) {
            unlockScreenOrientation(true);
        } else {
            setRequestedOrientation(1);
        }
    }

    public void setShaking(boolean z5) {
        if (this.mIsShaking != z5) {
            this.mIsShaking = z5;
            f0(!this.mPaused);
        }
    }

    public void showAppsLibrary() {
        com.luutinhit.launcher6.appslibrary.n nVar = this.appsLibraryLayout;
        if (nVar != null) {
            if (nVar.f17733P != w3.M.f24670x) {
                nVar.W();
            }
            ObjectAnimator c6 = S1.c(this.appsLibraryLayout, PropertyValuesHolder.ofFloat("alpha", 1.0f), PropertyValuesHolder.ofFloat("scaleX", 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f));
            c6.setDuration(268L);
            c6.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f));
            c6.start();
        }
    }

    public void showAppsView(boolean z5, boolean z6, boolean z7, boolean z8) {
        c0(Q1.f17309m);
    }

    public void showBlurWallpaperBackground(float f6) {
        BlurWallpaperBackground blurWallpaperBackground = this.mBlurWallpaperBackground;
        if (blurWallpaperBackground != null) {
            blurWallpaperBackground.setAlpha(f6);
        }
    }

    public void showDeleteOrUninstallDialog(boolean z5, Object obj, Pair<ComponentName, Integer> pair) {
        int i6;
        int i7;
        if (obj instanceof AbstractC1584i1) {
            String str = getString(R.string.delete_target_label) + " \"" + ((Object) ((AbstractC1584i1) obj).f18371y) + "\"?";
            String string = getString(R.string.remove_app_message);
            RunnableC1648s1 runnableC1648s1 = new RunnableC1648s1(2, this, pair);
            D3.n nVar = new D3.n(this, (AbstractC1584i1) obj, pair, 2);
            if (com.bumptech.glide.d.E(this)) {
                return;
            }
            View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_smooth_delete_app, (ViewGroup) null);
            boolean F4 = com.bumptech.glide.d.F(this);
            com.bumptech.glide.d.a0((LinearLayoutRound) inflate.findViewById(R.id.dialog_root), F4);
            TextView textView = (TextView) inflate.findViewById(R.id.dialog_title);
            com.bumptech.glide.d.f0(textView, F4);
            if (!TextUtils.isEmpty(str)) {
                textView.setText(str);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) inflate.findViewById(R.id.dialog_message);
            com.bumptech.glide.d.c0(textView2, F4);
            if (!TextUtils.isEmpty(string)) {
                textView2.setText(string);
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
            SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
            com.bumptech.glide.d.X(smoothButton, F4);
            SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.btn_hidden);
            com.bumptech.glide.d.X(smoothButton2, F4);
            SmoothButton smoothButton3 = (SmoothButton) inflate.findViewById(R.id.btn_uninstall);
            if (z5) {
                smoothButton3.setVisibility(8);
            } else {
                smoothButton3.setVisibility(0);
                Context context = smoothButton3.getContext();
                if (F4) {
                    i6 = R.color.smooth_dialog_cancel_bg_dark;
                } else {
                    i6 = R.color.smooth_dialog_input_bg_light;
                }
                smoothButton3.setButtonBackgroundColor(android.support.v4.media.session.i.l(context, i6));
                if (F4) {
                    i7 = R.color.smooth_dialog_destructive_dark;
                } else {
                    i7 = R.color.smooth_dialog_destructive_light;
                }
                smoothButton3.setTextColor(android.support.v4.media.session.i.l(context, i7));
            }
            E1.h hVar = new E1.h(this);
            androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
            dVar.f4885k = inflate;
            dVar.f4881f = true;
            androidx.appcompat.app.h f6 = hVar.f();
            com.bumptech.glide.d.M(f6);
            smoothButton.setOnClickListener(new I3.k(f6, 0));
            smoothButton2.setOnClickListener(new B3.w(2, f6, runnableC1648s1));
            smoothButton3.setOnClickListener(new B3.w(3, f6, nVar));
            f6.show();
            com.bumptech.glide.d.b(f6, this, false);
        }
    }

    public boolean showFirstRunActivity() {
        Intent firstRunActivity;
        if (ActivityManager.isRunningInTestHarness() || this.mSharedPrefs.getBoolean(FIRST_RUN_ACTIVITY_DISPLAYED, false) || !hasFirstRunActivity() || (firstRunActivity = getFirstRunActivity()) == null) {
            return false;
        }
        startActivity(firstRunActivity);
        SharedPreferences.Editor edit = this.mSharedPrefs.edit();
        edit.putBoolean(FIRST_RUN_ACTIVITY_DISPLAYED, true);
        edit.apply();
        return true;
    }

    public void showFirstRunClings() {
        ViewOnClickListenerC1585i2 viewOnClickListenerC1585i2 = new ViewOnClickListenerC1585i2(this);
        SharedPreferences sharedPrefs = getSharedPrefs();
        if (!ActivityManager.isRunningInTestHarness() && !((AccessibilityManager) getSystemService("accessibility")).isTouchExplorationEnabled()) {
            if ((!f3.f18261n || !((UserManager) getSystemService("user")).getUserRestrictions().getBoolean("no_modify_accounts", false)) && Settings.Secure.getInt(getContentResolver(), "skip_first_use_hints", 0) != 1 && !sharedPrefs.getBoolean("cling_gel.workspace.dismissed", false) && !sharedPrefs.getBoolean("cling_gel.migration.dismissed", false)) {
                this.mClings = viewOnClickListenerC1585i2;
                LauncherModel launcherModel = this.mModel;
                launcherModel.getClass();
                Objects.toString(this);
                if (launcherModel.f17131k && !isLauncherPreinstalled()) {
                    viewOnClickListenerC1585i2.f18375m = true;
                    hideWorkspaceSearchAndHotseat();
                    View inflate = viewOnClickListenerC1585i2.f18374l.inflate(R.layout.migration_cling, (ViewGroup) findViewById(R.id.launcher));
                    inflate.findViewById(R.id.cling_dismiss_migration_copy_apps).setOnClickListener(viewOnClickListenerC1585i2);
                    inflate.findViewById(R.id.cling_dismiss_migration_use_default).setOnClickListener(viewOnClickListenerC1585i2);
                    return;
                }
                viewOnClickListenerC1585i2.b(true);
            }
        }
    }

    public void showFolderBlurBackground(float f6) {
        BlurScreenLayout blurScreenLayout = this.mBlurBackgroundView;
        if (blurScreenLayout != null) {
            float b2 = m3.n.b(f6);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                blurScreenLayout.h(b2);
            } else {
                blurScreenLayout.f16547n.post(new RunnableC1662w(blurScreenLayout, b2, 1));
            }
        }
    }

    public void showIntroScreen() {
        View introScreen = getIntroScreen();
        changeWallpaperVisiblity(false);
        if (introScreen != null) {
            this.mDragLayer.showOverlayView(introScreen);
        }
    }

    public void showOutOfSpaceMessage(boolean z5) {
        int i6;
        if (z5) {
            i6 = R.string.hotseat_out_of_space;
        } else {
            i6 = R.string.out_of_space;
        }
        Toast.makeText(this, getString(i6), 0).show();
    }

    public void showOverviewMode(boolean z5) {
        if (this.mIsShaking) {
            cancelShakingAnimation();
        } else {
            onShakingAllApps();
        }
    }

    public void showPopupToChangeLabel(C1553a2 c1553a2) {
        if (c1553a2 == null || isFinishing() || isDestroyed()) {
            return;
        }
        if (this.mEditWidgetLabelDialog == null) {
            this.mEditWidgetLabelDialog = new I3.j(this);
        }
        I3.j jVar = this.mEditWidgetLabelDialog;
        jVar.getClass();
        Object tag = c1553a2.getTag();
        jVar.f1705u = new WeakReference(c1553a2);
        jVar.f1706v = tag instanceof C1557b2 ? ((C1557b2) tag).f18357k : -1L;
        jVar.f1707w = c1553a2.getAppWidgetId();
        jVar.g(c1553a2.getLabel());
    }

    public void showWidgetConfigOverlay(View view, int i6) {
        if (!isShaking() && !isOpeningSearchView()) {
            SearchViewLayout searchViewLayout = this.mSearchView;
            if (searchViewLayout == null || !searchViewLayout.H()) {
                ViewGroup viewGroup = (ViewGroup) findViewById(R.id.launcher);
                if (viewGroup == null) {
                    viewGroup = this.mDragLayer;
                }
                if (viewGroup != null) {
                    D3.s sVar = this.mDigitalClockConfigOverlay;
                    if (sVar != null && sVar.getParent() != null) {
                        return;
                    }
                    if (this.mDigitalClockConfigOverlay == null) {
                        this.mDigitalClockConfigOverlay = new D3.s(this);
                    }
                    this.mDigitalClockConfigOverlay.o(this, view, i6, viewGroup);
                }
            }
        }
    }

    public void showWidgetsView(boolean z5, boolean z6) {
        RecyclerView recyclerView;
        WidgetsContainerView ensureWidgetsView = ensureWidgetsView();
        if (ensureWidgetsView == null) {
            return;
        }
        ensureWidgetsView.x();
        if (z6 && (recyclerView = ensureWidgetsView.f19409c0) != null && recyclerView.getAdapter() != null) {
            ensureWidgetsView.f19409c0.p0(0);
        }
        c0(Q1.f17311o);
        ensureWidgetsView.post(new RunnableC1668x1(4, ensureWidgetsView));
    }

    public boolean showWorkspace(boolean z5) {
        return showWorkspace(-1, z5, null);
    }

    public void showWorkspaceSearchAndHotseat() {
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            workspace.setAlpha(1.0f);
        }
        Hotseat hotseat = this.mHotseat;
        if (hotseat != null) {
            hotseat.setAlpha(1.0f);
        }
        View view = this.mPageIndicators;
        if (view != null) {
            view.setAlpha(1.0f);
        }
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i6) {
        try {
            Objects.toString(intent);
            if (i6 >= 0) {
                b0(true);
            }
            super.startActivityForResult(intent, i6);
        } catch (Throwable unused) {
            Toast.makeText(this, getString(R.string.activity_not_found), 1).show();
        }
    }

    public boolean startActivitySafely(View view, Intent intent, Object obj) {
        if (intent != null) {
            Objects.toString(view);
            intent.toString();
            Objects.toString(obj);
            if (this.mIsSafeModeEnabled && !f3.B(this, intent)) {
                Toast.makeText(this, R.string.safemode_shortcut_error, 0).show();
                return false;
            }
            if (!isFinishing() && !isDestroyed()) {
                try {
                    d0(view, intent, obj);
                    return true;
                } catch (ActivityNotFoundException unused) {
                    Toast.makeText(this, R.string.activity_not_found, 0).show();
                    Objects.toString(obj);
                    intent.toString();
                } catch (Throwable unused2) {
                    if ((obj instanceof AbstractC1584i1) && intent.getComponent() == null && "android.intent.action.CALL".equals(intent.getAction())) {
                        try {
                            Intent intent2 = new Intent("android.intent.action.DIAL", intent.getData());
                            intent2.setFlags(268435456);
                            startActivity(intent2);
                            return true;
                        } catch (Throwable unused3) {
                            Toast.makeText(this, R.string.activity_not_found, 0).show();
                            intent.toString();
                            Objects.toString(obj);
                            intent.toString();
                            return false;
                        }
                    }
                    Toast.makeText(this, R.string.activity_not_found, 0).show();
                    intent.toString();
                    Objects.toString(obj);
                    intent.toString();
                    return false;
                }
            }
        }
        return false;
    }

    public void startAppShortcutOrInfoActivity(View view) {
        Intent intent;
        W2 w22;
        Objects.toString(view);
        InterfaceC1569e2 interfaceC1569e2 = this.mLauncherCallbacks;
        if (interfaceC1569e2 != null) {
            interfaceC1569e2.c();
        }
        Object tag = view.getTag();
        if (tag instanceof W2) {
            w22 = (W2) tag;
            intent = w22.f17428B;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i6 = iArr[0];
            intent.setSourceBounds(new Rect(i6, iArr[1], view.getWidth() + i6, view.getHeight() + iArr[1]));
        } else if (tag instanceof C1558c) {
            intent = ((C1558c) tag).f17839B;
            w22 = null;
        } else {
            throw new IllegalArgumentException("Input must be a Shortcut or AppInfo");
        }
        boolean startActivitySafely = startActivitySafely(view, intent, tag);
        Y2 y22 = this.mStats;
        String[] strArr = y22.f17540c;
        if (strArr != null && strArr.length != 0) {
            Intent intent2 = new Intent(intent);
            intent2.setSourceBounds(null);
            Intent putExtra = new Intent("com.luutinhit.launcher6.action.LAUNCH").putExtra("intent", intent2.toUri(0));
            if (w22 != null) {
                putExtra.putExtra("container", w22.f18359m).putExtra("screen", w22.f18360n).putExtra("cellX", w22.f18361o).putExtra("cellY", w22.f18362p);
            }
            Bundle bundle = new Bundle();
            bundle.putString("container", "homescreen");
            bundle.putInt("container_page", 0);
            bundle.putInt("sub_container_page", 0);
            e5.b.E(view, bundle);
            putExtra.putExtra("source", bundle);
            for (String str : strArr) {
                putExtra.setPackage(str);
                y22.f17538a.sendBroadcast(putExtra, y22.f17539b);
            }
        }
        if (startActivitySafely && (view instanceof BubbleTextView)) {
            this.mWaitingForResume = (BubbleTextView) view;
            this.mWorkerHandler.obtainMessage(3, view).sendToTarget();
        }
    }

    public void startApplicationDetailsActivity(ComponentName componentName, com.luutinhit.launcher6.compat.q qVar) {
        Objects.toString(componentName);
        Objects.toString(qVar);
        try {
            com.luutinhit.launcher6.compat.j.c(this).h(componentName, qVar);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(this, R.string.activity_not_found, 0).show();
        } catch (SecurityException unused2) {
            Toast.makeText(this, R.string.activity_not_found, 0).show();
        }
    }

    public boolean startApplicationUninstallActivity(ComponentName componentName, int i6, com.luutinhit.launcher6.compat.q qVar) {
        UserHandle userHandle;
        Objects.toString(componentName);
        Objects.toString(qVar);
        if ((i6 & 1) == 0) {
            Toast.makeText(this, R.string.uninstall_system_app_text, 0).show();
            return false;
        }
        Intent intent = new Intent("android.intent.action.DELETE", Uri.fromParts("package", componentName.getPackageName(), componentName.getClassName()));
        intent.setFlags(276824064);
        if (qVar != null && f3.f18258k && (userHandle = qVar.f17880a) != null) {
            intent.putExtra("android.intent.extra.USER", userHandle);
        }
        startActivity(intent);
        return true;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1597l2
    public void startBinding() {
        boolean isWorkspaceLocked = isWorkspaceLocked();
        this.mWorkspaceLoading = true;
        if (isWorkspaceLocked != isWorkspaceLocked()) {
            onWorkspaceLockedChanged();
        }
        this.mBindOnResumeCallbacks.clear();
        this.mSynchronouslyBoundPages.clear();
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.leftPage;
        if (viewOnClickListenerC1988d != null) {
            viewOnClickListenerC1988d.D();
            this.leftPage = null;
        }
        com.luutinhit.launcher6.appslibrary.n nVar = this.appsLibraryLayout;
        if (nVar != null) {
            nVar.X();
            this.appsLibraryLayout = null;
        }
        Workspace workspace = this.mWorkspace;
        workspace.getClass();
        workspace.h1(false, new J0(4, workspace));
        this.mWorkspace.m1();
        this.mWidgetsToAdvance.clear();
    }

    public void startDrag(View view, AbstractC1584i1 abstractC1584i1, InterfaceC1624m0 interfaceC1624m0) {
        Objects.toString(view);
        Objects.toString(abstractC1584i1);
        Objects.toString(interfaceC1624m0);
        view.setTag(abstractC1584i1);
        Workspace workspace = this.mWorkspace;
        workspace.getClass();
        Objects.toString(view);
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (view instanceof BubbleTextView) {
            BubbleTextView bubbleTextView = (BubbleTextView) view;
            Objects.toString(bubbleTextView);
            Drawable icon = bubbleTextView.getIcon();
            Objects.toString(icon);
            Rect rect = new Rect();
            icon.copyBounds(rect);
            if (rect.width() != 0 && rect.height() != 0) {
                rect.offsetTo(0, 0);
            } else {
                rect.set(0, 0, icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
            }
            if (icon instanceof PreloadIconDrawable) {
                int i6 = -((PreloadIconDrawable) icon).f17298f;
                rect.inset(i6, i6);
            }
            measuredWidth = rect.width();
            measuredHeight = rect.height();
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, config);
        Canvas canvas = workspace.f17450E1;
        canvas.setBitmap(createBitmap);
        Workspace.J0(view, canvas, 0);
        canvas.setBitmap(null);
        Workspace workspace2 = this.mWorkspace;
        workspace2.getClass();
        Objects.toString(view);
        Objects.toString(interfaceC1624m0);
        int i7 = workspace2.f17466N0.f17776G;
        Launcher launcher = workspace2.f17487b1;
        launcher.onDragStarted(view);
        AtomicInteger atomicInteger = new AtomicInteger(2);
        Bitmap H02 = workspace2.H0(view, atomicInteger);
        Bitmap createBitmap2 = Bitmap.createBitmap(i7, i7, config);
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        Canvas canvas2 = workspace2.f17450E1;
        canvas2.setBitmap(createBitmap2);
        canvas2.drawBitmap(H02, new Rect(0, 0, H02.getWidth(), H02.getHeight()), new Rect(0, 0, i7, i7), paint);
        canvas2.setBitmap(null);
        float width = H02.getWidth();
        float locationInDragLayer = launcher.getDragLayer().getLocationInDragLayer(view, workspace2.f17501s1) * (width / i7);
        int round = Math.round(r9[0] - ((width - (view.getWidth() * locationInDragLayer)) / 2.0f));
        int round2 = Math.round(r9[1]);
        Point point = new Point((-atomicInteger.get()) / 2, atomicInteger.get() / 2);
        Rect rect2 = new Rect(0, 0, i7, i7);
        if (view.getTag() != null && (view.getTag() instanceof AbstractC1584i1)) {
            workspace2.f17489d1.l(createBitmap2, round, round2, interfaceC1624m0, view.getTag(), 0, point, rect2, locationInDragLayer, false).setIntrinsicIconScaleFactor(interfaceC1624m0.getIntrinsicIconScaleFactor());
            H02.recycle();
        } else {
            throw new IllegalStateException("Drag started with a view that has no tag set. This will cause a crash (issue 11627249) down the line. View: " + view + "  tag: " + view.getTag());
        }
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        Objects.toString(intentSender);
        Objects.toString(intent);
        Objects.toString(bundle);
        if (i6 >= 0) {
            b0(true);
        }
        try {
            super.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9, bundle);
        } catch (IntentSender.SendIntentException unused) {
            throw new ActivityNotFoundException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        if (r0 != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean startWallpaperPicker(View view) {
        Object systemService;
        boolean isSetWallpaperAllowed;
        try {
            if (f3.f18254f) {
                systemService = getSystemService((Class<Object>) WallpaperManager.class);
                WallpaperManager wallpaperManager = (WallpaperManager) systemService;
                Objects.requireNonNull(wallpaperManager);
                isSetWallpaperAllowed = wallpaperManager.isSetWallpaperAllowed();
            }
            Intent putExtra = new Intent("android.intent.action.SET_WALLPAPER").putExtra(EXTRA_WALLPAPER_OFFSET, getWorkspace().getWallpaperOffsetForCenterPage());
            putExtra.addFlags(32768);
            String string = getString(R.string.wallpaper_picker_package);
            if (!TextUtils.isEmpty(string)) {
                putExtra.setPackage(string);
            } else {
                putExtra.putExtra(INTENT_EXTRA_IGNORE_LAUNCH_ANIMATION, true);
            }
            return startActivitySafely(view, putExtra, null);
        } catch (Throwable unused) {
        }
        Toast.makeText(this, R.string.msg_disabled_by_admin, 0).show();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0496  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator startWorkspaceStateChangeAnimation(t3 t3Var, int i6, boolean z5, HashMap<View, Integer> hashMap) {
        int i7;
        float f6;
        boolean z6;
        float f7;
        float f8;
        boolean z7;
        float overviewModeTranslationY;
        ViewGroup overviewPanel;
        int i8;
        float f9;
        t3 t3Var2;
        boolean z8;
        E2 e22;
        ValueAnimator valueAnimator;
        F2 f22;
        int i9;
        boolean z9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        Objects.toString(t3Var);
        Objects.toString(hashMap);
        t3 state = this.mWorkspace.getState();
        Workspace workspace = this.mWorkspace;
        workspace.getClass();
        Objects.toString(t3Var);
        Objects.toString(hashMap);
        t3 t3Var3 = workspace.f17496n1;
        v3 v3Var = workspace.f17472Q1;
        Launcher launcher = v3Var.f19344a;
        boolean isEnabled = ((AccessibilityManager) launcher.getSystemService("accessibility")).isEnabled();
        a3 a3Var = new a3(t3Var3, t3Var);
        boolean z10 = a3Var.f17586k;
        boolean z11 = a3Var.f17585j;
        boolean z12 = a3Var.g;
        if (!z12 && !a3Var.f17583h) {
            if (!z11 && !z10) {
                i7 = v3Var.f19356o;
            } else {
                i7 = v3Var.f19355n;
            }
        } else {
            i7 = v3Var.f19354m;
        }
        int i10 = i7;
        Workspace workspace2 = v3Var.f19345b;
        int childCount = workspace2.getChildCount();
        if (-1 != childCount) {
            v3Var.f19347d = new float[childCount];
            v3Var.e = new float[childCount];
            v3Var.f19348f = new float[childCount];
            v3Var.g = new float[childCount];
        }
        AnimatorSet animatorSet = v3Var.f19346c;
        t3 t3Var4 = state;
        if (animatorSet != null) {
            animatorSet.setDuration(0L);
            v3Var.f19346c.cancel();
        }
        v3Var.f19346c = null;
        t3 t3Var5 = t3.f19136l;
        if (workspace2.getState() == t3Var5) {
            int childCount2 = workspace2.getChildCount();
            int i11 = 0;
            while (i11 < childCount2) {
                int i12 = i11;
                CellLayout cellLayout = (CellLayout) workspace2.getChildAt(i11);
                t3 t3Var6 = t3Var4;
                if (cellLayout != null) {
                    cellLayout.setBackgroundAlpha(0.0f);
                }
                i11 = i12 + 1;
                t3Var4 = t3Var6;
            }
        }
        t3 t3Var7 = t3Var4;
        if (z5) {
            WeakHashMap weakHashMap = S1.f17335a;
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.addListener(S1.f17336b);
            v3Var.f19346c = animatorSet2;
        }
        boolean z13 = a3Var.f17580c;
        boolean z14 = a3Var.f17582f;
        if (!z13 && !z14) {
            f6 = 0.0f;
        } else {
            f6 = 1.0f;
        }
        boolean z15 = a3Var.f17579b;
        if (!z15 && !z13) {
            z6 = z13;
            f7 = 0.0f;
        } else {
            z6 = z13;
            f7 = 1.0f;
        }
        if (z14) {
            f8 = 1.0f;
        } else {
            f8 = 0.0f;
        }
        boolean z16 = a3Var.e;
        if (z14 || z16) {
            z7 = z16;
            overviewModeTranslationY = workspace2.getOverviewModeTranslationY();
        } else {
            z7 = z16;
            overviewModeTranslationY = 0.0f;
        }
        int childCount3 = workspace2.getChildCount();
        int numLeftCustomPages = workspace2.getNumLeftCustomPages();
        int numRightCustomPages = childCount3 - workspace2.getNumRightCustomPages();
        v3Var.f19349h = 1.0f;
        if (a3Var.f17578a) {
            workspace2.H();
        } else if (z14) {
            workspace2.I();
        }
        if (!z15) {
            if (z6) {
                v3Var.f19349h = v3Var.f19351j;
            } else if (z14 || z7) {
                v3Var.f19349h = v3Var.f19352k;
            }
        }
        int i13 = i6;
        if (i13 == -1) {
            i13 = workspace2.getPageNearestToCenterOfScreen();
        }
        int v02 = workspace2.v0(i13);
        int O5 = workspace2.O(v02) - workspace2.getUnboundedScrollX();
        x3 x3Var = v3Var.f19350i;
        workspace2.p0(v02, O5, i10, false, x3Var);
        int i14 = 0;
        while (i14 < childCount3) {
            t3 t3Var8 = t3Var5;
            CellLayout cellLayout2 = (CellLayout) workspace2.getChildAt(i14);
            if (i14 == i13) {
                z9 = true;
            } else {
                z9 = false;
            }
            float alpha = cellLayout2.getShortcutsAndWidgets().getAlpha();
            float f16 = f8;
            if (!a3Var.f17581d && !z7) {
                if (z15 && v3Var.f19357p) {
                    if (i14 != i13 && i14 >= numLeftCustomPages && i14 < numRightCustomPages) {
                        f15 = 0.0f;
                    } else {
                        f15 = 1.0f;
                    }
                    f10 = f15;
                } else {
                    f10 = 1.0f;
                }
            } else {
                f10 = 0.0f;
            }
            boolean z17 = a3Var.f17584i;
            if (!z12 && !z17) {
                f13 = f10;
            } else {
                if (z17 && z9) {
                    f11 = f10;
                    f12 = 0.0f;
                } else if (!z9) {
                    f12 = 0.0f;
                    f11 = 0.0f;
                } else {
                    f11 = f10;
                    f12 = alpha;
                }
                cellLayout2.setShortcutAndWidgetAlpha(f12);
                alpha = f12;
                f13 = f11;
            }
            int i15 = i14;
            v3Var.e[i15] = alpha;
            v3Var.g[i15] = f13;
            if (z5) {
                v3Var.f19347d[i15] = cellLayout2.getBackgroundAlpha();
                f14 = f6;
                v3Var.f19348f[i15] = f14;
            } else {
                f14 = f6;
                cellLayout2.setBackgroundAlpha(f14);
                cellLayout2.setShortcutAndWidgetAlpha(f13);
            }
            f6 = f14;
            t3Var5 = t3Var8;
            i14 = i15 + 1;
            f8 = f16;
        }
        float f17 = f8;
        t3 t3Var9 = t3Var5;
        if (f17 > 0.0f) {
            overviewPanel = launcher.ensureOverviewPanel();
        } else {
            overviewPanel = launcher.getOverviewPanel();
        }
        Hotseat hotseat = launcher.getHotseat();
        PageIndicatorSpotlight pageIndicator = workspace2.getPageIndicator();
        if (z5) {
            F2 f23 = new F2(workspace2);
            EnumSet enumSet = f23.f16762k;
            float f18 = v3Var.f19349h;
            enumSet.add(E2.f16745m);
            f23.f16766o = f18;
            float f19 = v3Var.f19349h;
            enumSet.add(E2.f16746n);
            f23.f16767p = f19;
            enumSet.add(E2.f16744l);
            f23.f16765n = overviewModeTranslationY;
            long j6 = i10;
            f23.setDuration(j6);
            f23.setInterpolator(x3Var);
            v3Var.f19346c.play(f23);
            int i16 = 0;
            while (true) {
                e22 = E2.f16748p;
                if (i16 >= childCount3) {
                    break;
                }
                CellLayout cellLayout3 = (CellLayout) workspace2.getChildAt(i16);
                float alpha2 = cellLayout3.getShortcutsAndWidgets().getAlpha();
                int i17 = i16;
                if (v3Var.e[i17] == 0.0f && v3Var.g[i17] == 0.0f) {
                    cellLayout3.setBackgroundAlpha(v3Var.f19348f[i17]);
                    cellLayout3.setShortcutAndWidgetAlpha(v3Var.g[i17]);
                    i9 = childCount3;
                } else {
                    if (hashMap != null) {
                        hashMap.put(cellLayout3, 0);
                    }
                    float f20 = v3Var.e[i17];
                    float f21 = v3Var.g[i17];
                    if (f20 == f21 && alpha2 == f21) {
                        i9 = childCount3;
                    } else {
                        F2 f24 = new F2(cellLayout3.getShortcutsAndWidgets());
                        float f25 = v3Var.g[i17];
                        i9 = childCount3;
                        f24.f16762k.add(e22);
                        f24.f16768q = f25;
                        f24.setDuration(j6);
                        f24.setInterpolator(x3Var);
                        v3Var.f19346c.play(f24);
                    }
                    float f26 = v3Var.f19347d[i17];
                    if (f26 != 0.0f || v3Var.f19348f[i17] != 0.0f) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cellLayout3, "backgroundAlpha", f26, v3Var.f19348f[i17]);
                        S1.b(0.0f, 1.0f);
                        ofFloat.setInterpolator(x3Var);
                        ofFloat.setDuration(j6);
                        v3Var.f19346c.play(ofFloat);
                    }
                }
                i16 = i17 + 1;
                childCount3 = i9;
            }
            int i18 = childCount3;
            E2 e23 = E2.f16752t;
            if (pageIndicator != null) {
                F2 f27 = new F2(pageIndicator);
                EnumSet enumSet2 = f27.f16762k;
                enumSet2.add(e22);
                f27.f16768q = f7;
                enumSet2.add(e23);
                f27.addListener(new C1554b(pageIndicator, isEnabled));
                valueAnimator = f27;
            } else {
                valueAnimator = ValueAnimator.ofFloat(0.0f, 0.0f);
            }
            F2 f28 = new F2(hotseat);
            EnumSet enumSet3 = f28.f16762k;
            enumSet3.add(e22);
            f28.f16768q = f7;
            f28.addListener(new C1554b(hotseat, isEnabled));
            if (overviewPanel != null) {
                f22 = new F2(overviewPanel);
                f22.f16762k.add(e22);
                f22.f16768q = f17;
                f22.addListener(new C1554b(overviewPanel, isEnabled));
            } else {
                f22 = null;
            }
            S1.e(2, hotseat);
            if (overviewPanel != null) {
                S1.e(2, overviewPanel);
            }
            if (hashMap != null) {
                hashMap.put(hotseat, 1);
                if (overviewPanel != null) {
                    hashMap.put(overviewPanel, 1);
                }
            } else {
                enumSet3.add(e23);
                if (f22 != null) {
                    f22.f16762k.add(e23);
                }
            }
            if (z11) {
                valueAnimator.setInterpolator(new DecelerateInterpolator(2.0f));
                f28.setInterpolator(new DecelerateInterpolator(2.0f));
                if (f22 != null) {
                    f22.setInterpolator(null);
                }
            } else if (z10) {
                valueAnimator.setInterpolator(null);
                f28.setInterpolator(null);
                if (f22 != null) {
                    f22.setInterpolator(new DecelerateInterpolator(2.0f));
                }
            }
            if (f22 != null) {
                f22.setDuration(j6);
                v3Var.f19346c.play(f22);
            }
            valueAnimator.setDuration(j6);
            f28.setDuration(j6);
            v3Var.f19346c.play(f28);
            v3Var.f19346c.play(valueAnimator);
            v3Var.f19346c.addListener(new u3(v3Var, a3Var, i18, isEnabled, overviewPanel));
        } else {
            ViewGroup viewGroup = overviewPanel;
            if (z15) {
                for (int i19 = 0; i19 < childCount3; i19++) {
                    CellLayout cellLayout4 = (CellLayout) workspace2.getChildAt(i19);
                    if (cellLayout4 != null) {
                        cellLayout4.setBackgroundAlpha(0.0f);
                    }
                }
            }
            if (viewGroup != null) {
                viewGroup.setAlpha(f17);
                C1554b.a(viewGroup, isEnabled);
            }
            hotseat.setAlpha(f7);
            C1554b.a(hotseat, isEnabled);
            if (pageIndicator != null) {
                pageIndicator.setAlpha(f7);
                C1554b.a(pageIndicator, isEnabled);
            }
            if (workspace2.f17496n1 == t3Var9) {
                i8 = 0;
            } else {
                i8 = 4;
            }
            w3.Q q5 = workspace2.f17455H0;
            CellLayout cellLayout5 = (CellLayout) q5.get(-301L);
            if (cellLayout5 != null) {
                cellLayout5.setVisibility(i8);
            }
            CellLayout cellLayout6 = (CellLayout) q5.get(-302L);
            if (cellLayout6 != null) {
                cellLayout6.setVisibility(i8);
            }
            workspace2.setScaleX(v3Var.f19349h);
            workspace2.setScaleY(v3Var.f19349h);
            workspace2.setTranslationY(overviewModeTranslationY);
            if (isEnabled && viewGroup != null && viewGroup.getVisibility() == 0) {
                viewGroup.getChildAt(0).performAccessibilityAction(64, null);
            }
        }
        DragLayer dragLayer = launcher.getDragLayer();
        float backgroundAlpha = dragLayer.getBackgroundAlpha();
        if (z15) {
            f9 = 0.0f;
        } else {
            f9 = v3Var.f19353l;
        }
        if (f9 != backgroundAlpha) {
            if (z5) {
                ValueAnimator b2 = S1.b(backgroundAlpha, f9);
                b2.addUpdateListener(new C1566e(6, dragLayer));
                b2.setInterpolator(new DecelerateInterpolator(1.5f));
                b2.setDuration(350);
                v3Var.f19346c.play(b2);
            } else {
                dragLayer.setBackgroundAlpha(f9);
            }
        }
        AnimatorSet animatorSet3 = v3Var.f19346c;
        if (!workspace.f17496n1.f19143k) {
            t3Var2 = t3Var;
            if (t3Var2.f19143k) {
                z8 = true;
                workspace.f17496n1 = t3Var2;
                workspace.u1();
                if (z8) {
                    workspace.f17487b1.notifyWidgetProvidersChanged();
                }
                updateInteraction(t3Var7, t3Var2);
                return animatorSet3;
            }
        } else {
            t3Var2 = t3Var;
        }
        z8 = false;
        workspace.f17496n1 = t3Var2;
        workspace.u1();
        if (z8) {
        }
        updateInteraction(t3Var7, t3Var2);
        return animatorSet3;
    }

    public void syncAllSurfacesLiquidGlassState() {
        SearchBoxBackground searchBoxBackground;
        try {
            f0(!this.mPaused);
            updateLiquidGlassBackdrop();
            Hotseat hotseat = this.mHotseat;
            if (hotseat != null) {
                hotseat.p0();
            }
            com.luutinhit.launcher6.appslibrary.n nVar = this.appsLibraryLayout;
            if (nVar != null) {
                nVar.c0();
            }
            SearchViewLayout searchViewLayout = this.mSearchView;
            if (searchViewLayout != null) {
                if (isUseLiquidGlass && (searchBoxBackground = searchViewLayout.f20363s) != null) {
                    searchBoxBackground.b0();
                }
                searchViewLayout.N(true);
                searchViewLayout.M(false);
            }
            ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.leftPage;
            if (viewOnClickListenerC1988d != null) {
                viewOnClickListenerC1988d.H();
            }
            updateEditActionButtonsTheme();
            n3.j jVar = this.mEditMenu;
            if (jVar != null) {
                jVar.m0();
            }
            SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.mFloatingMenu;
            if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e != null) {
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.j0();
            }
            SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.mCustomizeColorApp;
            if (slidingUpCustomizeColorIconStyle != null) {
                slidingUpCustomizeColorIconStyle.w(true);
            }
            DragLayer dragLayer = this.mDragLayer;
            if (dragLayer != null) {
                e0(dragLayer);
                LiquidGlassView.J(this.mDragLayer);
            }
            SearchViewLayout searchViewLayout2 = this.mSearchView;
            if (searchViewLayout2 != null) {
                LiquidGlassView.J(searchViewLayout2);
            }
            applyIconStyleToVisibleScreen();
            applyIconStyleToAllSurfacesSmooth();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void syncAutoDarkModeIfNeeded() {
        if (w3.M.f24655o == 0 && w3.M.f24657p) {
            boolean Q5 = w3.M.Q(this);
            boolean T5 = w3.M.T();
            if (Q5 || this.isDarkMode != T5) {
                applyDarkModeSmooth(T5, true);
                applyIconStyleToVisibleScreen();
                applyIconStyleToAllSurfacesSmooth();
                SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.mCustomizeColorApp;
                if (slidingUpCustomizeColorIconStyle != null) {
                    slidingUpCustomizeColorIconStyle.setDarkMode(T5);
                }
            }
        }
    }

    public void syncCustomContentPagesLive() {
        boolean z5;
        boolean z6;
        int max;
        if (this.mWorkspace != null && !isWorkspaceLoading() && !this.mWorkspace.getScreenOrder().isEmpty()) {
            boolean Y02 = this.mWorkspace.Y0();
            boolean Z02 = this.mWorkspace.Z0();
            boolean hasCustomContentToLeft = hasCustomContentToLeft();
            boolean hasCustomContentToRight = hasCustomContentToRight();
            if (Y02 != hasCustomContentToLeft || Z02 != hasCustomContentToRight) {
                int currentPage = this.mWorkspace.getCurrentPage();
                if (Y02 && currentPage == this.mWorkspace.T0(-301L)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (Z02 && currentPage == this.mWorkspace.T0(-302L)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                int max2 = Math.max(0, currentPage - (Y02 ? 1 : 0));
                this.mWorkspace.a(true);
                this.mWorkspace.setLayoutTransition(null);
                if (Y02 && !hasCustomContentToLeft) {
                    ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.leftPage;
                    if (viewOnClickListenerC1988d != null) {
                        viewOnClickListenerC1988d.D();
                    }
                    this.mWorkspace.n1(0);
                    this.leftPage = null;
                }
                if (Z02 && !hasCustomContentToRight) {
                    com.luutinhit.launcher6.appslibrary.n nVar = this.appsLibraryLayout;
                    if (nVar != null) {
                        nVar.X();
                    }
                    this.mWorkspace.n1(1);
                    this.appsLibraryLayout = null;
                }
                if (!Y02 && hasCustomContentToLeft) {
                    this.mWorkspace.G0(0);
                    populateLeftCustomContent();
                }
                if (!Z02 && hasCustomContentToRight) {
                    this.mWorkspace.G0(1);
                    populateRightCustomContent();
                }
                Workspace workspace = this.mWorkspace;
                workspace.setLayoutTransition(workspace.f17506y0);
                if (z5 && hasCustomContentToLeft) {
                    max = this.mWorkspace.T0(-301L);
                } else if (z6 && hasCustomContentToRight) {
                    max = this.mWorkspace.T0(-302L);
                } else if (z5) {
                    max = this.mWorkspace.getFirstNormalPageIndex();
                } else if (z6) {
                    max = this.mWorkspace.getLastNormalPageIndex();
                } else {
                    max = Math.max(this.mWorkspace.getFirstNormalPageIndex(), Math.min(this.mWorkspace.getNumLeftCustomPages() + max2, this.mWorkspace.getLastNormalPageIndex()));
                }
                this.mWorkspace.setCurrentPageAfterCustomContentSync(max);
                if (!Workspace.c1(this.mWorkspace.V0(max)) && !isOpeningFolder() && !this.showingFloatingMenu) {
                    SearchViewLayout searchViewLayout = this.mSearchView;
                    if (searchViewLayout == null || !searchViewLayout.H()) {
                        showBlurWallpaperBackground(0.0f);
                    }
                }
            }
        }
    }

    public void syncFloatingBlurWithDragLayer() {
        BlurScreenLayout blurScreenLayout = this.mFloatingBackgroundView;
        if (blurScreenLayout != null) {
            blurScreenLayout.H();
        }
    }

    public boolean syncGeometryForConfigOrResume(Configuration configuration) {
        int i6;
        boolean z5;
        boolean z6;
        if (!this.mIsDuplicateInstance && !isFinishing() && !isDestroyed() && this.mDeviceProfile != null) {
            boolean a6 = T1.b().a(this);
            boolean j6 = C1555b0.j(this);
            if (this.mRotationEnabled != j6) {
                this.mRotationEnabled = j6;
                setOrientation();
            }
            if (configuration != null) {
                i6 = configuration.orientation;
            } else {
                i6 = getResources().getConfiguration().orientation;
            }
            if (j6 && i6 == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 != this.mDeviceProfile.g) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (a6 || z6) {
                C1555b0.f17769n0 = -1.0f;
                if (!this.mPendingGeometryRecreate) {
                    this.mPendingGeometryRecreate = true;
                    this.mHandler.removeCallbacks(this.mGeometryRecreateRunnable);
                    this.mHandler.post(this.mGeometryRecreateRunnable);
                }
                return true;
            }
        }
        return false;
    }

    public void unlockAllApps() {
    }

    public void unlockScreenOrientation(boolean z5) {
        if (this.mRotationEnabled) {
            if (z5) {
                setRequestedOrientation(-1);
            } else {
                this.mHandler.postDelayed(new RunnableC1664w1(this, 10), 500L);
            }
        }
    }

    public void updateAutoAdvanceState() {
        boolean z5;
        if (this.mVisible && this.mUserPresent && !this.mWidgetsToAdvance.isEmpty()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 != this.mAutoAdvanceRunning) {
            this.mAutoAdvanceRunning = z5;
            long j6 = 20000;
            if (z5) {
                long j7 = this.mAutoAdvanceTimeLeft;
                if (j7 != -1) {
                    j6 = j7;
                }
                sendAdvanceMessage(j6);
                return;
            }
            if (!this.mWidgetsToAdvance.isEmpty()) {
                this.mAutoAdvanceTimeLeft = Math.max(0L, 20000 - (System.currentTimeMillis() - this.mAutoAdvanceSentTime));
            }
            this.mHandler.removeMessages(1);
            this.mHandler.removeMessages(0);
        }
    }

    public void updateEditActionButtonsTheme() {
        CustomZoomButton customZoomButton = this.mAddWidgets;
        if (customZoomButton != null) {
            customZoomButton.k0(this.isDarkMode, isUseLiquidGlass);
        }
        CustomZoomButton customZoomButton2 = this.mAddWidgetsDone;
        if (customZoomButton2 != null) {
            customZoomButton2.k0(this.isDarkMode, isUseLiquidGlass);
        }
    }

    public void updateFloatingBlurCloseProgress(float f6) {
        BlurScreenLayout blurScreenLayout = this.mFloatingBackgroundView;
        if (blurScreenLayout != null) {
            blurScreenLayout.setFloatingCloseProgress(f6);
        }
    }

    public void updateFolderBlurProgress(float f6) {
        BlurScreenLayout blurScreenLayout = this.mBlurBackgroundView;
        if (blurScreenLayout != null) {
            blurScreenLayout.setFolderBlurProgress(f6);
        }
    }

    public void updateIconBadges(List<String> list) {
        Objects.toString(list);
        RunnableC1672y1 runnableC1672y1 = new RunnableC1672y1(5, this, list);
        if (!waitUntilResume(runnableC1672y1, true)) {
            runnableC1672y1.run();
        }
    }

    public void updateIconTextColor(int i6) {
        boolean z5;
        int i7;
        WindowInsetsController insetsController;
        ArrayList<CellLayout> workspaceAndHotseatCellLayouts;
        if (this.mIconTextColor != i6) {
            this.mIconTextColor = i6;
            w3.k0 k0Var = this.mTinyDB;
            if (k0Var != null) {
                k0Var.h(i6, "icon_text_color");
            }
            Workspace workspace = this.mWorkspace;
            int i8 = 0;
            if (workspace != null && (workspaceAndHotseatCellLayouts = workspace.getWorkspaceAndHotseatCellLayouts()) != null) {
                int size = workspaceAndHotseatCellLayouts.size();
                int i9 = 0;
                while (i9 < size) {
                    CellLayout cellLayout = workspaceAndHotseatCellLayouts.get(i9);
                    i9++;
                    CellLayout cellLayout2 = cellLayout;
                    if (cellLayout2 != null) {
                        cellLayout2.getShortcutsAndWidgets().setIconTextColor(i6);
                    }
                }
            }
            if (H.a.e(i6) < 0.35d) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                insetsController = getWindow().getInsetsController();
                if (insetsController != null) {
                    if (z5) {
                        i8 = 8;
                    }
                    insetsController.setSystemBarsAppearance(i8, 8);
                    return;
                }
                return;
            }
            if (f3.f18255h) {
                int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility();
                View decorView = getWindow().getDecorView();
                if (z5) {
                    i7 = systemUiVisibility | 8192;
                } else {
                    i7 = systemUiVisibility & (-8193);
                }
                decorView.setSystemUiVisibility(i7);
            }
        }
    }

    public void updateInteraction(t3 t3Var, t3 t3Var2) {
        boolean z5;
        Objects.toString(t3Var);
        Objects.toString(t3Var2);
        t3 t3Var3 = t3.f19136l;
        if (t3Var != t3Var3) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (t3Var2 != t3Var3) {
            onInteractionBegin();
        } else if (z5) {
            onInteractionEnd();
        }
    }

    public void updateLiquidGlassBackdrop() {
        Bitmap blurGlassWallpaper;
        if (this.mLiquidGlassBackdropManager != null && this.mBlurWallpaperProvider != null && (blurGlassWallpaper = getBlurGlassWallpaper()) != null && !blurGlassWallpaper.isRecycled()) {
            this.mLiquidGlassBackdropManager.f(blurGlassWallpaper, this.mBlurWallpaperProvider.f22320l, this.mBlurWallpaperProvider.f22321m, this.mBlurWallpaperProvider.m(), this.mBlurWallpaperProvider.l());
        }
    }

    public void updateOverlayBounds(Rect rect) {
        this.mPendingSearchBarBounds = rect;
        WidgetsContainerView widgetsContainerView = this.mWidgetsView;
        if (widgetsContainerView != null) {
            widgetsContainerView.setSearchBarBounds(rect);
        }
    }

    public boolean useVerticalBarLayout() {
        this.mDeviceProfile.getClass();
        return false;
    }

    public void vibrate() {
        View view;
        Vibrator defaultVibrator;
        VibrationEffect createOneShot;
        VibrationEffect createPredefined;
        try {
            if (!isFinishing() && !isDestroyed()) {
                DragLayer dragLayer = this.mDragLayer;
                if (dragLayer != null && dragLayer.isAttachedToWindow()) {
                    view = this.mDragLayer;
                } else if (getWindow() != null) {
                    view = getWindow().getDecorView();
                } else {
                    view = null;
                }
                if (view != null && view.isAttachedToWindow()) {
                    view.performHapticFeedback(1, 1);
                    return;
                }
                Vibrator vibrator = this.mVibrator;
                if (vibrator == null) {
                    try {
                        Context applicationContext = getApplicationContext();
                        if (Build.VERSION.SDK_INT >= 31) {
                            VibratorManager q5 = LD.q(applicationContext.getSystemService("vibrator_manager"));
                            if (q5 != null) {
                                defaultVibrator = q5.getDefaultVibrator();
                                this.mVibrator = defaultVibrator;
                            }
                        } else {
                            this.mVibrator = (Vibrator) applicationContext.getSystemService("vibrator");
                        }
                    } catch (Throwable unused) {
                    }
                    vibrator = this.mVibrator;
                }
                if (vibrator != null && vibrator.hasVibrator()) {
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 29) {
                        createPredefined = VibrationEffect.createPredefined(0);
                        vibrator.vibrate(createPredefined);
                    } else if (i6 >= 26) {
                        createOneShot = VibrationEffect.createOneShot(15L, -1);
                        vibrator.vibrate(createOneShot);
                    } else {
                        vibrator.vibrate(15L);
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0007, code lost:
    
        if (r3 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
    
        if (r1.mBindOnResumeCallbacks.remove(r2) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r1.mBindOnResumeCallbacks.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean waitUntilResume(Runnable runnable, boolean z5) {
        Objects.toString(runnable);
        if (!this.mPaused) {
            return false;
        }
    }

    public static void addDumpLog(String str, String str2, boolean z5) {
        addDumpLog(str, str2, null, z5);
    }

    public void closeFolder(boolean z5) {
        Workspace workspace = this.mWorkspace;
        Folder openFolder = workspace != null ? workspace.getOpenFolder() : null;
        if (openFolder != null) {
            if (openFolder.f16855a0) {
                openFolder.O();
            }
            closeFolder(openFolder, z5);
        } else {
            BlurScreenLayout blurScreenLayout = this.mBlurBackgroundView;
            if (blurScreenLayout == null || !blurScreenLayout.t()) {
                return;
            }
            this.mBlurBackgroundView.r(z5 ? getResources().getInteger(R.integer.config_folderCollapseDuration) : 0, false);
        }
    }

    public boolean showWorkspace(boolean z5, Runnable runnable) {
        Objects.toString(runnable);
        return showWorkspace(-1, z5, runnable);
    }

    public View createShortcut(ViewGroup viewGroup, W2 w22) {
        Objects.toString(viewGroup);
        Objects.toString(w22);
        BubbleTextView bubbleTextView = (BubbleTextView) this.mInflater.inflate(R.layout.app_icon, viewGroup, false);
        bubbleTextView.m0(w22, this.mIconCache, false);
        bubbleTextView.setOnClickListener(this);
        bubbleTextView.setOnFocusChangeListener(this.mFocusHandler);
        bubbleTextView.setLongPressTimeout(1369);
        bubbleTextView.setTextColor(this.mIconTextColor);
        return bubbleTextView;
    }

    public void showOverviewMode(boolean z5, boolean z6) {
        ensureOverviewPanel();
        RunnableC1664w1 runnableC1664w1 = z6 ? new RunnableC1664w1(this, 7) : null;
        this.mWorkspace.setVisibility(0);
        this.mStateTransitionAnimation.r(this.mState, this.mWorkspace.getState(), t3.f19140p, runnableC1664w1);
        this.mState = Q1.f17308l;
    }

    public boolean showWorkspace(int i6, boolean z5) {
        return showWorkspace(i6, z5, null);
    }

    public FastBitmapDrawable createIconDrawable(Bitmap bitmap, int i6, boolean z5) {
        Objects.toString(bitmap);
        FastBitmapDrawable fastBitmapDrawable = new FastBitmapDrawable(this, bitmap, i6, z5);
        fastBitmapDrawable.setFilterBitmap(true);
        resizeIconDrawable(fastBitmapDrawable);
        return fastBitmapDrawable;
    }

    public boolean showWorkspace(int i6, boolean z5, Runnable runnable) {
        Objects.toString(runnable);
        Q1 q12 = this.mState;
        Q1 q13 = Q1.f17308l;
        t3 t3Var = t3.f19136l;
        boolean z6 = (q12 == q13 && this.mWorkspace.getState() == t3Var) ? false : true;
        if (z6) {
            this.mWorkspace.setVisibility(0);
            this.mStateTransitionAnimation.r(this.mState, this.mWorkspace.getState(), t3Var, runnable);
        }
        this.mState = q13;
        this.mUserPresent = true;
        updateAutoAdvanceState();
        if (z6) {
            getWindow().getDecorView().sendAccessibilityEvent(32);
        }
        return z6;
    }

    public AbstractC1584i1 createAppDragInfo(Intent intent, com.luutinhit.launcher6.compat.q qVar) {
        Objects.toString(intent);
        Objects.toString(qVar);
        if (qVar == null) {
            qVar = com.luutinhit.launcher6.compat.q.b();
        }
        com.luutinhit.launcher6.compat.f g = com.luutinhit.launcher6.compat.j.c(this).g(intent, qVar);
        if (g == null) {
            return null;
        }
        return new C1558c(this, g, qVar, this.mIconCache);
    }

    public void closeFolder(Folder folder, boolean z5) {
        FolderIcon folderIcon;
        ValueAnimator valueAnimator;
        Objects.toString(folder);
        if (isOpeningFloatingMenu() || this.showingFloatingMenu) {
            closeFloatingMenuImmediate();
        }
        folder.getInfo().f17266C = false;
        Workspace workspace = this.mWorkspace;
        if (workspace != null) {
            P0 p02 = folder.f16873s;
            Objects.toString(p02);
            folderIcon = (FolderIcon) workspace.Q0(new J0(3, p02));
        } else {
            folderIcon = null;
        }
        if (folderIcon != null) {
            ((L) folderIcon.getLayoutParams()).f17106j = true;
        }
        if (z5) {
            H0 h02 = folder.f16836E;
            Folder folder2 = h02.f16966O0;
            ViewParent parent = folder2.getParent();
            if (parent instanceof DragLayer) {
                DragLayer dragLayer = (DragLayer) parent;
                if (!h02.f16963N || folder2.f16844M != 1 || (valueAnimator = h02.f16951H) == null || !valueAnimator.isRunning()) {
                    if (h02.f16953I == null && h02.f16955J == null) {
                        float a6 = folder2.f16844M == 2 ? 1.0f : m3.n.a(h02.f16973V, 0.005f, 1.0f);
                        h02.d();
                        h02.e();
                        folder2.J();
                        if (dragLayer != null) {
                            dragLayer.getLocationOnScreen(h02.f16987f);
                        }
                        h02.f(dragLayer);
                        h02.c();
                        h02.g(dragLayer);
                        h02.f16949G = 0L;
                        h02.h();
                        h02.p(true);
                        if (!h02.f16970S && dragLayer != null) {
                            h02.f16970S = true;
                            dragLayer.setFolderBackdropFrozen(true);
                        }
                        h02.f16963N = true;
                        h02.f16959L = false;
                        folder2.c0(folder2.getContext().getString(R.string.folder_closed));
                        folder2.f16844M = 1;
                        long max = Math.max(160L, Math.round(m3.n.b(a6) * ((float) 340)));
                        h02.a(a6);
                        h02.r(a6, 0.0f, max, h02.f16980b);
                    } else {
                        h02.k();
                        folder2.K(false);
                    }
                }
            }
        } else {
            BlurScreenLayout blurScreenLayout = this.mBlurBackgroundView;
            if (blurScreenLayout != null && blurScreenLayout.t()) {
                this.mBlurBackgroundView.r(0, false);
            }
            folder.K(false);
        }
        getDragLayer().sendAccessibilityEvent(32);
    }

    public void showPopupToChangeLabel(int i6, CharSequence charSequence) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (this.mEditWidgetLabelDialog == null) {
            this.mEditWidgetLabelDialog = new I3.j(this);
        }
        I3.j jVar = this.mEditWidgetLabelDialog;
        jVar.f1705u = null;
        jVar.f1706v = -1L;
        jVar.f1707w = i6;
        jVar.g(charSequence);
    }
}
