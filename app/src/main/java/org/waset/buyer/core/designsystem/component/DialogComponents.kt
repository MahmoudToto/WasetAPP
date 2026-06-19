package org.waset.buyer.core.designsystem.component

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun WasetConfirmDialog(
    title: String,
    message: String,
    confirmText: String,
    dismissText: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = { WasetPrimaryButton(text = confirmText, onClick = onConfirm) },
        dismissButton = { WasetOutlinedButton(text = dismissText, onClick = onDismiss) },
    )
}

@Composable
fun WasetErrorDialog(
    title: String,
    message: String,
    onDismiss: () -> Unit,
) {
    WasetConfirmDialog(
        title = title,
        message = message,
        confirmText = title,
        dismissText = message,
        onConfirm = onDismiss,
        onDismiss = onDismiss,
    )
}

@Composable
fun WasetSuccessDialog(
    title: String,
    message: String,
    onDismiss: () -> Unit,
) {
    WasetConfirmDialog(
        title = title,
        message = message,
        confirmText = title,
        dismissText = message,
        onConfirm = onDismiss,
        onDismiss = onDismiss,
    )
}

@Composable
fun WasetAddressBottomSheet(content: @Composable () -> Unit) {
    content()
}

@Composable
fun WasetSortBottomSheet(content: @Composable () -> Unit) {
    content()
}

@Composable
fun WasetFilterBottomSheet(content: @Composable () -> Unit) {
    content()
}

@Composable
fun WasetLanguageBottomSheet(content: @Composable () -> Unit) {
    content()
}

@Composable
fun WasetThemeBottomSheet(content: @Composable () -> Unit) {
    content()
}
