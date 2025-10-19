package com.example.ui_ux

import androidx.compose.ui.tooling.preview.Preview
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui_ux.ui.theme.MyComposeAppTheme
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable

//thư viện Text Details
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.navigation.NavController

//thư viện Image Details
import androidx.compose.ui.layout.ContentScale
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext

//thư viện TextField Details
import androidx.compose.runtime.*

//thư viện PasswordField Details
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyComposeAppTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "welcome"
                ) {
                    composable("welcome") { WelcomeScreen(navController) }
                    composable("ui_components") { UIComponentsScreen(navController) }
                    composable("text_detail") { TextDetailScreen(navController) } // 🔹 thêm màn hình Text Details
                    composable("image_detail") { ImageDetailScreen(navController) }// 🔹 thêm màn hình Image Details
                    composable("textfield_detail") { TextFieldDetailScreen(navController) } //thêm màn hình Text Field
                    composable("passwordfield_detail") { PasswordFieldDetailScreen(navController) } //thêm màn hình PassWord Field
                    composable("row_detail") { RowDetailScreen(navController) }//màn hình Row
                    composable("column_detail") { ColumnDetailScreen(navController) }//màn hình Row
                }
            }
        }
    }
}

@Composable
fun WelcomeScreen(navController: androidx.navigation.NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        // Góc trên phải: tên và mã
        Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier
                .align(Alignment.TopEnd)
        ) {
            Text(
                text = "Nguyễn Thị Anh Thư",
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
            )
            Text(
                text = "087305003708",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // Phần nội dung chính giữa
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_jetpack_compose), // thêm ảnh logo vào drawable
                contentDescription = "Jetpack Compose Logo",
                modifier = Modifier
                    .size(160.dp)
                    .padding(bottom = 16.dp)
            )

            Text(
                text = "Jetpack Compose",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Jetpack Compose is a modern UI toolkit for building native Android applications using a declarative programming approach.",
                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }

        // Nút ở cuối màn hình
        Button(
            onClick = { navController.navigate("ui_components") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2196F3), // xanh dương
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(0.6f)
                .height(50.dp)
        ) {
            Text(text = "I’m ready", fontSize = 16.sp)
        }
    }
}
@Composable
fun UIComponentsScreen(navController: androidx.navigation.NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "UI Components List",
            style = MaterialTheme.typography.titleLarge.copy(
                color = Color(0xFF2196F3),
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Section("Display") {
            // Khi bấm vào Text -> mở TextDetailScreen
            ComponentCard(
                title = "Text",
                description = "Displays text",
                onClick = { navController.navigate("text_detail") }
            )
            ComponentCard("Image", "Displays an image") {
                navController.navigate("image_detail")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Section("Input") {
            ComponentCard("TextField", "Input field for text") {
                navController.navigate("textfield_detail")
            }
            ComponentCard("PasswordField", "Input field for passwords"){
                navController.navigate("passwordfield_detail")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Section("Layout") {
            ComponentCard("Column", "Arranges elements vertically"){
                navController.navigate("column_detail")
            }
            ComponentCard("Row", "Arranges elements horizontally"){
                navController.navigate("row_detail")
            }
            ComponentCard(
                "Tự tìm hiểu",
                "Tìm ra tất cả các thành phần UI cơ bản",
                color = Color(0xFFFFCDD2)
            )
        }
    }
}



@Composable
fun Section(title: String, content: @Composable ColumnScope.() -> Unit) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        modifier = Modifier.padding(vertical = 8.dp)
    )
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),content = content)
}

@Composable
fun ComponentCard(
    title: String,
    description: String,
    color: Color = Color(0xFFBBDEFB),
    onClick: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color, shape = RoundedCornerShape(8.dp))
            .padding(16.dp)
            .then(
                if (onClick != null) Modifier.clickable { onClick() } else Modifier
            )
    ) {
        Text(text = title, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = description)
    }
}

//Màn hình Text Details
@Composable
fun TextDetailScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔹 Thanh tiêu đề có nút quay lại "<"
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            // Nút "<" quay lại
            TextButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = "<",
                    color = Color(0xFF2196F3),
                    fontSize = 30.sp,
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Tiêu đề

            Text(
                text = "Text Detail",
                color = Color(0xFF2196F3),
                fontSize = 24.sp,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier
                    .weight(1f) // giúp căn giữa chính xác
                    .padding(end = 32.dp), // căn giữa gần chính giữa
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Văn bản với nhiều kiểu chữ khác nhau
        Text(
            text = buildAnnotatedString {
                append("The ")
                withStyle(style = SpanStyle(textDecoration = TextDecoration.LineThrough)) {
                    append("quick")
                }
                withStyle(style = SpanStyle(color = Color(0xFF8B4513), fontSize = 40.sp)) {
                    append(" B")
                }
                withStyle(style = SpanStyle(color = Color(0xFF8B4513))) {
                    append("rown\n")
                }

                append("fox j u m p s ")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append("over\n")
                }

                withStyle(
                    style = SpanStyle(
                        fontStyle = FontStyle.Italic,
                        textDecoration = TextDecoration.Underline
                    )
                ) {
                    append("the")
                }
                withStyle(style = SpanStyle(fontStyle = FontStyle.Italic)) {
                    append(" lazy")
                }
                append(" dog.")
            },
            style = MaterialTheme.typography.titleLarge.copy(lineHeight = 40.sp),
            textAlign = TextAlign.Center
        )
    }
}

