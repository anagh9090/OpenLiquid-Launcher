.class public final LY1/c;
.super LU1/f;
.source "SourceFile"


# static fields
.field public static final s:Lm2/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LP2/e;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    invoke-direct {v0, v1}, LP2/e;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LY1/b;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, v2}, LY1/b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lm2/h;

    .line 15
    .line 16
    const-string v3, "ClientTelemetry.API"

    .line 17
    .line 18
    invoke-direct {v2, v3, v1, v0}, Lm2/h;-><init>(Ljava/lang/String;Landroid/support/v4/media/session/i;LP2/e;)V

    .line 19
    .line 20
    .line 21
    sput-object v2, LY1/c;->s:Lm2/h;

    .line 22
    .line 23
    return-void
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
