.class public Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;
.super Lcom/anagh/openliquid/internal/Launcher;
.source "SourceFile"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# static fields
.field private static final MIN_FLING_VELOCITY:I = 0xfa

.field private static final MIN_SNAP_VELOCITY:I = 0x5dc

.field private static final RATING_DIALOG_SHOW_DELAY_MS:J = 0x15eL

.field private static final SCREEN_OFF_PAUSE_WINDOW_MS:J = 0x5dcL

.field private static final TAG:Ljava/lang/String; = "IOSLauncher"


# instance fields
.field private mBeginDragLeftPage:Z

.field private mBeginDragLibraryPage:Z

.field private mCountOpenControlView:I

.field private mDialogWarningWallpaper:Landroidx/appcompat/app/h;

.field private mHasPrepareOpenAnimation:Z

.field private mInputMethodManager:Landroid/view/inputmethod/InputMethodManager;

.field private final mIsRestoringWallpaper:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private mIsResumed:Z

.field private mKeyguardManager:Landroid/app/KeyguardManager;

.field private mLastNightMode:I

.field private mLastPauseUptimeMs:J

.field private mMinFlingVelocity:I

.field private mMinSnapVelocity:I

.field private mNumberShowRateDialog:I

.field private mPendingShowRatingDialog:Z

.field private final mPlayOpenAnimationRunnable:Ljava/lang/Runnable;

.field private mPowerManager:Landroid/os/PowerManager;

.field private mRatingDialog:Landroidx/appcompat/app/h;

.field private mRequestSetDefaultLauncher:Lw3/d0;

.field private final mRestorePosition:Ljava/lang/Runnable;

.field private final mShowRatingDialogRunnable:Ljava/lang/Runnable;

.field private mTinyDB:Lw3/k0;

.field private final mWallpaperExecutor:Ljava/util/concurrent/ExecutorService;

.field mWallpaperManager:Landroid/app/WallpaperManager;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/Launcher;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mCountOpenControlView:I

    .line 6
    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    iput v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mNumberShowRateDialog:I

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mHasPrepareOpenAnimation:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsResumed:Z

    .line 14
    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    iput-wide v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mLastPauseUptimeMs:J

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mBeginDragLeftPage:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mBeginDragLibraryPage:Z

    .line 22
    .line 23
    const/16 v1, 0xfa

    .line 24
    .line 25
    iput v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mMinFlingVelocity:I

    .line 26
    .line 27
    const/16 v1, 0x5dc

    .line 28
    .line 29
    iput v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mMinSnapVelocity:I

    .line 30
    .line 31
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPendingShowRatingDialog:Z

    .line 32
    .line 33
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperExecutor:Ljava/util/concurrent/ExecutorService;

    .line 38
    .line 39
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 40
    .line 41
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsRestoringWallpaper:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 45
    .line 46
    iput v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mLastNightMode:I

    .line 47
    .line 48
    new-instance v0, Lcom/anagh/openliquid/internal/ioslauncher/c;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/c;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mShowRatingDialogRunnable:Ljava/lang/Runnable;

    .line 55
    .line 56
    new-instance v0, Lcom/anagh/openliquid/internal/ioslauncher/c;

    .line 57
    .line 58
    const/4 v1, 0x1

    .line 59
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/c;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPlayOpenAnimationRunnable:Ljava/lang/Runnable;

    .line 63
    .line 64
    new-instance v0, Lcom/anagh/openliquid/internal/ioslauncher/f;

    .line 65
    .line 66
    invoke-direct {v0, p0}, Lcom/anagh/openliquid/internal/ioslauncher/f;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRestorePosition:Ljava/lang/Runnable;

    .line 70
    .line 71
    return-void
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public static bridge synthetic A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRequestSetDefaultLauncher:Lw3/d0;

    return-object p0
.end method

.method public static bridge synthetic B0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRestorePosition:Ljava/lang/Runnable;

    return-object p0
.end method

.method public static bridge synthetic C0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mShowRatingDialogRunnable:Ljava/lang/Runnable;

    return-object p0
.end method

.method public static bridge synthetic D0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/k0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mTinyDB:Lw3/k0;

    return-object p0
.end method

.method public static bridge synthetic E0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/util/concurrent/ExecutorService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperExecutor:Ljava/util/concurrent/ExecutorService;

    return-object p0
.end method

.method public static bridge synthetic F0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mCountOpenControlView:I

    return-void
.end method

.method public static bridge synthetic G0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    return-void
.end method

.method public static bridge synthetic H0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mHasPrepareOpenAnimation:Z

    return-void
.end method

.method public static bridge synthetic I0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsResumed:Z

    return-void
.end method

.method public static bridge synthetic J0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mLastPauseUptimeMs:J

    return-void
.end method

.method public static bridge synthetic K0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPendingShowRatingDialog:Z

    return-void
.end method

.method public static bridge synthetic L0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRatingDialog:Landroidx/appcompat/app/h;

    return-void
.end method

.method public static bridge synthetic M0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lw3/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRequestSetDefaultLauncher:Lw3/d0;

    return-void