//màn hình image
@Composable
fun ImageDetailScreen(navController: NavController) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            // Nút "<" quay lại
            TextButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = "<",
                    color = Color(0xFF2196F3),
                    fontSize = 30.sp,
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Tiêu đề

            Text(
                text = "Image",
                color = Color(0xFF2196F3),
                fontSize = 24.sp,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier
                    .weight(1f) // giúp căn giữa chính xác
                    .padding(end = 32.dp), // căn giữa gần chính giữa
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Danh sách ảnh từ drawable và link đính kèm
        val imageList = listOf(
            Pair(R.drawable.img, "https://giaothongvantaitphcm.edu.vn/wp-content/uploads/2025/01/Logo-GTVT.png"),
            Pair(R.drawable.img_1, "In app")
        )

        imageList.forEach { (resId, link) ->
            // Ảnh
            Image(
                painter = painterResource(id = resId),
                contentDescription = "Local image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .padding(vertical = 8.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.LightGray),
                contentScale = ContentScale.Crop
            )

            // Kiểm tra nếu link là URL thật
            if (link.startsWith("http")) {
                Text(
                    text = link,
                    color = Color(0xFF1565C0),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier
                        .clickable {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
                            context.startActivity(intent)
                        }
                        .padding(bottom = 16.dp)
                )
            } else {
                // Hiển thị text bình thường nếu không phải link
                Text(
                    text = link,
                    color = Color.Black,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        }

    }
}

//màn hình TextField
@Composable
fun TextFieldDetailScreen(navController: NavController) {
    // State lưu nội dung người dùng nhập
    var text by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔹 Thanh tiêu đề có nút quay lại "<"
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            // Nút "<" quay lại
            TextButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = "<",
                    color = Color(0xFF2196F3),
                    fontSize = 30.sp,
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Tiêu đề

            Text(
                text = "TextField",
                color = Color(0xFF2196F3),
                fontSize = 24.sp,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier
                    .weight(1f) // giúp căn giữa chính xác
                    .padding(end = 32.dp), // căn giữa gần chính giữa
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(260.dp))

        // 🔹 Ô nhập TextField
        OutlinedTextField(
            value = text,

            onValueChange = { text = it },
            label = { Text("Thông tin nhập") },
            singleLine = true,
            shape = RoundedCornerShape(15.dp), // bo góc
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(65.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // 🔹 Dòng hiển thị kết quả nhập
        Text(
            text = if (text.isEmpty()) "Tự động cập nhật dữ liệu theo textfield" else text,
            color = if (text.isEmpty()) Color.Red else Color(0xFF2196F3),
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

//màn hình PasswordField
@Composable
fun PasswordFieldDetailScreen(navController: NavController) {
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) } // 🔹 để bật/tắt ẩn ký tự

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔹 Thanh tiêu đề có nút quay lại "<"
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            // Nút "<" quay lại
            TextButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = "<",
                    color = Color(0xFF2196F3),
                    fontSize = 30.sp,
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Tiêu đề

            Text(
                text = "PasswordField",
                color = Color(0xFF2196F3),
                fontSize = 24.sp,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier
                    .weight(1f) // giúp căn giữa chính xác
                    .padding(end = 32.dp), // căn giữa gần chính giữa
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(260.dp))

        // 🔹 Ô nhập Password Field
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Nhập mật khẩu") },
            singleLine = true,
            shape = RoundedCornerShape(15.dp),
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(), // 🔒 hiện/dấu ký tự
            trailingIcon = { // 👁️ nút bật/tắt hiện mật khẩu
                val icon = if (passwordVisible) painterResource(id = R.drawable.ic_visibility_off)
                else painterResource(id = R.drawable.ic_visibility)
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        painter = icon,
                        contentDescription = if (passwordVisible) "Ẩn mật khẩu" else "Hiện mật khẩu",
                        tint = Color.Gray
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(65.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

//màn hình Row
@Composable
fun RowDetailScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔹 Thanh tiêu đề có nút quay lại "<"
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            TextButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = "<",
                    color = Color(0xFF2196F3),
                    fontSize = 30.sp,
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Row Layout",
                color = Color(0xFF2196F3),
                fontSize = 24.sp,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 32.dp),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 🔹 Danh sách các hàng có khung bo góc
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            repeat(4) { rowIndex ->
                // 🔲 Box tạo khung viền quanh từng hàng
                Box(
                    modifier = Modifier
                        .background(Color(0xFFF2F2F2), RoundedCornerShape(16.dp))
                        .fillMaxWidth(0.9f)
                        .clip(RoundedCornerShape(16.dp))
                        .padding(12.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        repeat(3) { columnIndex ->
                            val color =
                                if (columnIndex == 1) Color(0xFF448AFF) else Color(0xFF90CAF9)
                            Box(
                                modifier = Modifier
                                    .size(width = 90.dp, height = 60.dp)
                                    .clip(RoundedCornerShape(15.dp))
                                    .background(color)
                            )
                        }
                    }
                }
            }
        }
    }
}

//màn hình Column
@Composable
fun ColumnDetailScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔹 Thanh tiêu đề có nút quay lại "<"
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            // Nút "<" quay lại
            TextButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = "<",
                    color = Color(0xFF2196F3),
                    fontSize = 30.sp,
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Tiêu đề
            Text(
                text = "Column Layout",
                color = Color(0xFF2196F3),
                fontSize = 22.sp,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 32.dp),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 🔹 Khung chứa các cột
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF2F2F2), RoundedCornerShape(22.dp)) // nền xám nhạt
                .padding(vertical = 16.dp, horizontal = 12.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                repeat(3) { index ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .height(70.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .background(
                                when (index) {
                                    1 -> Color(0xFF66BB6A) // xanh lá đậm (ô giữa)
                                    else -> Color(0xFFA5D6A7) // xanh lá nhạt (ô ngoài)
                                }
                            )
                    )
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun PreviewWelcomeScreen() {
    MyComposeAppTheme {
        WelcomeScreen(navController = rememberNavController())
    }
}