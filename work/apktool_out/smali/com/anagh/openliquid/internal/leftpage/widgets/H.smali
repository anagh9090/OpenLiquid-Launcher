.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/session/MediaSessionManager$OnActiveSessionsChangedListener;


# instance fields
.field public final synthetic a:Lcom/anagh/openliquid/internal/leftpage/widgets/N;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/H;->a:Lcom/anagh/openliquid/internal/leftpage/widgets/N;

    return-void
.end method


# virtual methods
.method public final onActiveSessionsChanged(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/H;->a:Lcom/anagh/openliquid/internal/leftpage/widgets/N;

    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/N;->o(Ljava/util/List;)V

    return-void
.end method