.end method

.method public static bridge synthetic N0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lw3/k0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mTinyDB:Lw3/k0;

    return-void
.end method

.method public static bridge synthetic O0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->isMyLauncherDefault()Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic P0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->isScreenOffOrLocked()Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic Q0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->restoreWallpaperOnWorker(Ljava/io/File;)V

    return-void
.end method

.method public static bridge synthetic R0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->scheduleShowRatingDialog()V

    return-void
.end method

.method public static bridge synthetic S0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->showSuggestWallpaperChangeDialog()V

    return-void
.end method

.method public static bridge synthetic T0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->zoomInLauncherView()V

    return-void
.end method

.method public static synthetic access$000(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lcom/anagh/openliquid/internal/appslibrary/n;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Launcher;->populateAppsLibraryFromModelAsync(Lcom/anagh/openliquid/internal/appslibrary/n;)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method private applyWallpaperBitmapOnWorker(Landroid/graphics/Bitmap;IIZ)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_6

    .line 12
    .line 13
    :cond_0
    if-eqz p4, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    const-string v0, "wallpaper"

    .line 20
    .line 21
    const/16 v1, 0x64

    .line 22
    .line 23
    invoke-static {p4, v0, p1, v1}, Ll3/f;->w(Landroid/content/Context;Ljava/lang/String;Landroid/graphics/Bitmap;I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :catch_0
    move-exception p1

    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :catch_1
    move-exception p1

    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result p4

    .line 40
    if-lez p4, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result p4

    .line 46
    if-lez p4, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iget-object p3, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 55
    .line 56
    .line 57
    move-result p4

    .line 58
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-static {p2, p3, p4, v0}, Ll3/f;->q(Landroid/content/Context;Landroid/app/WallpaperManager;II)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    if-lez p2, :cond_3

    .line 67
    .line 68
    if-lez p3, :cond_3

    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object p4

    .line 74
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 75
    .line 76
    invoke-static {p4, v0, p2, p3}, Ll3/f;->q(Landroid/content/Context;Landroid/app/WallpaperManager;II)V

    .line 77
    .line 78
    .line 79
    :cond_3
    :goto_1
    sget-boolean p2, Lcom/anagh/openliquid/internal/f3;->f:Z

    .line 80
    .line 81
    if-eqz p2, :cond_4

    .line 82
    .line 83
    new-instance p3, Landroid/graphics/Rect;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 86
    .line 87
    .line 88
    move-result p4

    .line 89
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    const/4 v1, 0x0

    .line 94
    invoke-direct {p3, v1, v1, p4, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 95
    .line 96
    .line 97
    iget-object p4, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 98
    .line 99
    invoke-static {p4, p1, p3}, Lcom/anagh/openliquid/internal/compat/u;->k(Landroid/app/WallpaperManager;Landroid/graphics/Bitmap;Landroid/graphics/Rect;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_4
    iget-object p3, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 104
    .line 105
    invoke-virtual {p3, p1}, Landroid/app/WallpaperManager;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 106
    .line 107
    .line 108
    :goto_2
    if-eqz p2, :cond_6

    .line 109
    .line 110
    iget-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 111
    .line 112
    invoke-static {p1}, Lcom/anagh/openliquid/internal/compat/u;->a(Landroid/app/WallpaperManager;)I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    iget-object p2, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mTinyDB:Lw3/k0;

    .line 117
    .line 118
    if-eqz p2, :cond_5

    .line 119
    .line 120
    const-string p3, "wallpaper_id"

    .line 121
    .line 122
    invoke-virtual {p2, p1, p3}, Lw3/k0;->h(ILjava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_5
    new-instance p2, Landroid/content/Intent;

    .line 126
    .line 127
    const-string p3, "com.anagh.openliquid.MY_ACTION_WALLPAPER_CHANGED"

    .line 128
    .line 129
    invoke-direct {p2, p3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    invoke-virtual {p2, p3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 137
    .line 138
    .line 139
    const-string p3, "extra_sync_prefs_only"

    .line 140
    .line 141
    const/4 p4, 0x1

    .line 142
    invoke-virtual {p2, p3, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 143
    .line 144
    .line 145
    const-string p3, "extra_wallpaper_id"

    .line 146
    .line 147
    invoke-virtual {p2, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0, p2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 151
    .line 152
    .line 153
    :cond_6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    if-eqz p1, :cond_7

    .line 158
    .line 159
    invoke-virtual {p1}, Ll3/f;->y()V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    goto :goto_6

    .line 167
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    goto :goto_6

    .line 171
    :goto_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    :cond_7
    :goto_6
    return-void
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public static synthetic h0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$showSuggestWallpaperChangeDialog$8(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic i0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$new$0()V

    return-void
.end method

.method private isMyLauncherDefault()Z
    .locals 1

    .line 1
    invoke-static {p0}, Lw3/j0;->v(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method private isScreenOffOrLocked()Z
    .locals 4

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->k:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPowerManager:Landroid/os/PowerManager;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/os/PowerManager;->isInteractive()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    :goto_0
    const/4 v0, 0x1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPowerManager:Landroid/os/PowerManager;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/os/PowerManager;->isScreenOn()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :goto_1
    iget-object v3, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mKeyguardManager:Landroid/app/KeyguardManager;

    .line 33
    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    invoke-virtual {v3}, Landroid/app/KeyguardManager;->isKeyguardLocked()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/4 v3, 0x0

    .line 45
    :goto_2
    if-nez v0, :cond_4

    .line 46
    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    return v1

    .line 51
    :cond_4
    :goto_3
    return v2
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public static synthetic j0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lcom/anagh/openliquid/internal/Workspace;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$refreshUiForNightModeChange$3(Lcom/anagh/openliquid/internal/Workspace;IZ)V

    return-void
.end method

.method public static synthetic k0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$new$2()V

    return-void
.end method

.method public static synthetic l0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$showSuggestWallpaperChangeDialog$9(Landroid/view/View;)V

    return-void
.end method

.method private synthetic lambda$new$0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRatingDialog:Landroidx/appcompat/app/h;

    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method private synthetic lambda$new$1()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPendingShowRatingDialog:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsResumed:Z

    .line 8
    .line 9
    if-eqz v0, :cond_8

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_8

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_8

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->isScreenOffOrLocked()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_8

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mTinyDB:Lw3/k0;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    if-eqz v0, :cond_7

    .line 51
    .line 52
    const-string v2, "not_show_exit_dialog"

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Lw3/k0;->b(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRequestSetDefaultLauncher:Lw3/d0;

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {v0}, Lw3/d0;->b()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_8

    .line 70
    .line 71
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 72
    .line 73
    if-eqz v0, :cond_5

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_8

    .line 80
    .line 81
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRatingDialog:Landroidx/appcompat/app/h;

    .line 82
    .line 83
    if-eqz v0, :cond_6

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_6

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_6
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPendingShowRatingDialog:Z

    .line 93
    .line 94
    iput v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mCountOpenControlView:I

    .line 95
    .line 96
    iget v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mNumberShowRateDialog:I

    .line 97
    .line 98
    add-int/lit8 v0, v0, 0x8

    .line 99
    .line 100
    iput v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mNumberShowRateDialog:I

    .line 101
    .line 102
    new-instance v0, Lcom/anagh/openliquid/internal/ioslauncher/c;

    .line 103
    .line 104
    const/4 v1, 0x3

    .line 105
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/c;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V

    .line 106
    .line 107
    .line 108
    invoke-static {p0, v0}, Lcom/bumptech/glide/d;->U(Landroid/content/Context;Ljava/lang/Runnable;)Landroidx/appcompat/app/h;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRatingDialog:Landroidx/appcompat/app/h;

    .line 113
    .line 114
    return-void

    .line 115
    :cond_7
    :goto_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPendingShowRatingDialog:Z

    .line 116
    .line 117
    :cond_8
    :goto_1
    return-void
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method private synthetic lambda$new$2()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mHasPrepareOpenAnimation:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsResumed:Z

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->isScreenOffOrLocked()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mHasPrepareOpenAnimation:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->playOpenAnimation()V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method private lambda$refreshUiForNightModeChange$3(Lcom/anagh/openliquid/internal/Workspace;IZ)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_3

    .line 14
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    if-ge v1, v0, :cond_3

    .line 20
    .line 21
    if-ne v1, p2, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    instance-of v3, v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 29
    .line 30
    if-eqz v3, :cond_2

    .line 31
    .line 32
    check-cast v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-direct {p0, v2}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->refreshContainerWidgetsForNightMode(Lcom/anagh/openliquid/internal/V2;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    if-nez p3, :cond_4

    .line 48
    .line 49
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 50
    .line 51
    if-eqz p1, :cond_4

    .line 52
    .line 53
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->refreshWidgetTreeForNightMode(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    :cond_4
    :goto_3
    return-void
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method

.method private synthetic lambda$setupNavigationBarObserver$4(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Launcher;->isHideNavigation:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->hasWindowFocus()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, LI3/s;->a()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/ads/ln;->i(Landroid/view/WindowInsets;I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-static {}, LI3/s;->v()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/ads/ln;->i(Landroid/view/WindowInsets;I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Launcher;->applyNavigationBarVisibility(Z)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p1, p2}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method private synthetic lambda$setupNavigationBarObserver$5()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Launcher;->isHideNavigation:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->hasWindowFocus()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Launcher;->applyNavigationBarVisibility(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method private synthetic lambda$setupNavigationBarObserver$6(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Launcher;->isHideNavigation:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->hasWindowFocus()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    and-int/lit8 p2, p2, 0x2

    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    new-instance p2, Lcom/anagh/openliquid/internal/ioslauncher/c;

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-direct {p2, p0, v0}, Lcom/anagh/openliquid/internal/ioslauncher/c;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method private synthetic lambda$showSuggestWallpaperChangeDialog$7(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mTinyDB:Lw3/k0;

    .line 2
    .line 3
    const-string v0, "not_show_suggest_blur_effect_dialog"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p1, v0, v1}, Lw3/k0;->g(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroid/content/Intent;

    .line 10
    .line 11
    const-string v0, "com.anagh.openliquid.MY_ACTION_WALLPAPER_CHANGED"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    const-string v0, "extra_sync_prefs_only"

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    const-string v0, "extra_not_show_blur_dialog"

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 39
    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 43
    .line 44
    return-void
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method private synthetic lambda$showSuggestWallpaperChangeDialog$8(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 8
    .line 9
    return-void
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method private synthetic lambda$showSuggestWallpaperChangeDialog$9(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 8
    .line 9
    new-instance p1, Landroid/content/Intent;

    .line 10
    .line 11
    const-class v0, Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 12
    .line 13
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static synthetic m0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$showSuggestWallpaperChangeDialog$7(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic n0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$setupNavigationBarObserver$6(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic o0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$new$1()V

    return-void
.end method

.method public static synthetic p0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$setupNavigationBarObserver$4(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic q0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->lambda$setupNavigationBarObserver$5()V

    return-void
.end method

.method public static bridge synthetic r0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mCountOpenControlView:I

    return p0
.end method

.method private refreshContainerWidgetsForNightMode(Lcom/anagh/openliquid/internal/V2;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    instance-of v3, v2, Lcom/anagh/openliquid/internal/a2;

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    invoke-direct {p0, v2}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->refreshWidgetTreeForNightMode(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    :goto_1
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method private refreshUiForNightModeChange()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRatingDialog:Landroidx/appcompat/app/h;

    .line 10
    .line 11
    invoke-static {v1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRatingDialog:Landroidx/appcompat/app/h;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 23
    .line 24
    if-eqz v0, :cond_5

    .line 25
    .line 26
    invoke-direct {p0, v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->refreshWidgetTreeForNightMode(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto :goto_3

    .line 32
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->Y0()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v2, 0x0

    .line 47
    :goto_0
    if-eqz v2, :cond_2

    .line 48
    .line 49
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    invoke-direct {p0, v3}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->refreshWidgetTreeForNightMode(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    instance-of v4, v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 62
    .line 63
    if-eqz v4, :cond_3

    .line 64
    .line 65
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 66
    .line 67
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-direct {p0, v3}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->refreshContainerWidgetsForNightMode(Lcom/anagh/openliquid/internal/V2;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    if-eqz v3, :cond_4

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    goto :goto_2

    .line 89
    :cond_4
    move-object v3, v0

    .line 90
    :goto_2
    new-instance v4, Lcom/anagh/openliquid/internal/ioslauncher/b;

    .line 91
    .line 92
    invoke-direct {v4, p0, v0, v1, v2}, Lcom/anagh/openliquid/internal/ioslauncher/b;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lcom/anagh/openliquid/internal/Workspace;IZ)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3, v4}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    :cond_5
    return-void
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method private refreshWidgetTreeForNightMode(Landroid/view/View;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, LD3/d;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p1, LD3/d;

    .line 10
    .line 11
    invoke-virtual {p1, v1}, LD3/y;->j0(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    check-cast p1, Landroid/view/ViewGroup;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    :goto_0
    if-ge v1, v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-direct {p0, v2}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->refreshWidgetTreeForNightMode(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    :goto_1
    return-void
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method private resolveTargetWallpaperSize()[I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ll3/f;->n(Landroid/content/Context;)[I

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method private restoreWallpaperOnWorker(Ljava/io/File;)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->resolveTargetWallpaperSize()[I

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    aget v3, v2, v1

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    aget v2, v2, v4

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 21
    .line 22
    .line 23
    move-result-wide v5

    .line 24
    const-wide/16 v7, 0x0

    .line 25
    .line 26
    cmp-long v9, v5, v7

    .line 27
    .line 28
    if-lez v9, :cond_0

    .line 29
    .line 30
    invoke-static {p1, v3, v2}, Ll3/f;->g(Ljava/io/File;II)Landroid/graphics/Bitmap;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_4

    .line 45
    :cond_0
    :goto_0
    if-nez v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {p1, v3, v2}, Ll3/f;->h(Landroid/content/Context;II)Landroid/graphics/Bitmap;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    move-object v0, p1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    const/4 v4, 0x0

    .line 58
    :goto_1
    if-eqz v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_2
    invoke-direct {p0, v0, v3, v2, v4}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->applyWallpaperBitmapOnWorker(Landroid/graphics/Bitmap;IIZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_3

    .line 75
    .line 76
    :goto_2
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 77
    .line 78
    .line 79
    :cond_3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsRestoringWallpaper:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 80
    .line 81
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_4
    :goto_3
    if-eqz v0, :cond_3

    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-nez p1, :cond_3

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :goto_4
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 95
    .line 96
    .line 97
    if-eqz v0, :cond_5

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-nez p1, :cond_5

    .line 104
    .line 105
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 106
    .line 107
    .line 108
    :cond_5
    iget-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsRestoringWallpaper:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 109
    .line 110
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :catchall_1
    move-exception p1

    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-nez v2, :cond_6

    .line 122
    .line 123
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 124
    .line 125
    .line 126
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsRestoringWallpaper:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 129
    .line 130
    .line 131
    throw p1
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public static bridge synthetic s0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Landroidx/appcompat/app/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    return-object p0
.end method

.method private scheduleShowRatingDialog()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPendingShowRatingDialog:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mShowRatingDialogRunnable:Ljava/lang/Runnable;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mShowRatingDialogRunnable:Ljava/lang/Runnable;

    .line 24
    .line 25
    const-wide/16 v2, 0x15e

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
    .line 31
    .line 32
    .line 33
.end method

.method private setupNavigationBarObserver()V
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v2, 0x1e

    .line 12
    .line 13
    if-lt v1, v2, :cond_0

    .line 14
    .line 15
    new-instance v1, Lcom/anagh/openliquid/internal/ioslauncher/d;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/anagh/openliquid/internal/ioslauncher/d;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v1, Lcom/anagh/openliquid/internal/ioslauncher/e;

    .line 27
    .line 28
    invoke-direct {v1, p0, v0}, Lcom/anagh/openliquid/internal/ioslauncher/e;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnSystemUiVisibilityChangeListener(Landroid/view/View$OnSystemUiVisibilityChangeListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    return-void
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method private showSuggestWallpaperChangeDialog()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mTinyDB:Lw3/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    iget-object v0, v0, Lw3/k0;->a:Landroid/content/SharedPreferences;

    .line 6
    .line 7
    const-string v1, "not_show_suggest_blur_effect_dialog"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x0

    .line 35
    const v3, 0x7f0d006a

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const v1, 0x7f0a0180

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 50
    .line 51
    const v3, 0x7f0a017d

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Landroidx/appcompat/widget/AppCompatImageView;

    .line 59
    .line 60
    const v4, 0x7f0a0173

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, Landroid/widget/TextView;

    .line 68
    .line 69
    const v5, 0x7f0a017f

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    check-cast v5, Landroid/widget/TextView;

    .line 77
    .line 78
    const v6, 0x7f0a016a

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    check-cast v6, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 86
    .line 87
    const v7, 0x7f0a016b

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    check-cast v7, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 95
    .line 96
    const v8, 0x7f0a016c

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    check-cast v8, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 104
    .line 105
    invoke-static {p0}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    invoke-static {v1, v9}, Lcom/bumptech/glide/d;->a0(Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;Z)V

    .line 110
    .line 111
    .line 112
    invoke-static {v4, v9}, Lcom/bumptech/glide/d;->f0(Landroid/widget/TextView;Z)V

    .line 113
    .line 114
    .line 115
    invoke-static {v5, v9}, Lcom/bumptech/glide/d;->c0(Landroid/widget/TextView;Z)V

    .line 116
    .line 117
    .line 118
    invoke-static {v6, v9}, Lcom/bumptech/glide/d;->X(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 119
    .line 120
    .line 121
    invoke-static {v7, v9}, Lcom/bumptech/glide/d;->X(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 122
    .line 123
    .line 124
    invoke-static {v8, v9}, Lcom/bumptech/glide/d;->d0(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 125
    .line 126
    .line 127
    if-eqz v3, :cond_3

    .line 128
    .line 129
    if-eqz v9, :cond_2

    .line 130
    .line 131
    const v1, 0x7f0602ca

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_2
    const v1, 0x7f0602cb

    .line 136
    .line 137
    .line 138
    :goto_0
    invoke-static {p0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-static {v3, v1}, Landroid/support/v4/media/session/i;->H(Landroid/widget/ImageView;Landroid/content/res/ColorStateList;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :catchall_0
    move-exception v0

    .line 151
    goto :goto_2

    .line 152
    :cond_3
    :goto_1
    new-instance v1, LE1/h;

    .line 153
    .line 154
    invoke-direct {v1, p0}, LE1/h;-><init>(Landroid/content/Context;)V

    .line 155
    .line 156
    .line 157
    iget-object v3, v1, LE1/h;->l:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v3, Landroidx/appcompat/app/d;

    .line 160
    .line 161
    iput-object v0, v3, Landroidx/appcompat/app/d;->k:Landroid/view/View;

    .line 162
    .line 163
    iput-boolean v2, v3, Landroidx/appcompat/app/d;->f:Z

    .line 164
    .line 165
    invoke-virtual {v1}, LE1/h;->f()Landroidx/appcompat/app/h;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    iput-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 170
    .line 171
    invoke-static {v0}, Lcom/bumptech/glide/d;->M(Landroid/app/Dialog;)V

    .line 172
    .line 173
    .line 174
    if-eqz v7, :cond_4

    .line 175
    .line 176
    new-instance v0, Lcom/anagh/openliquid/internal/ioslauncher/a;

    .line 177
    .line 178
    const/4 v1, 0x2

    .line 179
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/a;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v7, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 183
    .line 184
    .line 185
    :cond_4
    if-eqz v6, :cond_5

    .line 186
    .line 187
    new-instance v0, Lcom/anagh/openliquid/internal/ioslauncher/a;

    .line 188
    .line 189
    const/4 v1, 0x0

    .line 190
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/a;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v6, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 194
    .line 195
    .line 196
    :cond_5
    if-eqz v8, :cond_6

    .line 197
    .line 198
    new-instance v0, Lcom/anagh/openliquid/internal/ioslauncher/a;

    .line 199
    .line 200
    const/4 v1, 0x1

    .line 201
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/a;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v8, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 205
    .line 206
    .line 207
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 208
    .line 209
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 210
    .line 211
    .line 212
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mDialogWarningWallpaper:Landroidx/appcompat/app/h;

    .line 213
    .line 214
    invoke-static {v0, p0, v2}, Lcom/bumptech/glide/d;->b(Landroid/app/Dialog;Landroid/content/Context;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    :cond_7
    :goto_3
    return-void
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public static bridge synthetic t0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mHasPrepareOpenAnimation:Z

    return p0
.end method

.method public static bridge synthetic u0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsRestoringWallpaper:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object p0
.end method

.method public static bridge synthetic v0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsResumed:Z

    return p0
.end method

.method public static bridge synthetic w0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mLastPauseUptimeMs:J

    return-wide v0
.end method

.method public static bridge synthetic x0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mNumberShowRateDialog:I

    return p0
.end method

.method public static bridge synthetic y0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPlayOpenAnimationRunnable:Ljava/lang/Runnable;

    return-object p0
.end method

.method public static bridge synthetic z0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Landroidx/appcompat/app/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRatingDialog:Landroidx/appcompat/app/h;

    return-object p0
.end method

.method private zoomInLauncherView()V
    .locals 2

    .line 1
    invoke-static {}, Lf5/d;->b()Lf5/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "OPEN_ANIM"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lf5/d;->e(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/high16 v1, 0x3f800000    # 1.0f

    .line 25
    .line 26
    cmpl-float v0, v0, v1

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getScaleY()F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    cmpl-float v0, v0, v1

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleX(F)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleY(F)V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method


# virtual methods
.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget v0, p1, Landroid/content/res/Configuration;->uiMode:I

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/res/Configuration;->getLayoutDirection()I

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/anagh/openliquid/internal/f3;->z(Landroid/content/res/Resources;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Launcher;->isRTL:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 28
    .line 29
    const/high16 v1, 0x437a0000    # 250.0f

    .line 30
    .line 31
    mul-float v1, v1, v0

    .line 32
    .line 33
    float-to-int v1, v1

    .line 34
    iput v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mMinFlingVelocity:I

    .line 35
    .line 36
    const v1, 0x44bb8000    # 1500.0f

    .line 37
    .line 38
    .line 39
    mul-float v0, v0, v1

    .line 40
    .line 41
    float-to-int v0, v0

    .line 42
    iput v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mMinSnapVelocity:I

    .line 43
    .line 44
    iget v0, p1, Landroid/content/res/Configuration;->uiMode:I

    .line 45
    .line 46
    and-int/lit8 v0, v0, 0x30

    .line 47
    .line 48
    iget v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mLastNightMode:I

    .line 49
    .line 50
    if-eq v0, v1, :cond_0

    .line 51
    .line 52
    iput v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mLastNightMode:I

    .line 53
    .line 54
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->refreshUiForNightModeChange()V

    .line 55
    .line 56
    .line 57
    :cond_0
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Launcher;->syncGeometryForConfigOrResume(Landroid/content/res/Configuration;)Z

    .line 58
    .line 59
    .line 60
    return-void
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/Window;->setExitTransition(Landroid/transition/Transition;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/Window;->setEnterTransition(Landroid/transition/Transition;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Landroid/view/Window;->setAllowReturnTransitionOverlap(Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, v1}, Landroid/view/Window;->setAllowEnterTransitionOverlap(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-wide/16 v1, 0x0

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/view/Window;->setTransitionBackgroundFadeDuration(J)V

    .line 42
    .line 43
    .line 44
    :cond_0
    new-instance v0, Lcom/anagh/openliquid/internal/ioslauncher/i;

    .line 45
    .line 46
    invoke-direct {v0, p0}, Lcom/anagh/openliquid/internal/ioslauncher/i;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Launcher;->setLauncherCallbacks(Lcom/anagh/openliquid/internal/e2;)Z

    .line 50
    .line 51
    .line 52
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onCreate(Landroid/os/Bundle;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->isDuplicateInstance()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    const-string p1, "power"

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Landroid/os/PowerManager;

    .line 69
    .line 70
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPowerManager:Landroid/os/PowerManager;

    .line 71
    .line 72
    const-string p1, "keyguard"

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Landroid/app/KeyguardManager;

    .line 79
    .line 80
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mKeyguardManager:Landroid/app/KeyguardManager;

    .line 81
    .line 82
    const-string p1, "input_method"

    .line 83
    .line 84
    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 89
    .line 90
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mInputMethodManager:Landroid/view/inputmethod/InputMethodManager;

    .line 91
    .line 92
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->setupNavigationBarObserver()V

    .line 93
    .line 94
    .line 95
    const/4 p1, 0x1

    .line 96
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Launcher;->applyNavigationBarVisibility(Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 108
    .line 109
    const/high16 v0, 0x437a0000    # 250.0f

    .line 110
    .line 111
    mul-float v0, v0, p1

    .line 112
    .line 113
    float-to-int v0, v0

    .line 114
    iput v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mMinFlingVelocity:I

    .line 115
    .line 116
    const v0, 0x44bb8000    # 1500.0f

    .line 117
    .line 118
    .line 119
    mul-float p1, p1, v0

    .line 120
    .line 121
    float-to-int p1, p1

    .line 122
    iput p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mMinSnapVelocity:I

    .line 123
    .line 124
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iget p1, p1, Landroid/content/res/Configuration;->uiMode:I

    .line 133
    .line 134
    and-int/lit8 p1, p1, 0x30

    .line 135
    .line 136
    iput p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mLastNightMode:I

    .line 137
    .line 138
    return-void
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public onWindowVisibilityChanged(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public playOpenAnimation()V
    .locals 5

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Hotseat;->m0()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_2

    .line 25
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getAllShortcutAndWidgetContainers()Ljava/util/ArrayList;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const/4 v2, 0x0

    .line 44
    :cond_1
    :goto_1
    if-ge v2, v1, :cond_3

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    check-cast v3, Lcom/anagh/openliquid/internal/V2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    :try_start_1
    iget-boolean v4, v3, Lcom/anagh/openliquid/internal/V2;->w:Z

    .line 57
    .line 58
    if-eqz v4, :cond_1

    .line 59
    .line 60
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/V2;->i()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catchall_1
    :try_start_2
    iget-object v4, v3, Lcom/anagh/openliquid/internal/V2;->A:Landroid/animation/ValueAnimator;

    .line 65
    .line 66
    if-eqz v4, :cond_2

    .line 67
    .line 68
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->cancel()V

    .line 69
    .line 70
    .line 71
    const/4 v4, 0x0

    .line 72
    iput-object v4, v3, Lcom/anagh/openliquid/internal/V2;->A:Landroid/animation/ValueAnimator;

    .line 73
    .line 74
    :cond_2
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/V2;->d()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRestorePosition:Ljava/lang/Runnable;

    .line 82
    .line 83
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 84
    .line 85
    .line 86
    :cond_3
    return-void
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public prepareOpenAnimation()V
    .locals 5

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Launcher;->isUnlockAnim:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto/16 :goto_4

    .line 14
    .line 15
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getCurrentWorkspaceScreen()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->Y0()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getDefaultPage()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    goto/16 :goto_3

    .line 34
    .line 35
    :cond_2
    :goto_0
    if-ltz v1, :cond_a

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-ge v1, v2, :cond_a

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    instance-of v1, v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 48
    .line 49
    if-eqz v1, :cond_a

    .line 50
    .line 51
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_a

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    const/4 v2, 0x1

    .line 64
    const/4 v3, 0x0

    .line 65
    if-nez v1, :cond_4

    .line 66
    .line 67
    :cond_3
    const/4 v1, 0x0

    .line 68
    goto :goto_1

    .line 69
    :cond_4
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    instance-of v4, v1, Lo3/d;

    .line 74
    .line 75
    if-nez v4, :cond_5

    .line 76
    .line 77
    instance-of v1, v1, Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 78
    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    :cond_5
    const/4 v1, 0x1

    .line 82
    :goto_1
    if-nez v1, :cond_a

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/V2;->j()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v1, :cond_7

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 98
    .line 99
    if-eqz v4, :cond_6

    .line 100
    .line 101
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->cancel()V

    .line 102
    .line 103
    .line 104
    const/4 v4, 0x0

    .line 105
    iput-object v4, v1, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 106
    .line 107
    :cond_6
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 108
    .line 109
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Hotseat;->n0()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Hotseat;->j0()F

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    invoke-virtual {v1, v4}, Lcom/anagh/openliquid/internal/Hotseat;->setTranslationY(F)V

    .line 117
    .line 118
    .line 119
    const/4 v4, 0x0

    .line 120
    invoke-virtual {v1, v4}, Landroid/view/View;->setAlpha(F)V

    .line 121
    .line 122
    .line 123
    :cond_7
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/V2;->w:Z

    .line 124
    .line 125
    if-nez v0, :cond_9

    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_8

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 138
    .line 139
    if-eqz v0, :cond_8

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_8
    const/4 v2, 0x0

    .line 143
    :cond_9
    :goto_2
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mHasPrepareOpenAnimation:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 144
    .line 145
    return-void

    .line 146
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    :cond_a
    :goto_4
    return-void
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperExecutor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public trySchedulePlayOpenAnimation()V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mHasPrepareOpenAnimation:Z

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mIsResumed:Z

    .line 6
    .line 7
    if-eqz v0, :cond_8

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->isScreenOffOrLocked()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_8

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPlayOpenAnimationRunnable:Ljava/lang/Runnable;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRestorePosition:Ljava/lang/Runnable;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x1

    .line 46
    const/4 v2, 0x2

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 62
    .line 63
    if-nez v3, :cond_1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Hotseat;->n0()V

    .line 67
    .line 68
    .line 69
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 70
    .line 71
    if-nez v3, :cond_2

    .line 72
    .line 73
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/Hotseat;->h1:Z

    .line 74
    .line 75
    if-nez v3, :cond_2

    .line 76
    .line 77
    invoke-virtual {v0}, Landroid/view/View;->getLayerType()I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-nez v3, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_2

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-lez v3, :cond_2

    .line 94
    .line 95
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-lez v3, :cond_2

    .line 100
    .line 101
    invoke-static {v2, v0}, Lcom/anagh/openliquid/internal/S1;->e(ILandroid/view/View;)V

    .line 102
    .line 103
    .line 104
    invoke-static {v0}, Lcom/anagh/openliquid/internal/S1;->d(Landroid/view/View;)V

    .line 105
    .line 106
    .line 107
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/Hotseat;->h1:Z

    .line 108
    .line 109
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-eqz v0, :cond_7

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getAllShortcutAndWidgetContainers()Ljava/util/ArrayList;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    const/4 v4, 0x0

    .line 128
    const/4 v5, 0x0

    .line 129
    :cond_3
    :goto_1
    if-ge v5, v3, :cond_7

    .line 130
    .line 131
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    add-int/lit8 v5, v5, 0x1

    .line 136
    .line 137
    check-cast v6, Lcom/anagh/openliquid/internal/V2;

    .line 138
    .line 139
    if-eqz v6, :cond_3

    .line 140
    .line 141
    iget-boolean v7, v6, Lcom/anagh/openliquid/internal/V2;->w:Z

    .line 142
    .line 143
    if-eqz v7, :cond_3

    .line 144
    .line 145
    if-eqz v7, :cond_3

    .line 146
    .line 147
    iget v7, v6, Lcom/anagh/openliquid/internal/V2;->H:I

    .line 148
    .line 149
    if-gtz v7, :cond_4

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_4
    const/4 v7, 0x0

    .line 153
    invoke-virtual {v6, v7}, Lcom/anagh/openliquid/internal/V2;->r(F)V

    .line 154
    .line 155
    .line 156
    const/4 v7, 0x0

    .line 157
    :goto_2
    iget v8, v6, Lcom/anagh/openliquid/internal/V2;->H:I

    .line 158
    .line 159
    if-ge v7, v8, :cond_3

    .line 160
    .line 161
    iget-object v8, v6, Lcom/anagh/openliquid/internal/V2;->B:[Landroid/view/View;

    .line 162
    .line 163
    aget-object v8, v8, v7

    .line 164
    .line 165
    iget-object v9, v6, Lcom/anagh/openliquid/internal/V2;->G:[Z

    .line 166
    .line 167
    aget-boolean v9, v9, v7

    .line 168
    .line 169
    if-nez v9, :cond_6

    .line 170
    .line 171
    if-eqz v8, :cond_6

    .line 172
    .line 173
    invoke-virtual {v8}, Landroid/view/View;->isAttachedToWindow()Z

    .line 174
    .line 175
    .line 176
    move-result v9

    .line 177
    if-eqz v9, :cond_6

    .line 178
    .line 179
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 180
    .line 181
    .line 182
    move-result v9

    .line 183
    if-lez v9, :cond_6

    .line 184
    .line 185
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 186
    .line 187
    .line 188
    move-result v9

    .line 189
    if-lez v9, :cond_6

    .line 190
    .line 191
    invoke-virtual {v8}, Landroid/view/View;->getLayerType()I

    .line 192
    .line 193
    .line 194
    move-result v9

    .line 195
    if-nez v9, :cond_6

    .line 196
    .line 197
    instance-of v9, v8, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 198
    .line 199
    if-eqz v9, :cond_5

    .line 200
    .line 201
    move-object v9, v8

    .line 202
    check-cast v9, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 203
    .line 204
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 205
    .line 206
    .line 207
    move-result v9

    .line 208
    if-nez v9, :cond_6

    .line 209
    .line 210
    :cond_5
    invoke-static {v2, v8}, Lcom/anagh/openliquid/internal/S1;->e(ILandroid/view/View;)V

    .line 211
    .line 212
    .line 213
    invoke-static {v8}, Lcom/anagh/openliquid/internal/S1;->d(Landroid/view/View;)V

    .line 214
    .line 215
    .line 216
    iget-object v8, v6, Lcom/anagh/openliquid/internal/V2;->G:[Z

    .line 217
    .line 218
    aput-boolean v1, v8, v7

    .line 219
    .line 220
    :cond_6
    add-int/lit8 v7, v7, 0x1

    .line 221
    .line 222
    goto :goto_2

    .line 223
    :cond_7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mPlayOpenAnimationRunnable:Ljava/lang/Runnable;

    .line 228
    .line 229
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mRestorePosition:Ljava/lang/Runnable;

    .line 237
    .line 238
    const-wide/16 v2, 0x4b0

    .line 239
    .line 240
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    .line 241
    .line 242
    .line 243
    :cond_8
    :goto_3
    return-void
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method
