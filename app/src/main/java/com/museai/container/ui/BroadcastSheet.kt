package com.museai.container.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

/**
 * Bottom sheet "Satu Perintah, Semua Akun": tulis satu perintah, pilih akun
 * target, lalu kirim sebagai pesan chat ke Muse di setiap akun — berurutan,
 * satu per satu. Status per akun ditampilkan langsung di sheet ini.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BroadcastSheet(
    accounts: List<MuseAccount>,
    cookieAccountIds: Set<String>,
    results: List<BroadcastResult>,
    isBroadcasting: Boolean,
    onDismiss: () -> Unit,
    onSend: (command: String, targetAccountIds: List<String>) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var command by remember { mutableStateOf("") }
    var selectedIds by remember {
        mutableStateOf(
            accounts
                .filter { (it.status == AccountStatus.ACTIVE || it.id in cookieAccountIds) && !it.sessionExpired }
                .map { it.id }
                .toSet()
        )
    }

    val trimmedCommand = command.trim()
    val sentCount = results.count { it.status == BroadcastStatus.SENT }
    val failedCount = results.count { it.status == BroadcastStatus.FAILED }
    val expiredCount = results.count { it.status == BroadcastStatus.EXPIRED }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MuseColors.SurfaceWhite,
        contentColor = MuseColors.Ink,
        shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Send,
                        contentDescription = null,
                        tint = MuseColors.Blue,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "Kirim Perintah ke Semua Akun",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MuseColors.Ink
                    )
                }
                Text(
                    text = "Satu perintah dikirim sebagai pesan chat ke Muse di setiap akun yang dipilih — berurutan, satu per satu.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MuseColors.TextSecondary
                )
            }

            OutlinedTextField(
                value = command,
                onValueChange = { if (it.length <= 2000) command = it },
                minLines = 3,
                maxLines = 6,
                label = { Text("Perintah untuk Muse") },
                placeholder = {
                    Text(
                        "Contoh: Buatkan ringkasan berita teknologi hari ini",
                        color = MuseColors.TextMuted
                    )
                },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MuseColors.Blue,
                    unfocusedBorderColor = MuseColors.BorderStrong,
                    focusedContainerColor = MuseColors.SurfaceWhite,
                    unfocusedContainerColor = MuseColors.SurfaceWhite,
                    focusedTextColor = MuseColors.Ink,
                    unfocusedTextColor = MuseColors.Ink,
                    focusedLabelColor = MuseColors.Blue,
                    unfocusedLabelColor = MuseColors.TextSecondary,
                    cursorColor = MuseColors.Blue
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Target akun (${selectedIds.size}/${accounts.size})",
                        style = MaterialTheme.typography.labelLarge,
                        color = MuseColors.Ink
                    )
                    Row {
                        TextButton(
                            onClick = {
                                selectedIds = accounts
                                    .filter { !it.sessionExpired }
                                    .map { it.id }
                                    .toSet()
                            },
                            enabled = !isBroadcasting
                        ) {
                            Text("Pilih semua", color = MuseColors.Blue, fontWeight = FontWeight.Bold)
                        }
                        TextButton(
                            onClick = { selectedIds = emptySet() },
                            enabled = !isBroadcasting
                        ) {
                            Text("Bersihkan", color = MuseColors.TextSecondary)
                        }
                    }
                }

                if (accounts.isEmpty()) {
                    Text(
                        text = "Belum ada akun. Tambahkan akun dulu dari tab Akun.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MuseColors.TextSecondary
                    )
                } else {
                    accounts.forEach { account ->
                        val result = results.firstOrNull { it.accountId == account.id }
                        val isChecked = account.id in selectedIds
                        val isDisabled = account.sessionExpired || isBroadcasting
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isChecked) MuseColors.BlueBg else MuseColors.SurfaceWhite,
                            border = BorderStroke(
                                1.dp,
                                if (isChecked) MuseColors.Blue else MuseColors.BorderSubtle
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { checked ->
                                        selectedIds = if (checked) {
                                            selectedIds + account.id
                                        } else {
                                            selectedIds - account.id
                                        }
                                    },
                                    enabled = !isDisabled,
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = MuseColors.Blue,
                                        uncheckedColor = MuseColors.BorderStrong,
                                        checkmarkColor = Color.White,
                                        disabledCheckedColor = MuseColors.Blue.copy(alpha = 0.5f)
                                    )
                                )
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(1.dp)
                                ) {
                                    Text(
                                        text = account.label,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (account.sessionExpired) {
                                            MuseColors.TextMuted
                                        } else {
                                            MuseColors.Ink
                                        },
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = when {
                                            account.sessionExpired -> "Sesi habis — login ulang dulu"
                                            account.id in cookieAccountIds -> "Login tersimpan"
                                            account.status == AccountStatus.ACTIVE -> "Sesi aktif"
                                            else -> "Belum login"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MuseColors.TextMuted,
                                        maxLines = 1
                                    )
                                }
                                result?.let { BroadcastStatusPill(status = it.status) }
                            }
                        }
                    }
                }
            }

            if (isBroadcasting) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = MuseColors.Blue,
                    trackColor = MuseColors.BlueBg
                )
            }

            if (results.isNotEmpty() && !isBroadcasting) {
                Text(
                    text = buildString {
                        append("Selesai: $sentCount terkirim")
                        if (failedCount > 0) append(" • $failedCount gagal")
                        if (expiredCount > 0) append(" • $expiredCount sesi habis")
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MuseColors.TextSecondary
                )
            }

            Button(
                onClick = { onSend(trimmedCommand, selectedIds.toList()) },
                enabled = trimmedCommand.isNotEmpty() && selectedIds.isNotEmpty() && !isBroadcasting,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MuseColors.Blue,
                    contentColor = Color.White,
                    disabledContainerColor = MuseColors.SurfaceMuted,
                    disabledContentColor = MuseColors.TextMuted
                )
            ) {
                Text(
                    text = if (isBroadcasting) {
                        "Mengirim..."
                    } else {
                        "Kirim ke ${selectedIds.size} akun"
                    },
                    style = MaterialTheme.typography.labelLarge
                )
            }

            TextButton(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Tutup", color = MuseColors.TextSecondary)
            }
        }
    }
}

@Composable
private fun BroadcastStatusPill(status: BroadcastStatus) {
    val (bg, fg) = when (status) {
        BroadcastStatus.PENDING -> MuseColors.SurfaceMuted to MuseColors.TextSecondary
        BroadcastStatus.SENDING -> MuseColors.BlueBg to MuseColors.BlueInk
        BroadcastStatus.SENT -> MuseColors.Blue to Color.White
        BroadcastStatus.FAILED -> MuseColors.DangerRed.copy(alpha = 0.14f) to MuseColors.DangerInk
        BroadcastStatus.EXPIRED -> MuseColors.DangerRed.copy(alpha = 0.14f) to MuseColors.DangerInk
        BroadcastStatus.SKIPPED -> MuseColors.SurfaceMuted to MuseColors.TextSecondary
    }
    Surface(shape = CircleShape, color = bg) {
        Text(
            text = status.label,
            style = MaterialTheme.typography.labelMedium,
            color = fg,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}
