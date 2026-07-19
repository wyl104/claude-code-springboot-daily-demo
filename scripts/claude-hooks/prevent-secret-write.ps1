$inputText = [Console]::In.ReadToEnd()

$secretPatterns = @(
  'password\s*=',
  'secret\s*=',
  'api[_-]?key\s*=',
  'token\s*='
)

foreach ($pattern in $secretPatterns) {
  if ($inputText -match $pattern) {
    Write-Error "演示 hook 已拦截疑似密钥赋值。请改用环境变量或密钥管理服务。"
    exit 2
  }
}

exit 0
