.class public abstract Lcom/anagh/openliquid/internal/core/NativeSecurityVault;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    :try_start_0
    const-string v0, "renderscript-toolkit"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    sput-boolean v0, Lcom/anagh/openliquid/internal/core/NativeSecurityVault;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    return-void

    .line 10
    :catchall_0
    const/4 v0, 0x0

    .line 11
    sput-boolean v0, Lcom/anagh/openliquid/internal/core/NativeSecurityVault;->a:Z

    .line 12
    .line 13
    return-void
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

.method public static native nativeGetBtnCopyLabel()Ljava/lang/String;
.end method

.method public static native nativeGetBtnSendLabel()Ljava/lang/String;
.end method

.method public static native nativeGetDeveloperClaimReport(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native nativeGetDeveloperEmail()Ljava/lang/String;
.end method

.method public static native nativeGetDialogTitle()Ljava/lang/String;
.end method

.method public static native nativeGetEmailSubject()Ljava/lang/String;
.end method

.method public static native nativeGetToastCopiedMsg()Ljava/lang/String;
.end method

.method public static native nativeInitSecurity(Ljava/lang/Object;)Z
.end method
