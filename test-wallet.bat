@echo on
SET WALLET_ID=11111111-1111-1111-1111-111111111111

echo Depositing 1000
curl -X POST http://localhost:8080/api/v1/wallet -H "Content-Type: application/json" -d "{\"walletId\":\"%WALLET_ID%\",\"operationType\":\"DEPOSIT\",\"amount\":1000}"
echo.

echo Withdrawing 500
curl -X POST http://localhost:8080/api/v1/wallet -H "Content-Type: application/json" -d "{\"walletId\":\"%WALLET_ID%\",\"operationType\":\"WITHDRAW\",\"amount\":500}"
echo.

echo Checking Balance
curl -X GET http://localhost:8080/api/v1/wallets/%WALLET_ID%
echo.
pause
