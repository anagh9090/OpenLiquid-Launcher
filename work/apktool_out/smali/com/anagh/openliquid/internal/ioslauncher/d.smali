.class public final synthetic Lcom/anagh/openliquid/internal/ioslauncher/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic a:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/d;->a:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/d;->a:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    invoke-static {v0, p1, p2}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->p0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object p1

    return-object p1
.end method
