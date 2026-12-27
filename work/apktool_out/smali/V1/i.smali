.class public final LV1/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public volatile b:Ljava/lang/Object;

.field public volatile c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/os/Looper;Lm2/h;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LT0/b;

    invoke-direct {v0, p1}, LT0/b;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, LV1/i;->a:Ljava/lang/Object;

    .line 2
    iput-object p2, p0, LV1/i;->b:Ljava/lang/Object;

    new-instance p1, LV1/g;

    .line 3
    invoke-static {p3}, LW1/w;->c(Ljava/lang/String;)V

    invoke-direct {p1, p2, p3}, LV1/g;-><init>(Lm2/h;Ljava/lang/String;)V

    iput-object p1, p0, LV1/i;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/emoji2/text/h;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LV1/i;->a:Ljava/lang/Object;

    return-void
.end method
